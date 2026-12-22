package ai.flashinfer.generated;

/** Generated from attention/blackwell/plan.cuh:29 (function). */
public final class min implements ai.flashinfer.NativeMappable {
    private final long address;
    public min(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/plan.cuh:29 */
    public static native void attention_blackwell_plan_min();
    /** attention/blackwell/collective/fmha_fusion.hpp:124 */
    public static native void attention_blackwell_collective_fmha_fusion_min();
}
