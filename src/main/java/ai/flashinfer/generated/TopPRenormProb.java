package ai.flashinfer.generated;

/** Generated from sampling.cuh:2297 (function). */
public final class TopPRenormProb implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopPRenormProb(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** sampling.cuh:2297 */
    public static native void sampling_TopPRenormProb();
}
