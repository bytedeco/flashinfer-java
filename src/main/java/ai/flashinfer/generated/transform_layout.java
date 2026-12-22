package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:153 (function). */
public final class transform_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public transform_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/gather_tensor.hpp:153 */
    public static native void attention_blackwell_kernel_gather_tensor_transform_layout();
}
