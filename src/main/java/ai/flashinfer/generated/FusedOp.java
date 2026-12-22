package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1239 (class). */
public final class FusedOp implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedOp(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long ret();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long ret_2();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long ret_3();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long norm_out();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long norm_out_2();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long s_val();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_access_id();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_access_id_in_token();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_scale_factor();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_residual_val();
    /** Mapped field from comm/trtllm_allreduce_fusion.cuh. */
    public native long m_gamma_val();
    /** comm/trtllm_allreduce_fusion.cuh:1245 */
    public static native void comm_trtllm_allreduce_fusion_FusedOp();
}
