package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:42 (class). */
public final class SharedStorage implements ai.flashinfer.NativeMappable {
    private final long address;
    public SharedStorage(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long tmem_base_ptr();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long pipelines();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long tensors();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long tmem_base_ptr_2();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long epilogue();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long mainloop();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long collective();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long thread();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long pipeline();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh. */
    public native long pipeline_2();
}
