package ai.flashinfer.nvcc;

import java.io.File;
import org.bytedeco.javacpp.tools.Builder;

/**
 * Builds {@link FlashInferBridgeKernel} with JavaCPP's {@code nvcc} toolchain and then
 * runs {@link NvccAttentionBench}.
 *
 * <p>The {@code linux-x86_64-cuda} properties shipped inside the JavaCPP JAR set
 * {@code platform.compiler=nvcc} and {@code platform.source.suffix=.cu}, so JavaCPP
 * generates JNI wrappers directly as CUDA sources and compiles them together with the
 * FlashInfer {@code .cu} file into one shared library.
 */
public final class NvccBuildAndBench {
    private NvccBuildAndBench() {}

    public static void main(String[] args) throws Exception {
        File projectDir = new File(System.getProperty("flashinfer.project.dir",
                "/home/muller/图片/javacpp-mini-torch-aws/flashinfer-java"));
        File outputDir = new File(projectDir, "target/nvcc");
        outputDir.mkdirs();
        // Tell JavaCPP where the nvcc-built library lives before Loader is initialized.
        System.setProperty("platform.preloadpath", outputDir.getAbsolutePath());

        if (args.length == 0 || !args[0].equals("--skip-build")) {
            Builder builder = new Builder()
                    .properties("linux-x86_64-cuda")
                    .classesOrPackages("ai.flashinfer.nvcc.FlashInferBridgeKernel")
                    .outputDirectory(outputDir)
                    .clean(true)
                    .deleteJniFiles(false)
                    .compilerOptions(
                            "-ccbin=/usr/bin/g++-13",
                            "-std=c++17",
                            "-gencode=arch=compute_89,code=sm_89");
            builder.addProperty("platform.includepath",
                    new File(projectDir, "src/main/cpp").getAbsolutePath());
            File[] files = builder.build();
            System.out.println("JavaCPP nvcc build produced:");
            if (files != null) {
                for (File f : files) {
                    System.out.println("  " + (f == null ? "(null)" : f.getAbsolutePath()));
                }
            }
        }

        String[] benchArgs = args.length > 0 && args[0].equals("--skip-build")
                ? java.util.Arrays.copyOfRange(args, 1, args.length)
                : args;
        NvccAttentionBench.main(benchArgs);
    }
}
