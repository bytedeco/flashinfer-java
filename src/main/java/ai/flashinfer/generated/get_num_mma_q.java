package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:130 (function). */
public final class get_num_mma_q implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_mma_q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:130 */
    public static native void attention_prefill_get_num_mma_q();
}
