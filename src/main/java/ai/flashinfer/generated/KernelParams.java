package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_gather.cuh:205 (class). */
public final class KernelParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public KernelParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long shard_packs();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long pack_stride();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long max_blocks();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long world_size();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long flag_base_word();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long call_epoch_word();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long call_blocks_arrived_word();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long output_packs();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long pack_stride_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long max_blocks_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long world_size_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long rank();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long flag_base_word_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long call_epoch_word_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long call_blocks_arrived_word_2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaQ_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaK_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaKSlidingWindowKvPool_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaV_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaO_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaKSf_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long tmaVSf_();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mLeftSlidingWindow();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mRightSlidingWindow();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mBatchSize();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mChunkedAttentionSizeLog2();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mDsv4ScaleBufM();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mInflateMax();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mLogNumEltsPerSageAttnBlkK();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mLogNumEltsPerSageAttnBlkP();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mLogNumEltsPerSageAttnBlkQ();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mLogNumEltsPerSageAttnBlkV();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mMaxNumCtasQ();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mMaxNumCtasKv();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mMaxNumPagesPerSeqKv();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mNumHeadsKv();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mNumHeadsQ();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long mNumHeadsQPerKv();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long params();
    /** Mapped field from comm/pcie_ipc_all_gather.cuh. */
    public native long params_2();
}
