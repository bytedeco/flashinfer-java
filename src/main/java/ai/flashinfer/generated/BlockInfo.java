package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/common/block_info.h:23 (class). */
public final class BlockInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public BlockInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/block_info.h. */
    public native long sum_s_q();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/block_info.h. */
    public native long sum_s_k();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/block_info.h. */
    public native long actual_seqlen_q();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/block_info.h. */
    public native long seqlen_k_cache();
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/common/block_info.h. */
    public native long actual_seqlen_k();
    /** attention/sm120/nvfp4_attention_sm120/common/block_info.h:26 */
    public static native void attention_sm120_nvfp4_attention_sm120_common_block_info_BlockInfo();
}
