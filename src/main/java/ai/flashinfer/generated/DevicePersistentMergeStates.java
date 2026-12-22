package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:767 (function). */
public final class DevicePersistentMergeStates implements ai.flashinfer.NativeMappable {
    private final long address;
    public DevicePersistentMergeStates(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:767 */
    public static native void attention_mla_DevicePersistentMergeStates();
}
