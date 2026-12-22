package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:701 (function). */
public final class BatchQKApplyRotaryPosIdsHeadParallelismKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIdsHeadParallelismKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:701 */
    public static native void pos_enc_BatchQKApplyRotaryPosIdsHeadParallelismKernel();
}
