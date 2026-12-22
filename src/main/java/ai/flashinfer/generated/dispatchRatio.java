package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:137 (function). */
public final class dispatchRatio implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchRatio(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:137 */
    public static native void mamba_common_dispatchRatio();
}
