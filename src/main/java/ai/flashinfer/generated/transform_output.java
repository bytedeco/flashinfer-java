package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2325 (function). */
public final class transform_output implements ai.flashinfer.NativeMappable {
    private final long address;
    public transform_output(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2325 */
    public static native void attention_prefill_transform_output();
}
