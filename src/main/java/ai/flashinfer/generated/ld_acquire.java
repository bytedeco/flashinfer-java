package ai.flashinfer.generated;

/** Generated from topk.cuh:82 (function). */
public final class ld_acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:82 */
    public static native void topk_ld_acquire();
}
