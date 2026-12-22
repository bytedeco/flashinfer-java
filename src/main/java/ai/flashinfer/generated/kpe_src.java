package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:370 (function). */
public final class kpe_src implements ai.flashinfer.NativeMappable {
    private final long address;
    public kpe_src(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:370 */
    public static native void attention_mla_kpe_src();
}
