package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:233 (class). */
public final class SmemSwizzle implements ai.flashinfer.NativeMappable {
    private final long address;
    public SmemSwizzle(long address) { this.address = address; }
    @Override public long address() { return address; }
}
