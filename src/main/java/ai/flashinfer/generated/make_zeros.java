package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:50 (function). */
public final class make_zeros implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_zeros(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:50 */
    public static native void mamba_common_make_zeros();
}
