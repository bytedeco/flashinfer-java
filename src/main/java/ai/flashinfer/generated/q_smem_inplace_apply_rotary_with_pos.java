package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1315 (function). */
public final class q_smem_inplace_apply_rotary_with_pos implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_smem_inplace_apply_rotary_with_pos(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1315 */
    public static native void attention_prefill_q_smem_inplace_apply_rotary_with_pos();
}
