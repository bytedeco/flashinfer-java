package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:349 (function). */
public final class BatchQKApplyRotaryPosIdsCosSinCacheHeadParallelismKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIdsCosSinCacheHeadParallelismKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:349 */
    public static native void pos_enc_BatchQKApplyRotaryPosIdsCosSinCacheHeadParallelismKernel();
}
