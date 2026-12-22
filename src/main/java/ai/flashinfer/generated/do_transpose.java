package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/kernel_traits.cuh:150 (function). */
public final class do_transpose implements ai.flashinfer.NativeMappable {
    private final long address;
    public do_transpose(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/quantization/kernel_traits.cuh:150 */
    public static native void attention_hopper_quantization_kernel_traits_do_transpose();
}
