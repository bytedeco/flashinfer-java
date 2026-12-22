package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:243 (function). */
public final class q_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public q_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:243 */
    public static native void attention_persistent_q_smem();
}
