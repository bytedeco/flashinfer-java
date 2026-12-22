package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:275 (function). */
public final class load_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:275 */
    public static native void attention_mla_hopper_load_kv();
    /** attention/mla.cuh:208 */
    public static native void attention_mla_load_kv();
}
