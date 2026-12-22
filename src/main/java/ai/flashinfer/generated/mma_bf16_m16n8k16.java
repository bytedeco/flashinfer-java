package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/mma_sm120.cuh:78 (function). */
public final class mma_bf16_m16n8k16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_bf16_m16n8k16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:78 */
    public static native void attention_sparse_mla_sm120_arch_mma_sm120_mma_bf16_m16n8k16();
}
