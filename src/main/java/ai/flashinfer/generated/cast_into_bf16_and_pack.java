package ai.flashinfer.generated;

/** Generated from megamoe/detail/common.cuh:242 (function). */
public final class cast_into_bf16_and_pack implements ai.flashinfer.NativeMappable {
    private final long address;
    public cast_into_bf16_and_pack(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/detail/common.cuh:242 */
    public static native void megamoe_detail_common_cast_into_bf16_and_pack();
}
