package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:631 (function). */
public final class p_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public p_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:631 */
    public static native void attention_mla_hopper_p_smem();
    /** attention/mla.cuh:649 */
    public static native void attention_mla_p_smem();
}
