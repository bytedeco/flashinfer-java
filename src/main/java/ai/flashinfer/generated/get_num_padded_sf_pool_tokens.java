package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:78 (function). */
public final class get_num_padded_sf_pool_tokens implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_padded_sf_pool_tokens(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/layout.cuh:78 */
    public static native void megamoe_layout_get_num_padded_sf_pool_tokens();
}
