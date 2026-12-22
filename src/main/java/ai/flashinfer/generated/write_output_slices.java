package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/memory.cuh:35 (function). */
public final class write_output_slices implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_output_slices(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/memory.cuh:35 */
    public static native void attention_mla_swa_sm90_device_memory_write_output_slices();
}
