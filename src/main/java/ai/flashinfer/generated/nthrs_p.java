package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:318 (function). */
public final class nthrs_p implements ai.flashinfer.NativeMappable {
    private final long address;
    public nthrs_p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:318 */
    public static native void attention_batch_pod_nthrs_p();
    /** attention/pod.cuh:397 */
    public static native void attention_pod_nthrs_p();
}
