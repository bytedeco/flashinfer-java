package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:703 (class). */
public final class MoeFinalizeAllReduceFusionParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public MoeFinalizeAllReduceFusionParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long top_k();
}
