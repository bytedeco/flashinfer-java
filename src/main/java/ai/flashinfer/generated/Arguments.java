package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:105 (class). */
public final class Arguments implements ai.flashinfer.NativeMappable {
    private final long address;
    public Arguments(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long num_qo_heads();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long num_qo_heads_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_Q();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_K();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_V();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long window_left();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long k_page_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long v_page_stride();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long page_size();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long additional_params();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_Q_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long k_stride_n();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long k_stride_h();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long k_page_stride_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long v_stride_n();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long v_stride_h();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long v_page_stride_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long page_size_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long window_left_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long additional_params_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_Q_3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_K_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_V_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long window_left_3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long additional_params_3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_Q_4();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_K_3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long layout_V_3();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long window_left_4();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long additional_params_4();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long problem_shape();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dQ();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dNewK();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dNewV();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dCacheK();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dCacheV();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long dO();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long problem_shape_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long mainloop();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh. */
    public native long epilogue();
}
