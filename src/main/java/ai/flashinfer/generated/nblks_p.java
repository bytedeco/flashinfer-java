package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:317 (function). */
public final class nblks_p implements ai.flashinfer.NativeMappable {
    private final long address;
    public nblks_p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:317 */
    public static native void attention_batch_pod_nblks_p();
    /** attention/pod.cuh:395 */
    public static native void attention_pod_nblks_p();
}
