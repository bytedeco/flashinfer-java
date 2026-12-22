package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/execution/kernel_launch.cuh:11 (function). */
public final class configure_dynamic_smem_per_device implements ai.flashinfer.NativeMappable {
    private final long address;
    public configure_dynamic_smem_per_device(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/execution/kernel_launch.cuh:11 */
    public static native void attention_sparse_mla_sm120_execution_kernel_launch_configure_dynamic_smem_per_device();
}
