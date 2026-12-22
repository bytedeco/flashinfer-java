package ai.flashinfer.generated;

/** Generated from comm/ulysses_all_to_all.cuh:94 (class). */
public final class UlyssesA2A implements ai.flashinfer.NativeMappable {
    private final long address;
    public UlyssesA2A(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long rank_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long world_size_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long signal_slots_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long max_blocks_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long full_nvlink_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long sg_();
    /** Mapped field from comm/ulysses_all_to_all.cuh. */
    public native long out_ptrs_();
}
