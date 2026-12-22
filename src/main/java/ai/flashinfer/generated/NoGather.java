package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:42 (class). */
public final class NoGather implements ai.flashinfer.NativeMappable {
    private final long address;
    public NoGather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/gather_tensor.hpp:43 */
    public static native void attention_blackwell_kernel_gather_tensor_NoGather();
}
