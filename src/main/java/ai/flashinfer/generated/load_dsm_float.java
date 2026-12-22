package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/memory.cuh:130 (function). */
public final class load_dsm_float implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_dsm_float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/memory.cuh:130 */
    public static native void attention_mla_swa_sm90_device_memory_load_dsm_float();
}
