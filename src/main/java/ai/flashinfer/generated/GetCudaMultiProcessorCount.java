package ai.flashinfer.generated;

/** Generated from utils.cuh:386 (function). */
public final class GetCudaMultiProcessorCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public GetCudaMultiProcessorCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** utils.cuh:386 */
    public static native void utils_GetCudaMultiProcessorCount();
}
