package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:772 (function). */
public final class convert_s_to_p implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_s_to_p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:772 */
    public static native void attention_mla_hopper_convert_s_to_p();
}
