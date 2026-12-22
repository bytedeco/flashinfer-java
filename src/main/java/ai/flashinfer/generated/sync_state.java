package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:157 (function). */
public final class sync_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public sync_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:157 */
    public static native void attention_decode_sync_state();
}
