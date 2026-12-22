package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:64 (class). */
public final class StridedGather implements ai.flashinfer.NativeMappable {
    private final long address;
    public StridedGather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/kernel/gather_tensor.hpp. */
    public native long stride_();
    /** attention/blackwell/kernel/gather_tensor.hpp:66 */
    public static native void attention_blackwell_kernel_gather_tensor_StridedGather();
}
