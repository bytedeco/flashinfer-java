package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_bf16_up_down_acc_persistent.cuh:35 (class). */
public final class smem_persistent implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_persistent(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr_2();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr_3();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long down_done();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr_4();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr_5();
    /** Mapped field from colonels/fused_moe_bf16_up_down_acc_persistent.cuh. */
    public native long tmem_addr_6();
}
