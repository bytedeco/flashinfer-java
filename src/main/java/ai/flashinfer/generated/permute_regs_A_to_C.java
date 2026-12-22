package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:131 (function). */
public final class permute_regs_A_to_C implements ai.flashinfer.NativeMappable {
    private final long address;
    public permute_regs_A_to_C(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:131 */
    public static native void attention_hopper_utils_permute_regs_A_to_C();
}
