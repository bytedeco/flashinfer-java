package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1503 (function). */
public final class RopeQuantizeAppendPagedKVCache implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeQuantizeAppendPagedKVCache(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1503 */
    public static native void pos_enc_RopeQuantizeAppendPagedKVCache();
}
