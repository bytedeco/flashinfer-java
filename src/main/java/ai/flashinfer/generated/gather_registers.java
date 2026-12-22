package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:58 (function). */
public final class gather_registers implements ai.flashinfer.NativeMappable {
    private final long address;
    public gather_registers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:58 */
    public static native void attention_sparse_mla_sm120_kernels_dsv41_fp8_resources_gather_registers();
}
