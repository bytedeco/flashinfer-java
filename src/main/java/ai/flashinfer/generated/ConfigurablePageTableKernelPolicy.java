package ai.flashinfer.generated;

/** Generated from topk.cuh:1044 (class). */
public final class ConfigurablePageTableKernelPolicy implements ai.flashinfer.NativeMappable {
    private final long address;
    public ConfigurablePageTableKernelPolicy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from topk.cuh. */
    public native long input_stride();
    /** Mapped field from topk.cuh. */
    public native long page_bits();
    /** Mapped field from topk.cuh. */
    public native long input_stride_2();
}
