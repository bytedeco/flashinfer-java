package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:191 (function). */
public final class load_q implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:191 */
    public static native void attention_mla_hopper_load_q();
    /** attention/mla.cuh:158 */
    public static native void attention_mla_load_q();
}
