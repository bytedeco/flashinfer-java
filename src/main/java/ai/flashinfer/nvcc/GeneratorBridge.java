package ai.flashinfer.nvcc;

import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Properties;
import org.bytedeco.javacpp.tools.Generator;
import org.bytedeco.javacpp.tools.Logger;

/** Reflection bridge for JavaCPP Generator's private first-pass writer and class index. */
final class GeneratorBridge {
    private static final Method INDEX;
    private static final Field OUT;
    private static final Object JCLASSES;

    static {
        try {
            OUT = Generator.class.getDeclaredField("out");
            OUT.setAccessible(true);
            Field jclassesField = Generator.class.getDeclaredField("jclasses");
            jclassesField.setAccessible(true);
            JCLASSES = jclassesField.get(null);
            Class<?> indexedSet = JCLASSES.getClass();
            INDEX = indexedSet.getDeclaredMethod("index", Class.class);
            INDEX.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private GeneratorBridge() {}

    static java.lang.reflect.Field field(String name) {
        try {
            java.lang.reflect.Field f = Generator.class.getDeclaredField(name);
            f.setAccessible(true);
            return f;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    static void registerClass(Class<?> cls) {
        try {
            INDEX.invoke(JCLASSES, cls);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    static PrintWriter firstPassWriter(Generator generator) {
        try {
            return (PrintWriter) OUT.get(generator);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    static Generator generator(Properties properties) {
        return new Generator(Logger.create(Generator.class), properties);
    }
}
