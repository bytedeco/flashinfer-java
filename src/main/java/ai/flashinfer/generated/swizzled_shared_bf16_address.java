package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/memory.cuh:6 (function). */
public final class swizzled_shared_bf16_address implements ai.flashinfer.NativeMappable {
    private final long address;
    public swizzled_shared_bf16_address(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/memory.cuh:6 */
    public static native void attention_mla_swa_sm90_device_memory_swizzled_shared_bf16_address();
}
