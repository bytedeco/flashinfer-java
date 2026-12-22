package ai.flashinfer.generated;

/** Generated from utils.cuh:399 (function). */
public final class DebugPrintCUDAArray implements ai.flashinfer.NativeMappable {
    private final long address;
    public DebugPrintCUDAArray(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** utils.cuh:399 */
    public static native void utils_DebugPrintCUDAArray();
}
