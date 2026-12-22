package ai.flashinfer.generated;

/** Generated from cp_async.cuh:57 (function). */
public final class wait_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cp_async.cuh:57 */
    public static native void cp_async_wait_group();
}
