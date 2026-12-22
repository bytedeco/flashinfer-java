package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:83 (class). */
public final class CustomStride implements ai.flashinfer.NativeMappable {
    private final long address;
    public CustomStride(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/gather_tensor.hpp. */
    public native long func_();
    /** Mapped field from attention/blackwell/kernel/gather_tensor.hpp. */
    public native long stride_();
    /** attention/blackwell/kernel/gather_tensor.hpp:85 */
    public static native void attention_blackwell_kernel_gather_tensor_CustomStride();
}
