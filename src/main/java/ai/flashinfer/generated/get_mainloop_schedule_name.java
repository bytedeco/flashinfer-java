package ai.flashinfer.generated;

/** Generated from gemm/cutlass_gemm_configs.h:174 (function). */
public final class get_mainloop_schedule_name implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_mainloop_schedule_name(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/cutlass_gemm_configs.h:174 */
    public static native void gemm_cutlass_gemm_configs_get_mainloop_schedule_name();
}
