package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/storage.cuh:1 (class). */
public final class PhysicalStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public PhysicalStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page_2();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier_2();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page_3();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier_3();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long pv_done_barrier();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long softmax_score_ready();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long softmax_done();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page_4();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier_4();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page_5();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier_5();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long pv_done_barrier_2();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long softmax_score_ready_2();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long softmax_done_2();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long physical_page_6();
    /** Mapped field from attention/mla_swa_sm90/device/storage.cuh. */
    public native long q_barrier_6();
}
