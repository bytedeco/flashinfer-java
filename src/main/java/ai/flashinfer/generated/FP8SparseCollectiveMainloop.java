package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/mainloop_sparse_load.cuh:36 (class). */
public final class FP8SparseCollectiveMainloop implements ai.flashinfer.NativeMappable {
    private final long address;
    public FP8SparseCollectiveMainloop(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long layout_Q();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long k_stride_n();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long k_stride_h();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long k_page_stride();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long v_stride_n();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long v_stride_h();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long v_page_stride();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long page_size();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long window_left();
    /** Mapped field from attention/hopper/quantization/mainloop_sparse_load.cuh. */
    public native long additional_params();
}
