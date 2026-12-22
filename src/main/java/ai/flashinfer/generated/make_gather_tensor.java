package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:133 (function). */
public final class make_gather_tensor implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_gather_tensor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/gather_tensor.hpp:133 */
    public static native void attention_blackwell_kernel_gather_tensor_make_gather_tensor();
}
