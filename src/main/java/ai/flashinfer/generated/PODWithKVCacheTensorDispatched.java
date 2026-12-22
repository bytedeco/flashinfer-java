package ai.flashinfer.generated;

/** Generated from attention/pod.cuh:171 (function). */
public final class PODWithKVCacheTensorDispatched implements ai.flashinfer.NativeMappable {
    private final long address;
    public PODWithKVCacheTensorDispatched(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/pod.cuh:171 */
    public static native void attention_pod_PODWithKVCacheTensorDispatched();
}
