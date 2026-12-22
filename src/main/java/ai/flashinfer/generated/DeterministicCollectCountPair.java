package ai.flashinfer.generated;

/** Generated from topk.cuh:821 (class). */
public final class DeterministicCollectCountPair implements ai.flashinfer.NativeMappable {
    private final long address;
    public DeterministicCollectCountPair(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from topk.cuh. */
    public native long gt();
    /** Mapped field from topk.cuh. */
    public native long eq();
}
