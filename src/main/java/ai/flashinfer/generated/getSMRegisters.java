package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:585 (function). */
public final class getSMRegisters implements ai.flashinfer.NativeMappable {
    private final long address;
    public getSMRegisters(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:585 */
    public static native void comm_trtllm_allreduce_fusion_getSMRegisters();
}
