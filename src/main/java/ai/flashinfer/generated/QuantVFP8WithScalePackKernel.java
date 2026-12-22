package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:271 (function). */
public final class QuantVFP8WithScalePackKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public QuantVFP8WithScalePackKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:271 */
    public static native void comm_ulysses_lowp_QuantVFP8WithScalePackKernel();
}
