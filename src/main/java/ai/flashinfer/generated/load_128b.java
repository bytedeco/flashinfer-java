package ai.flashinfer.generated;

/** Generated from cp_async.cuh:72 (function). */
public final class load_128b implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_128b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cp_async.cuh:72 */
    public static native void cp_async_load_128b();
}
