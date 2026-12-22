package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:142 (function). */
public final class normalize_d implements ai.flashinfer.NativeMappable {
    private final long address;
    public normalize_d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:142 */
    public static native void attention_persistent_normalize_d();
}
