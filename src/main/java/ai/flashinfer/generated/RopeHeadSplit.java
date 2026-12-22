package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1340 (function). */
public final class RopeHeadSplit implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeHeadSplit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1340 */
    public static native void pos_enc_RopeHeadSplit();
}
