package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:772 (function). */
public final class BatchQKApplyRotaryPosIdsKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIdsKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:772 */
    public static native void pos_enc_BatchQKApplyRotaryPosIdsKernel();
}
