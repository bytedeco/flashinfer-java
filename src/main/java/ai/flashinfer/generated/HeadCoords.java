package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:723 (class). */
public final class HeadCoords implements ai.flashinfer.NativeMappable {
    private final long address;
    public HeadCoords(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_checkpointing_ssu_main.cuh. */
    public native long outer();
}
