package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunnerParams.h:451 (class). */
public final class TllmGenSelectKernelParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public TllmGenSelectKernelParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mKernelType();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mHeadDimPerCtaV();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mMultiCtasKvMode();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mForceGmemReduction();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mMaskType();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mNumTokensPerPage();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mDynamicNumTokensPerPage();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mReuseSmemKForV();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mSelectNewKernel();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mSkipsSoftmaxWhenPossible();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mUseFp16Softmax();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mUsesSpcompress();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mFusesDsv4InvRopeFp8Quant();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mTileScheduler();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mTileSizeQ();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mTileSizeKv();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mUses2CtaMma();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mGroupsTokensHeadsQ();
    /** Mapped field from trtllm/fmha/fmhaRunnerParams.h. */
    public native long mBf16QFp8KvTransformMode();
}
