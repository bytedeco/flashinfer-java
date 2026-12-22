package ai.flashinfer.generated;

/** Generated from norm/fused_dit_layernorm.cuh:319 (function). */
public final class post_process implements ai.flashinfer.NativeMappable {
    private final long address;
    public post_process(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm/fused_dit_layernorm.cuh:319 */
    public static native void norm_fused_dit_layernorm_post_process();
    /** norm/fused_dit_layernorm.cuh:412 */
    public static native void norm_fused_dit_layernorm_post_process_2();
}
