package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:36 (function). */
public final class largestPow2Divisor implements ai.flashinfer.NativeMappable {
    private final long address;
    public largestPow2Divisor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:36 */
    public static native void mamba_common_largestPow2Divisor();
}
