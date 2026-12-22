package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu.cuh:217 (function). */
public final class exchange_ntile_state_store_global implements ai.flashinfer.NativeMappable {
    private final long address;
    public exchange_ntile_state_store_global(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu.cuh:217 */
    public static native void mamba_kernel_checkpointing_ssu_exchange_ntile_state_store_global();
}
