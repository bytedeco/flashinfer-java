package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:973 (function). */
public final class PrefillPlanWorkspaceSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public PrefillPlanWorkspaceSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:973 */
    public static native void attention_scheduler_PrefillPlanWorkspaceSize();
}
