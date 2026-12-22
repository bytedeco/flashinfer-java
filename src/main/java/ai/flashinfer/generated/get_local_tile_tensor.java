package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:64 (function). */
public final class get_local_tile_tensor implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_local_tile_tensor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:64 */
    public static native void attention_hopper_utils_get_local_tile_tensor();
    /** attention/blackwell/collective/fmha_common.hpp:40 */
    public static native void attention_blackwell_collective_fmha_common_get_local_tile_tensor();
}
