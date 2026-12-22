package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:76 (function). */
public final class get_lse_local_tile_tensor implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_lse_local_tile_tensor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:76 */
    public static native void attention_hopper_utils_get_lse_local_tile_tensor();
}
