package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:71 (function). */
public final class write_o_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_o_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:71 */
    public static native void attention_persistent_write_o_();
}
