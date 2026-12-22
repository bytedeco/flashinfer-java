package ai.flashinfer.generated;

/** Generated from mma.cuh:521 (function). */
public final class m16k16_rowsum_f16f16f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public m16k16_rowsum_f16f16f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:521 */
    public static native void mma_m16k16_rowsum_f16f16f32();
}
