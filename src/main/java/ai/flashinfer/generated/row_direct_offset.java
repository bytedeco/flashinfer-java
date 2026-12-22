package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/memory.cuh:137 (function). */
public final class row_direct_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public row_direct_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/memory.cuh:137 */
    public static native void attention_mla_swa_sm90_device_memory_row_direct_offset();
}
