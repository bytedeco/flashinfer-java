package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:95 (function). */
public final class nvfp4_sf4_to_packed2x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public nvfp4_sf4_to_packed2x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:95 */
    public static native void attention_prefill_nvfp4_sf4_to_packed2x2();
}
