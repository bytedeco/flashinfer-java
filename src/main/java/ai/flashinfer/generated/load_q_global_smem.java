package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1241 (function). */
public final class load_q_global_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_q_global_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1241 */
    public static native void attention_prefill_load_q_global_smem();
}
