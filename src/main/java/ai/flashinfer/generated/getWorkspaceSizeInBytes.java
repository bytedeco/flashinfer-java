package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:250 (function). */
public final class getWorkspaceSizeInBytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public getWorkspaceSizeInBytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/runner.h:250 */
    public static native void trtllm_fused_moe_runner_getWorkspaceSizeInBytes();
    /** trtllm/fused_moe/runner.h:306 */
    public static native void trtllm_fused_moe_runner_getWorkspaceSizeInBytes_2();
}
