package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:255 (function). */
public final class scale_store_partial_chunk implements ai.flashinfer.NativeMappable {
    private final long address;
    public scale_store_partial_chunk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:255 */
    public static native void pos_enc_scale_store_partial_chunk();
}
