package ai.flashinfer.generated;

/** Generated from attention/heap.h:57 (function). */
public final class compare implements ai.flashinfer.NativeMappable {
    private final long address;
    public compare(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/heap.h:57 */
    public static native void attention_heap_compare();
}
