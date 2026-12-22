package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_template_sm120.h:152 (function). */
public final class runFp4GemmImpl implements ai.flashinfer.NativeMappable {
    private final long address;
    public runFp4GemmImpl(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_template_sm120.h:152 */
    public static native void gemm_fp4_gemm_template_sm120_runFp4GemmImpl();
}
