package ai.flashinfer.generated;

/** Generated from attention/hopper/variants.cuh:127 (class). */
public final class StandardFP8Attention implements ai.flashinfer.NativeMappable {
    private final long address;
    public StandardFP8Attention(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/variants.cuh:130 */
    public static native void attention_hopper_variants_StandardFP8Attention();
}
