package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_w8a8_up_down_acc.cuh:38 (class). */
public final class smem_layout implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_layout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_x_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_up_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_down_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long persistent_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long overlay();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long up_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long down_bytes();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long total();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_x_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_up_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long scale_down_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long persistent_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long overlay_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long up_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long down_bytes_2();
    /** Mapped field from colonels/fused_moe_w8a8_up_down_acc.cuh. */
    public native long total_2();
    /** colonels/fused_moe_w8a8_up_down_acc.cuh:55 */
    public static native void colonels_fused_moe_w8a8_up_down_acc_smem_layout();
    /** colonels/fused_moe_w8a8_up_down_acc_persistent.cuh:58 */
    public static native void colonels_fused_moe_w8a8_up_down_acc_persistent_smem_layout();
}
