package ai.flashinfer.generated;

/** Generated from topk.cuh:503 (function). */
public final class RadixSelectFromSharedMemory implements ai.flashinfer.NativeMappable {
    private final long address;
    public RadixSelectFromSharedMemory(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:503 */
    public static native void topk_RadixSelectFromSharedMemory();
}
