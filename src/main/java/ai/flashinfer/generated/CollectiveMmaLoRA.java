package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:66 (class). */
public final class CollectiveMmaLoRA implements ai.flashinfer.NativeMappable {
    private final long address;
    public CollectiveMmaLoRA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:592 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_CollectiveMmaLoRA();
}
