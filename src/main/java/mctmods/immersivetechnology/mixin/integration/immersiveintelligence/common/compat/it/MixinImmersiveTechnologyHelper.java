package mctmods.immersivetechnology.mixin.integration.immersiveintelligence.common.compat.it;

import mctmods.immersivetechnology.core.MCTMixin;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import pl.pabilo8.immersiveintelligence.common.compat.it.ImmersiveTechnologyHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Supplier;

@Mixin(value = ImmersiveTechnologyHelper.class, remap = false) public abstract class MixinImmersiveTechnologyHelper {

    @Unique private static final String IT_PACKAGE = "mctmods/immersivetechnology/";
    @Unique private static final String ADD_MINECART = "addMinecartToItem";
    @Unique private static Set<String> immersivetechnology$linkedMinecarts;

    @Redirect(method = "addMinecarts", at = @At(value = "INVOKE", target = "Lpl/pabilo8/immersiveintelligence/common/compat/it/ImmersiveTechnologyHelper;addMinecartToItem(Ljava/lang/String;Ljava/util/function/BiFunction;Ljava/util/function/Supplier;)V"), require = 0) private void addLinkedMinecartsOnly(String name, BiFunction<World, Vec3d, EntityMinecart> minecart, Supplier<ItemStack> stack) {
        if (immersivetechnology$linkedMinecarts == null) { immersivetechnology$linkedMinecarts = immersivetechnology$findLinkedMinecarts(); }
        if (immersivetechnology$linkedMinecarts.contains(name)) { ImmersiveTechnologyHelper.addMinecartToItem(name, minecart, stack); }
        else { MCTMixin.LOGGER.info("Skipped II's {} minecart - it binds Immersive Technology members this build does not have", name); }
    }

    @Unique private static Set<String> immersivetechnology$findLinkedMinecarts() {
        Set<String> linked = new HashSet<>();
        ClassNode helper = immersivetechnology$readClass(Type.getInternalName(ImmersiveTechnologyHelper.class));
        MethodNode addMinecarts = helper == null ? null : immersivetechnology$method(helper, "addMinecarts", "()V");
        if (addMinecarts == null) { return linked; }
        String name = null;
        List<Handle> handles = new ArrayList<>();
        for (AbstractInsnNode insn : addMinecarts.instructions.toArray()) {
            if (insn instanceof LdcInsnNode && ((LdcInsnNode) insn).cst instanceof String) {
                name = (String) ((LdcInsnNode) insn).cst;
                handles.clear();
            }
            else if (insn instanceof InvokeDynamicInsnNode) {
                for (Object arg : ((InvokeDynamicInsnNode) insn).bsmArgs) { if (arg instanceof Handle) { handles.add((Handle) arg); } }
            }
            else if (insn instanceof MethodInsnNode && ADD_MINECART.equals(((MethodInsnNode) insn).name) && name != null && immersivetechnology$handlesLink(helper, handles)) { linked.add(name); }
        }
        return linked;
    }

    @Unique private static boolean immersivetechnology$handlesLink(ClassNode helper, List<Handle> handles) {
        if (handles.isEmpty()) { return false; }
        try {
            for (Handle handle : handles) {
                ClassNode owner = handle.getOwner().equals(helper.name) ? helper : immersivetechnology$readClass(handle.getOwner());
                if (owner == null) { return false; }
                if (handle.getTag() == Opcodes.H_NEWINVOKESPECIAL) {
                    for (MethodNode method : owner.methods) { if (immersivetechnology$bindsMissing(method)) { return false; } }
                }
                else {
                    MethodNode method = immersivetechnology$method(owner, handle.getName(), handle.getDesc());
                    if (method == null || immersivetechnology$bindsMissing(method)) { return false; }
                }
            }
            return true;
        } catch (LinkageError e) {
            return false;
        }
    }

    @Unique private static boolean immersivetechnology$bindsMissing(MethodNode method) {
        for (AbstractInsnNode insn : method.instructions.toArray()) {
            if (insn instanceof FieldInsnNode && !immersivetechnology$fieldExists((FieldInsnNode) insn)) { return true; }
            if (insn instanceof MethodInsnNode && !immersivetechnology$methodExists((MethodInsnNode) insn)) { return true; }
            if (insn instanceof TypeInsnNode && immersivetechnology$classMissing(((TypeInsnNode) insn).desc)) { return true; }
            if (insn instanceof LdcInsnNode && ((LdcInsnNode) insn).cst instanceof Type && immersivetechnology$classMissing(((Type) ((LdcInsnNode) insn).cst).getInternalName())) { return true; }
        }
        return false;
    }

    @Unique private static boolean immersivetechnology$fieldExists(FieldInsnNode insn) {
        if (!insn.owner.startsWith(IT_PACKAGE)) { return true; }
        for (Class<?> type = immersivetechnology$load(insn.owner); type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) { if (field.getName().equals(insn.name) && Type.getDescriptor(field.getType()).equals(insn.desc)) { return true; } }
        }
        return false;
    }

    @Unique private static boolean immersivetechnology$methodExists(MethodInsnNode insn) {
        if (!insn.owner.startsWith(IT_PACKAGE)) { return true; }
        Class<?> owner = immersivetechnology$load(insn.owner);
        if (owner == null) { return false; }
        if ("<init>".equals(insn.name)) {
            for (Constructor<?> constructor : owner.getDeclaredConstructors()) { if (Type.getConstructorDescriptor(constructor).equals(insn.desc)) { return true; } }
            return false;
        }
        for (Method method : owner.getMethods()) { if (method.getName().equals(insn.name) && Type.getMethodDescriptor(method).equals(insn.desc)) { return true; } }
        for (Class<?> type = owner; type != null; type = type.getSuperclass()) {
            for (Method method : type.getDeclaredMethods()) { if (method.getName().equals(insn.name) && Type.getMethodDescriptor(method).equals(insn.desc)) { return true; } }
        }
        return false;
    }

    @Unique private static boolean immersivetechnology$classMissing(String internalName) {
        return internalName.startsWith(IT_PACKAGE) && immersivetechnology$load(internalName) == null;
    }

    @Unique private static Class<?> immersivetechnology$load(String internalName) {
        try {
            return Class.forName(internalName.replace('/', '.'), false, ImmersiveTechnologyHelper.class.getClassLoader());
        } catch (ClassNotFoundException | LinkageError e) {
            return null;
        }
    }

    @Unique private static MethodNode immersivetechnology$method(ClassNode owner, String name, String desc) {
        for (MethodNode method : owner.methods) { if (method.name.equals(name) && method.desc.equals(desc)) { return method; } }
        return null;
    }

    @Unique private static ClassNode immersivetechnology$readClass(String internalName) {
        try (InputStream in = ImmersiveTechnologyHelper.class.getResourceAsStream("/" + internalName + ".class")) {
            if (in == null) { return null; }
            ClassNode node = new ClassNode();
            new ClassReader(in).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            return node;
        } catch (IOException e) {
            MCTMixin.LOGGER.warn("Could not read {} to tell which of II's IT minecarts still link, skipping them: {}", internalName, String.valueOf(e));
            return null;
        }
    }
}
