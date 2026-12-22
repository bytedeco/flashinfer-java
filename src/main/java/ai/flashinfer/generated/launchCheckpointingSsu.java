package ai.flashinfer.generated;

/** Generated from mamba/launch_checkpointing_ssu.cuh:400 (function). */
public final class launchCheckpointingSsu implements ai.flashinfer.NativeMappable {
    private final long address;
    public launchCheckpointingSsu(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/launch_checkpointing_ssu.cuh:400 */
    public static native void mamba_launch_checkpointing_ssu_launchCheckpointingSsu();
}
