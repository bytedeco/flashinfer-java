package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_cutlass_template_sm103.h:73 (function). */
public final class isStore256OutputAligned implements ai.flashinfer.NativeMappable {
    private final long address;
    public isStore256OutputAligned(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/fp4_gemm_cutlass_template_sm103.h:73 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_isStore256OutputAligned();
    /** gemm/fp4_gemm_cutlass_template_sm103.h:105 */
    public static native void gemm_fp4_gemm_cutlass_template_sm103_isStore256OutputAligned_2();
}
