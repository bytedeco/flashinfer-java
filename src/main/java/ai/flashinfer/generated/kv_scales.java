package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:22 (function). */
public final class kv_scales implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_scales(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:22 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_prefill_schedule_kv_scales();
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:169 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_decode_resources_kv_scales();
}
