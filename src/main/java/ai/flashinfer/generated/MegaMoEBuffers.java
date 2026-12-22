package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:343 (class). */
public final class MegaMoEBuffers implements ai.flashinfer.NativeMappable {
    private final long address;
    public MegaMoEBuffers(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/layout.cuh. */
    public native long workspace();
    /** megamoe/layout.cuh:348 */
    public static native void megamoe_layout_MegaMoEBuffers();
}
