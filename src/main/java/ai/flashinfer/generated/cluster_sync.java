package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:402 (function). */
public final class cluster_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public cluster_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:402 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_cluster_sync();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:66 */
    public static native void gemm_mm_mxfp8_smallm_sm107_cluster_sync();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:1250 */
    public static native void gemm_mm_mxfp8_smallm_sm107_cluster_sync_2();
}
