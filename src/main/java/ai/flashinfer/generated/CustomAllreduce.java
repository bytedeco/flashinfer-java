package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:293 (class). */
public final class CustomAllreduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public CustomAllreduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long rank_();
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long world_size_();
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long full_nvlink_();
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long sg_();
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long data();
    /** Mapped field from comm/vllm_custom_all_reduce.cuh. */
    public native long status();
}
