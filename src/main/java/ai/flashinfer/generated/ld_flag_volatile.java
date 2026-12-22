package ai.flashinfer.generated;

/** Generated from comm/vllm_custom_all_reduce.cuh:179 (function). */
public final class ld_flag_volatile implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_flag_volatile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/vllm_custom_all_reduce.cuh:179 */
    public static native void comm_vllm_custom_all_reduce_ld_flag_volatile();
}
