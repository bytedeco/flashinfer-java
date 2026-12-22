package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:880 (function). */
public final class pipeline_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public pipeline_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:880 */
    public static native void attention_mla_hopper_pipeline_kv();
}
