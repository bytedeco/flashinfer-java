package ai.flashinfer.generated;

/** Generated from cake_blackwell_softmax.cuh:35 (function). */
public final class kernel_flashinfer_blackwell_softmax_followup_rowwise implements ai.flashinfer.NativeMappable {
    private final long address;
    public kernel_flashinfer_blackwell_softmax_followup_rowwise(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cake_blackwell_softmax.cuh:35 */
    public static native void cake_blackwell_softmax_kernel_flashinfer_blackwell_softmax_followup_rowwise();
}
