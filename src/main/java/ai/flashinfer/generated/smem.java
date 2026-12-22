package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:699 (function). */
public final class smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:699 */
    public static native void attention_prefill_smem();
    /** attention/prefill.cuh:790 */
    public static native void attention_prefill_smem_2();
}
