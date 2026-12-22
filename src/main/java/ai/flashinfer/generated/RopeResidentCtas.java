package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1275 (function). */
public final class RopeResidentCtas implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeResidentCtas(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1275 */
    public static native void pos_enc_RopeResidentCtas();
}
