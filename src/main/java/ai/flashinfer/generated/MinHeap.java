package ai.flashinfer.generated;

/** Generated from attention/heap.h:30 (class). */
public final class MinHeap implements ai.flashinfer.NativeMappable {
    private final long address;
    public MinHeap(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/heap.h. */
    public native long minElement();
}
