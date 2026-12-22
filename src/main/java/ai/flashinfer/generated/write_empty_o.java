package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:816 (function). */
public final class write_empty_o implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_empty_o(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:816 */
    public static native void attention_mla_write_empty_o();
}
