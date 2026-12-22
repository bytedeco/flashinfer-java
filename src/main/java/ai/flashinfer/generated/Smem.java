package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:405 (class). */
public final class Smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public Smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long e();
}
