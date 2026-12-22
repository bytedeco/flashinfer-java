package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/arch/common.cuh:48 (function). */
public final class to_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public to_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/arch/common.cuh:48 */
    public static native void attention_sparse_mla_sm120_arch_common_to_bf16();
}
