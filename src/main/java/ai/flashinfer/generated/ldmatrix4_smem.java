package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:326 (function). */
public final class ldmatrix4_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix4_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:326 */
    public static native void fused_moe_bf16_moe_decode_sm103_ldmatrix4_smem();
}
