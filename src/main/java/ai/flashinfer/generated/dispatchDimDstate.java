package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:106 (function). */
public final class dispatchDimDstate implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatchDimDstate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:106 */
    public static native void mamba_common_dispatchDimDstate();
}
