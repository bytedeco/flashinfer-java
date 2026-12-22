package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:371 (function). */
public final class kpe_dst implements ai.flashinfer.NativeMappable {
    private final long address;
    public kpe_dst(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:371 */
    public static native void attention_mla_kpe_dst();
}
