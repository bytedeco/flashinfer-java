package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:245 (function). */
public final class prefetch_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public prefetch_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:245 */
    public static native void attention_mla_hopper_prefetch_offset();
}
