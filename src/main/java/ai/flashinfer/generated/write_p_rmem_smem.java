package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:622 (function). */
public final class write_p_rmem_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_p_rmem_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:622 */
    public static native void attention_mla_hopper_write_p_rmem_smem();
}
