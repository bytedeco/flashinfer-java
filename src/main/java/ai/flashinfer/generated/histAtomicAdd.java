package ai.flashinfer.generated;

/** Generated from air_top_p.cuh:193 (function). */
public final class histAtomicAdd implements ai.flashinfer.NativeMappable {
    private final long address;
    public histAtomicAdd(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** air_top_p.cuh:193 */
    public static native void air_top_p_histAtomicAdd();
}
