package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:889 (function). */
public final class BatchQKApplyRotaryKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:889 */
    public static native void pos_enc_BatchQKApplyRotaryKernel();
}
