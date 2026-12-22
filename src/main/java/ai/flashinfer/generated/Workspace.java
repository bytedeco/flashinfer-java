package ai.flashinfer.generated;

/** Generated from megamoe/layout.cuh:89 (class). */
public final class Workspace implements ai.flashinfer.NativeMappable {
    private final long address;
    public Workspace(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_experts_per_rank();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_max_tokens_per_rank();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_max_recv_tokens_per_expert();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_max_pool_tokens();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_max_pool_blocks();
    /** Mapped field from megamoe/layout.cuh. */
    public native long num_bytes();
    /** megamoe/layout.cuh:105 */
    public static native void megamoe_layout_Workspace();
}
