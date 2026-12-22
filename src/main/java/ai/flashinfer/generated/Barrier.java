package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1169 (class). */
public final class Barrier implements ai.flashinfer.NativeMappable {
    private final long address;
    public Barrier(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long flag();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long flag_2();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_flag_value();
    /** comm/trtllm_allreduce_fusion.cuh:1173 */
    public static native void comm_trtllm_allreduce_fusion_Barrier();
}
