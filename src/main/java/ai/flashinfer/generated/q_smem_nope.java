package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:206 (function). */
public final class q_smem_nope implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_smem_nope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:206 */
    public static native void attention_mla_hopper_q_smem_nope();
    /** attention/mla.cuh:173 */
    public static native void attention_mla_q_smem_nope();
    /** attention/mla.cuh:589 */
    public static native void attention_mla_q_smem_nope_2();
}
