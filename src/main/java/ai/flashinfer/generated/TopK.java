package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:297 (class). */
public final class TopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/common/reduceKernelUtils.cuh. */
    public native long i();
}
