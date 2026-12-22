package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:269 (class). */
public final class Data implements ai.flashinfer.NativeMappable {
    private final long address;
    public Data(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_bytes();
    /** Mapped field from megamoe/layout.cuh. */
    public native long require_tma_alignment();
    /** megamoe/layout.cuh:274 */
    public static native void megamoe_layout_Data();
    /** megamoe/layout.cuh:335 */
    public static native void megamoe_layout_Data_2();
}
