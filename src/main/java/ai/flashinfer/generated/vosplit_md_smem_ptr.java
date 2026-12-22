package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:320 (function). */
public final class vosplit_md_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public vosplit_md_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:320 */
    public static native void attention_prefill_vosplit_md_smem_ptr();
}
