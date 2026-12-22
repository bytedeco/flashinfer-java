package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:875 (function). */
public final class mxfp8_sf_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public mxfp8_sf_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:875 */
    public static native void comm_trtllm_allreduce_fusion_mxfp8_sf_offset();
}
