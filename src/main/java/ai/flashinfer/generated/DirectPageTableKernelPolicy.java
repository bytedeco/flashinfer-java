package ai.flashinfer.generated;

/** Generated from topk.cuh:1022 (class). */
public final class DirectPageTableKernelPolicy implements ai.flashinfer.NativeMappable {
    private final long address;
    public DirectPageTableKernelPolicy(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from topk.cuh. */
    public native long max_len();
    /** Mapped field from topk.cuh. */
    public native long vec_size();
    /** Mapped field from topk.cuh. */
    public native long nullptr();
}
