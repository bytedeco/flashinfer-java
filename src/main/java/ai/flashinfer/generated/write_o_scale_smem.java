package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:784 (function). */
public final class write_o_scale_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_o_scale_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:784 */
    public static native void attention_mla_hopper_write_o_scale_smem();
}
