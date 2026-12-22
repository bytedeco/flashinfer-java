package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2739 (function). */
public final class qo_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public qo_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2739 */
    public static native void attention_prefill_qo_smem();
    /** attention/prefill.cuh:3494 */
    public static native void attention_prefill_qo_smem_2();
    /** attention/prefill.cuh:4420 */
    public static native void attention_prefill_qo_smem_3();
}
