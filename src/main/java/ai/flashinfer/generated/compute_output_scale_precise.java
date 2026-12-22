package ai.flashinfer.generated;

/** Generated from experimental/resserve/quant_utils.cuh:154 (function). */
public final class compute_output_scale_precise implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_output_scale_precise(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** experimental/resserve/quant_utils.cuh:154 */
    public static native void experimental_resserve_quant_utils_compute_output_scale_precise();
}
