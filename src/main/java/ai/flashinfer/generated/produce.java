package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:38 (function). */
public final class produce implements ai.flashinfer.NativeMappable {
    private final long address;
    public produce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:38 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_prefill_schedule_produce();
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/decode_schedule.cuh:23 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_decode_schedule_produce();
}
