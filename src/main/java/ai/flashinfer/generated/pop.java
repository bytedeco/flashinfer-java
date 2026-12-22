package ai.flashinfer.generated;

/** Generated from attention/heap.h:45 (function). */
public final class pop implements ai.flashinfer.NativeMappable {
    private final long address;
    public pop(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/heap.h:45 */
    public static native void attention_heap_pop();
}
