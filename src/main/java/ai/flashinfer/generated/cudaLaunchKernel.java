package ai.flashinfer.generated;

/** Generated from topk.cuh:2078 (function). */
public final class cudaLaunchKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaLaunchKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:2078 */
    public static native void topk_cudaLaunchKernel();
    /** topk.cuh:3148 */
    public static native void topk_cudaLaunchKernel_2();
    /** topk.cuh:3251 */
    public static native void topk_cudaLaunchKernel_3();
    /** topk.cuh:3311 */
    public static native void topk_cudaLaunchKernel_4();
    /** fused_moe/da_moe.cuh:129 */
    public static native void fused_moe_da_moe_cudaLaunchKernel();
}
