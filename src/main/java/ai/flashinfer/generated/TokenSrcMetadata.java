package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:84 (class). */
public final class TokenSrcMetadata implements ai.flashinfer.NativeMappable {
    private final long address;
    public TokenSrcMetadata(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/layout.cuh. */
    public native long rank_idx();
    /** Mapped field from megamoe/layout.cuh. */
    public native long token_idx();
    /** Mapped field from megamoe/layout.cuh. */
    public native long topk_idx();
}
