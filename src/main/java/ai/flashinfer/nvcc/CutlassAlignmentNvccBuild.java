package ai.flashinfer.nvcc;

import java.io.File;
import org.bytedeco.javacpp.tools.Builder;

/** Builds {@link QwenCutlassAlignmentKernel} with JavaCPP's nvcc toolchain. */
public final class CutlassAlignmentNvccBuild {
    private CutlassAlignmentNvccBuild() {}

    public static void main(String[] args) throws Exception {
        File projectDir = new File(System.getProperty("flashinfer.project.dir",
                "/home/muller/图片/javacpp-mini-torch-aws/flashinfer-java"));
        File outputDir = new File(projectDir, "target/nvcc-cutlass");
        outputDir.mkdirs();
        String cuda = "/home/muller/cuda-local/usr/local/cuda-13.2";
        Builder builder = new Builder()
                .properties("linux-x86_64-cuda")
                .classesOrPackages("ai.flashinfer.nvcc.QwenCutlassAlignmentKernel")
                .outputDirectory(outputDir)
                .clean(true)
                .deleteJniFiles(false)
                .compilerOptions(
                        "-ccbin=/usr/bin/g++-13",
                        "-std=c++20",
                        "-gencode=arch=compute_89,code=sm_89",
                        "--expt-relaxed-constexpr",
                        "-Xcompiler=-Wno-deprecated-declarations")
                .property("platform.compiler", cuda + "/bin/nvcc");
        builder.addProperty("platform.includepath", new File(projectDir, "src/main/cpp").getAbsolutePath());
        File[] files = builder.build();
        if (files != null) {
            for (File f : files) {
                System.out.println("built: " + (f == null ? "(null)" : f.getAbsolutePath()));
            }
        }
    }
}
