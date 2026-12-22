package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:173 (function). */
public final class MakeTypedKernelLaunch implements ai.flashinfer.NativeMappable {
    private final long address;
    public MakeTypedKernelLaunch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:173 */
    public static native void fused_moe_da_moe_MakeTypedKernelLaunch();
}
