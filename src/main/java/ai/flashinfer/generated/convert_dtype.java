package ai.flashinfer.generated;

/** Generated from comm/mixed_comm.cuh:98 (function). */
public final class convert_dtype implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_dtype(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/mixed_comm.cuh:98 */
    public static native void comm_mixed_comm_convert_dtype();
}
