package ai.flashinfer.generated;

/** Generated from layout.cuh:49 (class). */
public final class tensor_info_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public tensor_info_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from layout.cuh. */
    public native long qo_len();
    /** Mapped field from layout.cuh. */
    public native long kv_len();
    /** Mapped field from layout.cuh. */
    public native long num_qo_heads();
    /** Mapped field from layout.cuh. */
    public native long num_kv_heads();
    /** Mapped field from layout.cuh. */
    public native long q_stride_n();
    /** Mapped field from layout.cuh. */
    public native long q_stride_h();
    /** Mapped field from layout.cuh. */
    public native long kv_stride_n();
    /** Mapped field from layout.cuh. */
    public native long kv_stride_h();
    /** Mapped field from layout.cuh. */
    public native long head_dim();
    /** layout.cuh:60 */
    public static native void layout_tensor_info_t();
    /** layout.cuh:74 */
    public static native void layout_tensor_info_t_2();
}
