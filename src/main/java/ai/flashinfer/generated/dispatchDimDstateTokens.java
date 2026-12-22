package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:156 (function). */
public final class dispatchDimDstateTokens implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchDimDstateTokens(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:156 */
    public static native void mamba_common_dispatchDimDstateTokens();
}
