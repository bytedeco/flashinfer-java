package ai.flashinfer.generated;

/** Generated from experimental/resserve/grouped_q.cuh:22 (function). */
public final class QuantizeGroupedQ implements ai.flashinfer.NativeMappable {
    private final long address;
    public QuantizeGroupedQ(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** experimental/resserve/grouped_q.cuh:22 */
    public static native void experimental_resserve_grouped_q_QuantizeGroupedQ();
}
