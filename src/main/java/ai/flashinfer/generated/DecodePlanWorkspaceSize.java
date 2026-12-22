package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:538 (function). */
public final class DecodePlanWorkspaceSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public DecodePlanWorkspaceSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:538 */
    public static native void attention_scheduler_DecodePlanWorkspaceSize();
}
