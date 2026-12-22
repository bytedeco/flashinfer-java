package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1529 (function). */
public final class repack_kv_tile_to_16b implements ai.flashinfer.NativeMappable {
    private final long address;
    public repack_kv_tile_to_16b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1529 */
    public static native void attention_prefill_repack_kv_tile_to_16b();
}
