package ai.flashinfer.generated;

/** Generated from mamba/launch_checkpointing_ssu.cuh:46 (function). */
public final class dispatch_precompute_num_warps implements ai.flashinfer.NativeMappable {
    private final long address;
    public dispatch_precompute_num_warps(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/launch_checkpointing_ssu.cuh:46 */
    public static native void mamba_launch_checkpointing_ssu_dispatch_precompute_num_warps();
}
