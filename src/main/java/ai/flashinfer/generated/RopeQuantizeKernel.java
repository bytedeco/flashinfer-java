package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:527 (function). */
public final class RopeQuantizeKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeQuantizeKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:527 */
    public static native void pos_enc_RopeQuantizeKernel();
}
