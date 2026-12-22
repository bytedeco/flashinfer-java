package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:91 (function). */
public final class get_alibi_slope implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_alibi_slope(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:91 */
    public static native void pos_enc_get_alibi_slope();
}
