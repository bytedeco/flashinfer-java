package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:658 (class). */
public final class AllReduceFusionParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public AllReduceFusionParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long nranks();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rank();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long size();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long hidden_dim();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rms_eps();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long scale_factor();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long stream();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long hidden_size();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long eps();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long nRanks();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rank_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long numTokens();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long tokenDim();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rmsNormFusion();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long launchWithPdl();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long epsilon();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long nranks_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rank_3();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long size_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long hidden_dim_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long rms_eps_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long use_oneshot();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long stream_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long pattern();
}
