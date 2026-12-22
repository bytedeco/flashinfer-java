package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:550 (function). */
public final class QuantInt8GroupScalePackKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public QuantInt8GroupScalePackKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:550 */
    public static native void comm_ulysses_lowp_QuantInt8GroupScalePackKernel();
}
