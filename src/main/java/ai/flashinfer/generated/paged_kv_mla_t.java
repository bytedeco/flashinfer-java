package ai.flashinfer.generated;

/** Generated from page.cuh:903 (class). */
public final class paged_kv_mla_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public paged_kv_mla_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from page.cuh. */
    public native long page_size();
    /** Mapped field from page.cuh. */
    public native long head_dim_ckv();
    /** Mapped field from page.cuh. */
    public native long head_dim_kpe();
    /** Mapped field from page.cuh. */
    public native long batch_size();
    /** Mapped field from page.cuh. */
    public native long stride_page_ckv();
    /** Mapped field from page.cuh. */
    public native long stride_page_kpe();
    /** Mapped field from page.cuh. */
    public native long stride_n_ckv();
    /** Mapped field from page.cuh. */
    public native long stride_n_kpe();
    /** page.cuh:931 */
    public static native void page_paged_kv_mla_t();
    /** page.cuh:959 */
    public static native void page_paged_kv_mla_t_2();
    /** page.cuh:995 */
    public static native void page_paged_kv_mla_t_3();
}
