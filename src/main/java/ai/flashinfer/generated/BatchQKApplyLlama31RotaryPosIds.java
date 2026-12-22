package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:2046 (function). */
public final class BatchQKApplyLlama31RotaryPosIds implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyLlama31RotaryPosIds(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:2046 */
    public static native void pos_enc_BatchQKApplyLlama31RotaryPosIds();
}
