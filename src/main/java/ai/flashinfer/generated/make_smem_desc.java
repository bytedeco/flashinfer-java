package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:241 (function). */
public final class make_smem_desc implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_smem_desc(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:241 */
    public static native void attention_hopper_make_smem_desc();
}
