package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:101 (function). */
public final class float_to_int8_rn implements ai.flashinfer.NativeMappable {
    private final long address;
    public float_to_int8_rn(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:101 */
    public static native void comm_ulysses_lowp_float_to_int8_rn();
}
