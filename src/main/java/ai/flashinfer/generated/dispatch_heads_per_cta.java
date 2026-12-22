package ai.flashinfer.generated;

/** Generated from mamba/launch_checkpointing_ssu.cuh:33 (function). */
public final class dispatch_heads_per_cta implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_heads_per_cta(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/launch_checkpointing_ssu.cuh:33 */
    public static native void mamba_launch_checkpointing_ssu_dispatch_heads_per_cta();
}
