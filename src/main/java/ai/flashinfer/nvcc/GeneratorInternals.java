package ai.flashinfer.nvcc;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bytedeco.javacpp.Pointer;

/** JavaCPP Generator runtime helpers that are not exposed as public API. */
final class GeneratorInternals {
    private static final Class<?> INDEXED_SET;
    private static final Method INDEX;
    private static final Object JCLASSES;
    private static final Field OUT;

    static {
        try {
            Class<?> generator = Class.forName("org.bytedeco.javacpp.tools.Generator");
            Field out = generator.getDeclaredField("out");
            out.setAccessible(true);
            OUT = out;
            Field jclasses = generator.getDeclaredField("jclasses");
            jclasses.setAccessible(true);
            Class<?> indexedSet = jclasses.getType();
            Method index = indexedSet.getDeclaredMethod("index", Class.class);
            index.setAccessible(true);
            INDEXED_SET = indexedSet;
            INDEX = index;
            JCLASSES = jclasses.get(null);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private GeneratorInternals() {}

    static Object generatorOut(Object generator) {
        try {
            return OUT.get(generator);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    @SuppressWarnings("unchecked")
    static void registerClass(Class<?> cls) {
        try {
            INDEX.invoke(JCLASSES, cls);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    static void registerPointerDependencies() {
        registerClass(Pointer.class);
        registerClass(java.nio.Buffer.class);
        registerClass(String.class);
        registerClass(NullPointerException.class);
    }
}
