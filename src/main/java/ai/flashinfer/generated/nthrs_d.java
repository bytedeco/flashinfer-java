package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:321 (function). */
public final class nthrs_d implements ai.flashinfer.NativeMappable {
    private final long address;
    public nthrs_d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:321 */
    public static native void attention_batch_pod_nthrs_d();
    /** attention/pod.cuh:400 */
    public static native void attention_pod_nthrs_d();
}
