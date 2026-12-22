package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1676 (function). */
public final class BatchQKApplyRotaryPosIdsCosSinCache implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryPosIdsCosSinCache(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1676 */
    public static native void pos_enc_BatchQKApplyRotaryPosIdsCosSinCache();
}
