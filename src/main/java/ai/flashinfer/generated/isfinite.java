package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:83 (function). */
public final class isfinite implements ai.flashinfer.NativeMappable {
    private final long address;
    public isfinite(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:83 */
    public static native void attention_sparse_mla_sm120_kernels_dsv4_fp8_splitkv_decode_isfinite();
    /** page.cuh:369 */
    public static native void page_isfinite();
}
