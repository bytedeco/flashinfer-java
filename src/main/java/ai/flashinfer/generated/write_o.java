package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:656 (function). */
public final class write_o implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_o(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:656 */
    public static native void attention_mla_hopper_write_o();
    /** attention/mla.cuh:864 */
    public static native void attention_mla_write_o();
}
