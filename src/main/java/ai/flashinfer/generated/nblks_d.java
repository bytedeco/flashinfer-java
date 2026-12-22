package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:319 (function). */
public final class nblks_d implements ai.flashinfer.NativeMappable {
    private final long address;
    public nblks_d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:319 */
    public static native void attention_batch_pod_nblks_d();
    /** attention/pod.cuh:398 */
    public static native void attention_pod_nblks_d();
}
