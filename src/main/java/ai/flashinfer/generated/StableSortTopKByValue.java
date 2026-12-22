package ai.flashinfer.generated;

/** Generated from topk.cuh:3235 (function). */
public final class StableSortTopKByValue implements ai.flashinfer.NativeMappable {
    private final long address;
    public StableSortTopKByValue(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:3235 */
    public static native void topk_StableSortTopKByValue();
}
