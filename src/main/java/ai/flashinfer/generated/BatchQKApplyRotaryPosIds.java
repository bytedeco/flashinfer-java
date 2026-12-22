package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1795 (function). */
public final class BatchQKApplyRotaryPosIds implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIds(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1795 */
    public static native void pos_enc_BatchQKApplyRotaryPosIds();
}
