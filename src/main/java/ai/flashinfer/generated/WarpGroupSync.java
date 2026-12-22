package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:59 (class). */
public final class WarpGroupSync implements ai.flashinfer.NativeMappable {
    private final long address;
    public WarpGroupSync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh. */
    public native long val();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh. */
    public native long val_2();
}
