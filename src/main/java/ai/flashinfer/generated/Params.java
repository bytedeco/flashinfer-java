package ai.flashinfer.generated;

/** Generated from comm/allreduce_fusion_ws2_specialized.cuh:126 (class). */
public final class Params implements ai.flashinfer.NativeMappable {
    private final long address;
    public Params(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long slot_vec();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long hdr_vec();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long eps();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long weight_bias();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long group_id();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long group_id_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long group_id_3();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_store_O();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_Q();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_SFQ();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_K();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_SFK();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_Vt();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_SFVt();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_DS();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long total_blocks();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long num_blocks_m();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long is_causal();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long sm_scale();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long num_qo_heads();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long layout_Q();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long layout_K();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long layout_V();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_Q_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long window_left();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long k_page_stride();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long v_page_stride();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long page_size();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long additional_params();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long layout_Q_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long tma_load_Q_3();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long k_stride_n();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long k_stride_h();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long k_page_stride_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long v_stride_n();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long v_stride_h();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long v_page_stride_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long page_size_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long window_left_2();
    /** Mapped field from comm/allreduce_fusion_ws2_specialized.cuh. */
    public native long additional_params_2();
}
