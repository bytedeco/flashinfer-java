package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:258 (class). */
public final class Probe implements ai.flashinfer.NativeMappable {
    private final long address;
    public Probe(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long v();
}
