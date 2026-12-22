package ai.flashinfer.generated;

/** Generated from topk.cuh:157 (class). */
public final class RadixRowState implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixRowState(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from topk.cuh. */
    public native long remaining_k();
    /** Mapped field from topk.cuh. */
    public native long prefix();
    /** Mapped field from topk.cuh. */
    public native long arrival_counter();
    /** Mapped field from topk.cuh. */
    public native long output_counter();
    /** Mapped field from topk.cuh. */
    public native long sum_topk();
}
