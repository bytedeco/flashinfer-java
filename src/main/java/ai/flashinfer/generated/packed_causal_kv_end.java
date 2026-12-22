package ai.flashinfer.generated;

/** Generated from attention/scheduler.cuh:1004 (function). */
public final class packed_causal_kv_end implements ai.flashinfer.NativeMappable {
    private final long address;
    public packed_causal_kv_end(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/scheduler.cuh:1004 */
    public static native void attention_scheduler_packed_causal_kv_end();
}
