package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:879 (function). */
public final class o_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public o_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:879 */
    public static native void attention_mla_o_smem();
}
