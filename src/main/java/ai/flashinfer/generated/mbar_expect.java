package ai.flashinfer.generated;

/** Generated from attention/mla_ragged_prefill_dsr1_sm103/device.cuh:231 (function). */
public final class mbar_expect implements ai.flashinfer.NativeMappable {
    private final long address;
    public mbar_expect(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:231 */
    public static native void attention_mla_ragged_prefill_dsr1_sm103_device_mbar_expect();
    /** gemm/mm_mxfp8_smallm_sm107.cuh:125 */
    public static native void gemm_mm_mxfp8_smallm_sm107_mbar_expect();
}
