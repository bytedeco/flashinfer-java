package ai.flashinfer.generated;

/** Generated from sampling.cuh:2416 (function). */
public final class aggregate_relu_q_minus_p implements ai.flashinfer.NativeMappable {
    private final long address;
    public aggregate_relu_q_minus_p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:2416 */
    public static native void sampling_aggregate_relu_q_minus_p();
}
