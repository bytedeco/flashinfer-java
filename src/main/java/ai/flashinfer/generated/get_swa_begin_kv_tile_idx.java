package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:36 (function). */
public final class get_swa_begin_kv_tile_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_swa_begin_kv_tile_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:36 */
    public static native void attention_hopper_utils_get_swa_begin_kv_tile_idx();
}
