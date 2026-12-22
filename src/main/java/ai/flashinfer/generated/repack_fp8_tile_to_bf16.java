package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1435 (function). */
public final class repack_fp8_tile_to_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public repack_fp8_tile_to_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1435 */
    public static native void attention_prefill_repack_fp8_tile_to_bf16();
}
