package ai.flashinfer.nvcc;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Properties;
import org.bytedeco.javacpp.tools.Generator;

/** Captures the first-pass C++ text emitted by JavaCPP's Generator. */
final class SourceCapture {
    private final StringWriter sink = new StringWriter();
    private final PrintWriter writer = new PrintWriter(sink);

    /**
     * Replays one Generator pass with {@code out} replaced by our in-memory writer.
     * Other JavaCPP internals stay intact, so JNI_OnLoad indices remain consistent.
     */
    static String capture(Generator generator, String loadSuffix, String baseLoadSuffix, Class<?> cls) throws Exception {
        SourceCapture capture = new SourceCapture();
        PrintWriter previous = (PrintWriter) GeneratorBridge.field("out").get(generator);
        try {
            GeneratorBridge.field("out").set(generator, capture.writer);
            java.lang.reflect.Method classes = Generator.class.getDeclaredMethod("classes",
                    boolean.class, boolean.class, boolean.class, boolean.class,
                    String.class, String.class, String.class, Class[].class);
            classes.setAccessible(true);
            classes.invoke(generator, true, true, true, true, loadSuffix, baseLoadSuffix, "", new Class<?>[] { cls });
        } finally {
            capture.writer.flush();
            GeneratorBridge.field("out").set(generator, previous);
        }
        return capture.sink.toString();
    }
}
