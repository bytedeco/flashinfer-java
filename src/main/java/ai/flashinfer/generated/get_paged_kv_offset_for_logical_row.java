package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:759 (function). */
public final class get_paged_kv_offset_for_logical_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_paged_kv_offset_for_logical_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:759 */
    public static native void attention_prefill_get_paged_kv_offset_for_logical_row();
}
