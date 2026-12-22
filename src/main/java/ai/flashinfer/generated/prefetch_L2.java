package ai.flashinfer.generated;

/** Generated from utils.cuh:587 (function). */
public final class prefetch_L2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_L2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** utils.cuh:587 */
    public static native void utils_prefetch_L2();
}
