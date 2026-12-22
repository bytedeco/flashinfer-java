package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:213 (function). */
public final class QuantVFP8WithScaleKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public QuantVFP8WithScaleKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:213 */
    public static native void comm_ulysses_lowp_QuantVFP8WithScaleKernel();
}
