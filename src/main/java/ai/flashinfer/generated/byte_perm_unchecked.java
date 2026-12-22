package ai.flashinfer.generated;

/** Generated from megamoe/detail/fp4_decode.cuh:6 (function). */
public final class byte_perm_unchecked implements ai.flashinfer.NativeMappable {
    private final long address;
    public byte_perm_unchecked(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/fp4_decode.cuh:6 */
    public static native void megamoe_detail_fp4_decode_byte_perm_unchecked();
}
