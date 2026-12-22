package ai.flashinfer.generated;

/** Generated from megamoe/batch_invariant_topk_reduce.cuh:29 (function). */
public final class BatchInvariantReduce implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchInvariantReduce(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** megamoe/batch_invariant_topk_reduce.cuh:29 */
    public static native void megamoe_batch_invariant_topk_reduce_BatchInvariantReduce();
}
