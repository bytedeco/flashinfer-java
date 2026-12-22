package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:195 (class). */
public final class TllmGenFmhaRunnerParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public TllmGenFmhaRunnerParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mQkvLayout();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mMaskType();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mKernelType();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mTileScheduler();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mMultiCtasKvMode();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mKeepGqaGenerationQueryTile();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long useGmemScale();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long outputScale();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long scaleSoftmaxLog2();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mMultiCtasKvScratchBytes();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long lseStrideTokens();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long lseScale();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long lseStrideHeads();
}
