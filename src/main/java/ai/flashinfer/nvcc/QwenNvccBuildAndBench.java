package ai.flashinfer.nvcc;

import java.io.File;
import org.bytedeco.javacpp.tools.Builder;

/** Builds {@link QwenAttentionKernel} with JavaCPP's nvcc toolchain and runs {@link QwenAttentionBench}. */
public final class QwenNvccBuildAndBench {
    private QwenNvccBuildAndBench() {}

    public static void main(String[] args) throws Exception {
        File projectDir = new File(System.getProperty("flashinfer.project.dir",
                "/home/muller/图片/javacpp-mini-torch-aws/flashinfer-java"));
        File outputDir = new File(projectDir, "target/nvcc-qwen");
        outputDir.mkdirs();
        boolean skip = args.length > 0 && args[0].equals("--skip-build");
        if (!skip) {
            Builder builder = new Builder()
                    .properties("linux-x86_64-cuda")
                    .classesOrPackages("ai.flashinfer.nvcc.QwenAttentionKernel")
                    .outputDirectory(outputDir)
                    .clean(true)
                    .deleteJniFiles(false)
                    .compilerOptions(
                            "-ccbin=/usr/bin/g++-13",
                            "-std=c++20",
                            "-gencode=arch=compute_89,code=sm_89");
            builder.property("platform.compiler",
                    "/home/muller/cuda-local/usr/local/cuda-13.2/bin/nvcc");
            builder.addProperty("platform.includepath", new File(projectDir, "src/main/cpp").getAbsolutePath());
            File[] files = builder.build();
            if (files != null) {
                for (File f : files) {
                    System.out.println("built: " + (f == null ? "(null)" : f.getAbsolutePath()));
                }
            }
        }
        QwenAttentionBench.main(skip ? java.util.Arrays.copyOfRange(args, 1, args.length) : args);
    }
}
