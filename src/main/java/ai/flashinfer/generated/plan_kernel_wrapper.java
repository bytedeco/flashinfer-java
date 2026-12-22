package ai.flashinfer.generated;

/** Generated from attention/blackwell/plan.cuh:146 (function). */
public final class plan_kernel_wrapper implements ai.flashinfer.NativeMappable {
    private final long address;
    public plan_kernel_wrapper(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/plan.cuh:146 */
    public static native void attention_blackwell_plan_plan_kernel_wrapper();
}
