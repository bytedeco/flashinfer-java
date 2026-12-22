package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:161 (function). */
public final class load_128b_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_128b_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:161 */
    public static native void permuted_smem_load_128b_async();
    /** permuted_smem.cuh:168 */
    public static native void permuted_smem_load_128b_async_2();
}
