package ai.flashinfer.generated;

/** Generated from cp_async.cuh:47 (function). */
public final class commit_group implements ai.flashinfer.NativeMappable {
    private final long address;
    public commit_group(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cp_async.cuh:47 */
    public static native void cp_async_commit_group();
}
