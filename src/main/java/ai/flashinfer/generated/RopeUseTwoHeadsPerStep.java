package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1315 (function). */
public final class RopeUseTwoHeadsPerStep implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeUseTwoHeadsPerStep(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1315 */
    public static native void pos_enc_RopeUseTwoHeadsPerStep();
}
