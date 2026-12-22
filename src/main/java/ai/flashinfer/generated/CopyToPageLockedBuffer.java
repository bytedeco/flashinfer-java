package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:52 (function). */
public final class CopyToPageLockedBuffer implements ai.flashinfer.NativeMappable {
    private final long address;
    public CopyToPageLockedBuffer(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:52 */
    public static native void attention_scheduler_CopyToPageLockedBuffer();
}
