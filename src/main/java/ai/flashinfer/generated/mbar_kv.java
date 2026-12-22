package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:230 (function). */
public final class mbar_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:230 */
    public static native void attention_sparse_mla_sm120_kernels_fp8_prefill_smem_layout_mbar_kv();
}
