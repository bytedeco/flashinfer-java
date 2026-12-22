package ai.flashinfer.generated;

/** Generated from mamba/common.cuh:63 (function). */
public final class getVectorLoadSizeForFullUtilization implements ai.flashinfer.NativeMappable {
    private final long address;
    public getVectorLoadSizeForFullUtilization(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/common.cuh:63 */
    public static native void mamba_common_getVectorLoadSizeForFullUtilization();
}
