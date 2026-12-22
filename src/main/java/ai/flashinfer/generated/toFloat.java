package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:148 (function). */
public final class toFloat implements ai.flashinfer.NativeMappable {
    private final long address;
    public toFloat(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:148 */
    public static native void comm_trtllm_mnnvl_allreduce_toFloat();
    /** mamba/conversion.cuh:10 */
    public static native void mamba_conversion_toFloat();
    /** mamba/conversion.cuh:12 */
    public static native void mamba_conversion_toFloat_2();
    /** mamba/conversion.cuh:16 */
    public static native void mamba_conversion_toFloat_3();
    /** mamba/conversion.cuh:21 */
    public static native void mamba_conversion_toFloat_4();
    /** mamba/conversion.cuh:22 */
    public static native void mamba_conversion_toFloat_5();
    /** mamba/conversion.cuh:27 */
    public static native void mamba_conversion_toFloat_6();
}
