package ai.flashinfer.generated;

/** Generated from megamoe/detail/fp4_decode.cuh:12 (function). */
public final class decode_fp4_word implements ai.flashinfer.NativeMappable {
    private final long address;
    public decode_fp4_word(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/fp4_decode.cuh:12 */
    public static native void megamoe_detail_fp4_decode_decode_fp4_word();
}
