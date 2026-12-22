package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:175 (function). */
public final class load_64b_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_64b_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:175 */
    public static native void permuted_smem_load_64b_async();
}
