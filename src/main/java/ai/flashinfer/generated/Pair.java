package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:103 (class). */
public final class Pair implements ai.flashinfer.NativeMappable {
    private final long address;
    public Pair(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from mamba/kernel_checkpointing_ssu_common.cuh. */
    public native long raw();
    /** Mapped field from mamba/kernel_checkpointing_ssu_common.cuh. */
    public native long raw_2();
}
