package ai.flashinfer.generated;

/** Generated from mma.cuh:317 (function). */
public final class mma_sync_m16n16k16_row_col_f16f16f32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_sync_m16n16k16_row_col_f16f16f32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:317 */
    public static native void mma_mma_sync_m16n16k16_row_col_f16f16f32();
}
