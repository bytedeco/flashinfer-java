package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:85 (class). */
public final class AllReduceKernelParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceKernelParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long nRanks();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long rank();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long numTokens();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long tokenDim();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long epsilon();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long weightBias();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long sfLayout();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long blockQuantGroupSize();
    /** Mapped field from comm/trtllm_mnnvl_allreduce.cuh. */
    public native long tmaAlignedMn();
}
