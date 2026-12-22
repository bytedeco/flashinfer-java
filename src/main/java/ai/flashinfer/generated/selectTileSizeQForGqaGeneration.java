package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1275 (function). */
public final class selectTileSizeQForGqaGeneration implements ai.flashinfer.NativeMappable {
    private final long address;
    public selectTileSizeQForGqaGeneration(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1275 */
    public static native void trtllm_fmha_fmhaKernels_selectTileSizeQForGqaGeneration();
}
