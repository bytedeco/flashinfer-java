package ai.flashinfer.generated;

/** Generated from norm.cuh:913 (function). */
public final class compute_layernorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_layernorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:913 */
    public static native void norm_compute_layernorm();
}
