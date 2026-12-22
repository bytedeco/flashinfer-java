package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1622 (class). */
public final class KernelInfo implements ai.flashinfer.NativeMappable {
    private final long address;
    public KernelInfo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/fmhaKernels.cuh. */
    public native long mDeviceFunction();
}
