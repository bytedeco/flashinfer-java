package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/noAuxTcKernels.h:29 (function). */
public final class invokeNoAuxTc implements ai.flashinfer.NativeMappable {
    private final long address;
    public invokeNoAuxTc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/noAuxTcKernels.h:29 */
    public static native void trtllm_fused_moe_noAuxTcKernels_invokeNoAuxTc();
}
