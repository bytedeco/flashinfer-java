package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:73 (function). */
public final class pdl_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public pdl_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:73 */
    public static native void comm_ulysses_lowp_pdl_wait();
}
