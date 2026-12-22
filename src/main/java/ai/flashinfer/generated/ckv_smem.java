package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:291 (function). */
public final class ckv_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public ckv_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:291 */
    public static native void attention_mla_hopper_ckv_smem();
    /** attention/mla.cuh:224 */
    public static native void attention_mla_ckv_smem();
    /** attention/mla.cuh:593 */
    public static native void attention_mla_ckv_smem_2();
    /** attention/mla.cuh:607 */
    public static native void attention_mla_ckv_smem_3();
    /** attention/mla.cuh:632 */
    public static native void attention_mla_ckv_smem_4();
}
