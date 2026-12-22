package ai.flashinfer.generated;

/** Generated from attention/decode.cuh:640 (function). */
public final class get_heuristic_num_threads implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_heuristic_num_threads(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/decode.cuh:640 */
    public static native void attention_decode_get_heuristic_num_threads();
}
