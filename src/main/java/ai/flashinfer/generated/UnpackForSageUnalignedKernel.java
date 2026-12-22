package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:652 (function). */
public final class UnpackForSageUnalignedKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public UnpackForSageUnalignedKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:652 */
    public static native void comm_ulysses_lowp_UnpackForSageUnalignedKernel();
}
