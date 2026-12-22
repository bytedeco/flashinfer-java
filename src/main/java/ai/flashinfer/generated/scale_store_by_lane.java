package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:334 (function). */
public final class scale_store_by_lane implements ai.flashinfer.NativeMappable {
    private final long address;
    public scale_store_by_lane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:334 */
    public static native void pos_enc_scale_store_by_lane();
}
