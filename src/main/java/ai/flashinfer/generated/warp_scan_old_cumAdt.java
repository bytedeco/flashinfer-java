package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_main.cuh:269 (function). */
public final class warp_scan_old_cumAdt implements ai.flashinfer.NativeMappable {
    private final long address;
    public warp_scan_old_cumAdt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_main.cuh:269 */
    public static native void mamba_kernel_checkpointing_ssu_main_warp_scan_old_cumAdt();
}
