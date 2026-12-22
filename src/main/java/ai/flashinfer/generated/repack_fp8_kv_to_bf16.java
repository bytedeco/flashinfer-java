package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:352 (function). */
public final class repack_fp8_kv_to_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public repack_fp8_kv_to_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:352 */
    public static native void attention_mla_hopper_repack_fp8_kv_to_bf16();
    /** attention/mla.cuh:314 */
    public static native void attention_mla_repack_fp8_kv_to_bf16();
}
