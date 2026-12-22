package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/traits.h:34 (class). */
public final class SharedStorageQKVOwithSF implements ai.flashinfer.NativeMappable {
    private final long address;
    public SharedStorageQKVOwithSF(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/kernel/traits.h. */
    public native long tile_count_semaphore();
}
