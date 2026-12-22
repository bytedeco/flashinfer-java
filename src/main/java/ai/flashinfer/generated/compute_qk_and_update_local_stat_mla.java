package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:858 (function). */
public final class compute_qk_and_update_local_stat_mla implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_qk_and_update_local_stat_mla(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:858 */
    public static native void attention_decode_compute_qk_and_update_local_stat_mla();
}
