package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:74 (class). */
public final class smem_down_storage implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_down_storage(long address) { this.address = address; }
    @Override public long address() { return address; }
}
