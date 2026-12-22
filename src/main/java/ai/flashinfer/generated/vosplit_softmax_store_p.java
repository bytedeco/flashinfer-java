package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2589 (function). */
public final class vosplit_softmax_store_p implements ai.flashinfer.NativeMappable {
    private final long address;
    public vosplit_softmax_store_p(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2589 */
    public static native void attention_prefill_vosplit_softmax_store_p();
    /** attention/prefill.cuh:3344 */
    public static native void attention_prefill_vosplit_softmax_store_p_2();
    /** attention/prefill.cuh:3881 */
    public static native void attention_prefill_vosplit_softmax_store_p_3();
}
