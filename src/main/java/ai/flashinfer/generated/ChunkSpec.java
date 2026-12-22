package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:182 (class). */
public final class ChunkSpec implements ai.flashinfer.NativeMappable {
    private final long address;
    public ChunkSpec(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long q_slots();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long k_slots();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long main_bytes();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long q_scale_bytes();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long k_scale_bytes();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long raw_chunk_bytes();
    /** Mapped field from comm/ulysses_lowp.cuh. */
    public native long chunk_bytes();
}
