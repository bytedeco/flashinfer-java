package ai.flashinfer;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Loads the single native library shared by all bridge classes. */
final class NativeLibrary {
    private static boolean loaded;

    private NativeLibrary() {}

    static synchronized void load() {
        if (loaded) return;
        try {
            // JavaCPP PyTorch exports the same C10/LibTorch ABI. Loading it first makes
            // those symbols available to libflashinfer_java without bundling LibTorch.
            Class.forName("org.bytedeco.pytorch.global.torch", true,
                    NativeLibrary.class.getClassLoader());
        } catch (ClassNotFoundException | LinkageError ignored) {
            // FlashInfer can still be used with an externally supplied Torch runtime.
        }
        String explicit = System.getProperty("flashinfer.library.path");
        if (explicit != null && !explicit.isBlank()) {
            System.load(Paths.get(explicit).toAbsolutePath().toString());
            loaded = true;
            return;
        }
        String resource = System.mapLibraryName("flashinfer_java");
        // Packaged layout: ai/flashinfer/<classifier>/<mapped-name> from the
        // platform classifier JAR, identical to the source tree layout.
        String classifier = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT).contains("linux")
                ? "linux-x86_64" : "macosx-x86_64";
        String packaged = "/ai/flashinfer/" + classifier + "/" + resource;
        try (var input = NativeLibrary.class.getResourceAsStream(packaged)) {
            if (input != null) {
                Path temporary = Files.createTempFile("flashinfer_java", resource.substring(resource.lastIndexOf('.')));
                temporary.toFile().deleteOnExit();
                Files.copy(input, temporary, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                System.load(temporary.toAbsolutePath().toString());
                loaded = true;
                return;
            }
        } catch (Exception ignored) {
            // Fall through to the classpath root or java.library.path.
        }
        try (var input = NativeLibrary.class.getResourceAsStream("/" + resource)) {
            if (input != null) {
                Path temporary = Files.createTempFile("flashinfer_java", resource.substring(resource.lastIndexOf('.')));
                temporary.toFile().deleteOnExit();
                Files.copy(input, temporary, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                System.load(temporary.toAbsolutePath().toString());
                loaded = true;
                return;
            }
        } catch (Exception ignored) {
            // Fall through to java.library.path.
        }
        System.loadLibrary("flashinfer_java");
        loaded = true;
    }
}
