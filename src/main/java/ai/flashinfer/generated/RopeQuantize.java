package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1374 (function). */
public final class RopeQuantize implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeQuantize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1374 */
    public static native void pos_enc_RopeQuantize();
}
