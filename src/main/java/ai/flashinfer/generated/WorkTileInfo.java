package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:44 (class). */
public final class WorkTileInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public WorkTileInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h. */
    public native long tile_idx();
}
