package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:416 (function). */
public final class BatchQKApplyRotaryPosIdsCosSinCacheKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIdsCosSinCacheKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:416 */
    public static native void pos_enc_BatchQKApplyRotaryPosIdsCosSinCacheKernel();
}
