package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:297 (function). */
public final class kpe_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public kpe_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:297 */
    public static native void attention_mla_hopper_kpe_smem();
    /** attention/mla.cuh:226 */
    public static native void attention_mla_kpe_smem();
    /** attention/mla.cuh:596 */
    public static native void attention_mla_kpe_smem_2();
    /** attention/mla.cuh:608 */
    public static native void attention_mla_kpe_smem_3();
}
