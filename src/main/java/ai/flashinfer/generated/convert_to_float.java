package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:131 (function). */
public final class convert_to_float implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_to_float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:131 */
    public static native void comm_ulysses_lowp_convert_to_float();
}
