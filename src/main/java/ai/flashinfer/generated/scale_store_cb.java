package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_precompute.cuh:306 (function). */
public final class scale_store_cb implements ai.flashinfer.NativeMappable {
    private final long address;
    public scale_store_cb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:306 */
    public static native void mamba_kernel_checkpointing_ssu_precompute_scale_store_cb();
}
