package ai.flashinfer.generated;

/** Generated from attention/cutlass_mla.cuh:130 (function). */
public final class runMla implements ai.flashinfer.NativeMappable {
    private final long address;
    public runMla(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/cutlass_mla.cuh:130 */
    public static native void attention_cutlass_mla_runMla();
}
