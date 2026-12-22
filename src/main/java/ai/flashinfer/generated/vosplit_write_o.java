package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2603 (function). */
public final class vosplit_write_o implements ai.flashinfer.NativeMappable {
    private final long address;
    public vosplit_write_o(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2603 */
    public static native void attention_prefill_vosplit_write_o();
    /** attention/prefill.cuh:3357 */
    public static native void attention_prefill_vosplit_write_o_2();
    /** attention/prefill.cuh:4216 */
    public static native void attention_prefill_vosplit_write_o_3();
}
