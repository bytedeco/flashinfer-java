package ai.flashinfer.generated;

/** Generated from trtllm/common.h:295 (function). */
public final class get_size_in_bits implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_size_in_bits(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common.h:295 */
    public static native void trtllm_common_get_size_in_bits();
}
