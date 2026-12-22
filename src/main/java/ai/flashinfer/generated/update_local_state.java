package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:133 (function). */
public final class update_local_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_local_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:133 */
    public static native void attention_decode_update_local_state();
}
