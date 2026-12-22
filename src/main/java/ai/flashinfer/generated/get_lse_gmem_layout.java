package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:60 (function). */
public final class get_lse_gmem_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_lse_gmem_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:60 */
    public static native void attention_hopper_utils_get_lse_gmem_layout();
}
