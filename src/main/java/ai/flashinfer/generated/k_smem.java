package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:307 (function). */
public final class k_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:307 */
    public static native void attention_persistent_k_smem();
    /** attention/prefill.cuh:2783 */
    public static native void attention_prefill_k_smem();
    /** attention/prefill.cuh:3581 */
    public static native void attention_prefill_k_smem_2();
    /** attention/prefill.cuh:4485 */
    public static native void attention_prefill_k_smem_3();
}
