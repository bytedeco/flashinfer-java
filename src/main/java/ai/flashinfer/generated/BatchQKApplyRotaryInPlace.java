package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1950 (function). */
public final class BatchQKApplyRotaryInPlace implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotaryInPlace(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1950 */
    public static native void pos_enc_BatchQKApplyRotaryInPlace();
}
