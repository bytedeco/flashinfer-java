package ai.flashinfer.generated;

/** Generated from mma.cuh:482 (function). */
public final class m16k32_rowsum_f8f8f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public m16k32_rowsum_f8f8f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:482 */
    public static native void mma_m16k32_rowsum_f8f8f32();
}
