package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:208 (function). */
public final class q_smem_pe implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_smem_pe(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:208 */
    public static native void attention_mla_hopper_q_smem_pe();
    /** attention/mla.cuh:175 */
    public static native void attention_mla_q_smem_pe();
    /** attention/mla.cuh:590 */
    public static native void attention_mla_q_smem_pe_2();
}
