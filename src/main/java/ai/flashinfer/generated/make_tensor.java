package ai.flashinfer.generated;

/** Generated from attention/hopper/utils.cuh:153 (function). */
public final class make_tensor implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_tensor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/utils.cuh:153 */
    public static native void attention_hopper_utils_make_tensor();
    /** attention/blackwell/kernel/gather_tensor.hpp:140 */
    public static native void attention_blackwell_kernel_gather_tensor_make_tensor();
    /** attention/blackwell/kernel/gather_tensor.hpp:142 */
    public static native void attention_blackwell_kernel_gather_tensor_make_tensor_2();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1470 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_make_tensor();
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1479 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm120_make_tensor_2();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:879 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_make_tensor();
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:888 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_make_tensor_2();
    /** gemm/tgv_gemm.cuh:193 */
    public static native void gemm_tgv_gemm_make_tensor();
    /** gemm/tgv_gemm.cuh:196 */
    public static native void gemm_tgv_gemm_make_tensor_2();
}
