package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:86 (function). */
public final class thresholded_softplus implements ai.flashinfer.NativeMappable {
    private final long address;
    public thresholded_softplus(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:86 */
    public static native void mamba_common_thresholded_softplus();
}
