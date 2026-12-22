package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:524 (function). */
public final class refill_k implements ai.flashinfer.NativeMappable {
    private final long address;
    public refill_k(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:524 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_mainloop_refill_k();
}
