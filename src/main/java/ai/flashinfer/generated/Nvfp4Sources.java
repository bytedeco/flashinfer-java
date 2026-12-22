package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:222 (class). */
public final class Nvfp4Sources implements ai.flashinfer.NativeMappable {
    private final long address;
    public Nvfp4Sources(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/qsa_sparse_paged.cuh. */
    public native long sf();
    /** Mapped field from attention/qsa_sparse_paged.cuh. */
    public native long valid();
}
