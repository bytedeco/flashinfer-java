package ai.flashinfer.generated;

/** Generated from utils.cuh:371 (function). */
public final class GetMaxClusterSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetMaxClusterSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** utils.cuh:371 */
    public static native void utils_GetMaxClusterSize();
}
