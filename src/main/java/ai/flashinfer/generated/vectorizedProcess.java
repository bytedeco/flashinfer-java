package ai.flashinfer.generated;

/** Generated from air_top_p.cuh:214 (function). */
public final class vectorizedProcess implements ai.flashinfer.NativeMappable {
    private final long address;
    public vectorizedProcess(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** air_top_p.cuh:214 */
    public static native void air_top_p_vectorizedProcess();
}
