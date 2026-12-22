package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2499 (function). */
public final class write_o_reg_gmem implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_o_reg_gmem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2499 */
    public static native void attention_prefill_write_o_reg_gmem();
}
