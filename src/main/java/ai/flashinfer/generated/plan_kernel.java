package ai.flashinfer.generated;

/** Generated from attention/blackwell/plan.cuh:64 (function). */
public final class plan_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public plan_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/plan.cuh:64 */
    public static native void attention_blackwell_plan_plan_kernel();
}
