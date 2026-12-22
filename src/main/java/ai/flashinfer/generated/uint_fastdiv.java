package ai.flashinfer.generated;

/** Generated from fastdiv.cuh:26 (class). */
public final class uint_fastdiv implements ai.flashinfer.NativeMappable {
    private final long address;
    public uint_fastdiv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from fastdiv.cuh. */
    public native long d_();
    /** fastdiv.cuh:27 */
    public static native void fastdiv_uint_fastdiv();
    /** fastdiv.cuh:28 */
    public static native void fastdiv_uint_fastdiv_2();
}
