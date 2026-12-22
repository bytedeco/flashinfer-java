package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:310 (function). */
public final class rope_cos_sin_by_lane implements ai.flashinfer.NativeMappable {
    private final long address;
    public rope_cos_sin_by_lane(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:310 */
    public static native void pos_enc_rope_cos_sin_by_lane();
}
