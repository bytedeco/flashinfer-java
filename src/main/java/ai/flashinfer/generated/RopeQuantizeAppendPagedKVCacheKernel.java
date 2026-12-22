package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:976 (function). */
public final class RopeQuantizeAppendPagedKVCacheKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeQuantizeAppendPagedKVCacheKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:976 */
    public static native void pos_enc_RopeQuantizeAppendPagedKVCacheKernel();
}
