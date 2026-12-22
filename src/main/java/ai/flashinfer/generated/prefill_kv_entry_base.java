package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:98 (function). */
public final class prefill_kv_entry_base implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefill_kv_entry_base(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:98 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_prefill_common_prefill_kv_entry_base();
}
