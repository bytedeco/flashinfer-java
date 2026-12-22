package ai.flashinfer.generated;

/** Generated from air_top_p.cuh:66 (function). */
public final class ceilDiv implements ai.flashinfer.NativeMappable {
    private final long address;
    public ceilDiv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** air_top_p.cuh:66 */
    public static native void air_top_p_ceilDiv();
    /** air_top_p.cuh:74 */
    public static native void air_top_p_ceilDiv_2();
    /** trtllm/common/cudaUtils.h:162 */
    public static native void trtllm_common_cudaUtils_ceilDiv();
    /** trtllm/common/cudaUtils.h:169 */
    public static native void trtllm_common_cudaUtils_ceilDiv_2();
}
