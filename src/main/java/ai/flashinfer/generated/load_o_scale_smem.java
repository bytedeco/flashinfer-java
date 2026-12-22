package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:797 (function). */
public final class load_o_scale_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_o_scale_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:797 */
    public static native void attention_mla_hopper_load_o_scale_smem();
}
