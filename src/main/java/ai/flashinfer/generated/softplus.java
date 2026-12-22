package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:84 (function). */
public final class softplus implements ai.flashinfer.NativeMappable {
    private final long address;
    public softplus(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:84 */
    public static native void mamba_common_softplus();
}
