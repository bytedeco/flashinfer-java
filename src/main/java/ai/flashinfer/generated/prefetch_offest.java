package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:40 (function). */
public final class prefetch_offest implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_offest(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:40 */
    public static native void attention_persistent_prefetch_offest();
}
