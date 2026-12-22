package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1482 (function). */
public final class repack_fp4_tile_to_16b implements ai.flashinfer.NativeMappable {
    private final long address;
    public repack_fp4_tile_to_16b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1482 */
    public static native void attention_prefill_repack_fp4_tile_to_16b();
}
