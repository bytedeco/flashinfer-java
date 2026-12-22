package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/DevKernel.h:54 (function). */
public final class activeTokenCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public activeTokenCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/DevKernel.h:54 */
    public static native void trtllm_fused_moe_DevKernel_activeTokenCount();
}
