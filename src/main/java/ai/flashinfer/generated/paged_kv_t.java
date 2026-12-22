package ai.flashinfer.generated;

/** Generated from page.cuh:37 (class). */
public final class paged_kv_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public paged_kv_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from page.cuh. */
    public native long page_size();
    /** Mapped field from page.cuh. */
    public native long num_heads();
    /** Mapped field from page.cuh. */
    public native long head_dim();
    /** Mapped field from page.cuh. */
    public native long batch_size();
    /** Mapped field from page.cuh. */
    public native long stride_page();
    /** Mapped field from page.cuh. */
    public native long stride_n();
    /** Mapped field from page.cuh. */
    public native long stride_h();
    /** Mapped field from page.cuh. */
    public native long v_stride_page();
    /** Mapped field from page.cuh. */
    public native long v_stride_n();
    /** Mapped field from page.cuh. */
    public native long v_stride_h();
    /** page.cuh:67 */
    public static native void page_paged_kv_t();
    /** page.cuh:99 */
    public static native void page_paged_kv_t_2();
    /** page.cuh:136 */
    public static native void page_paged_kv_t_3();
    /** page.cuh:162 */
    public static native void page_paged_kv_t_4();
}
