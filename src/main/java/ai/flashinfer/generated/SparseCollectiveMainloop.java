package ai.flashinfer.generated;

/** Generated from attention/hopper/sparse_mainloop.cuh:35 (class). */
public final class SparseCollectiveMainloop implements ai.flashinfer.NativeMappable {
    private final long address;
    public SparseCollectiveMainloop(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long layout_Q();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long layout_K();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long layout_V();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long window_left();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long k_page_stride();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long v_page_stride();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long page_size();
    /** Mapped field from attention/hopper/sparse_mainloop.cuh. */
    public native long additional_params();
}
