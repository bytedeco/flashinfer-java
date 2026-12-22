package ai.flashinfer.generated;

/** Generated from attention/blackwell/kernel/gather_tensor.hpp:48 (class). */
public final class IndexedGather implements ai.flashinfer.NativeMappable {
    private final long address;
    public IndexedGather(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/blackwell/kernel/gather_tensor.hpp:50 */
    public static native void attention_blackwell_kernel_gather_tensor_IndexedGather();
}
