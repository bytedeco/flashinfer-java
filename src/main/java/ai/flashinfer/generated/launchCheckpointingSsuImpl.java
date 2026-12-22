package ai.flashinfer.generated;

/** Generated from mamba/launch_checkpointing_ssu.cuh:62 (function). */
public final class launchCheckpointingSsuImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public launchCheckpointingSsuImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/launch_checkpointing_ssu.cuh:62 */
    public static native void mamba_launch_checkpointing_ssu_launchCheckpointingSsuImpl();
}
