package ai.flashinfer.generated;

/** Generated from attention/batch_pod.cuh:202 (function). */
public final class group_size_fastdiv implements ai.flashinfer.NativeMappable {
    private final long address;
    public group_size_fastdiv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/batch_pod.cuh:202 */
    public static native void attention_batch_pod_group_size_fastdiv();
    /** attention/pod.cuh:205 */
    public static native void attention_pod_group_size_fastdiv();
}
