package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:1880 (function). */
public final class BatchQKApplyRotary implements ai.flashinfer.NativeMappable {
    private final long address;
    public BatchQKApplyRotary(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:1880 */
    public static native void pos_enc_BatchQKApplyRotary();
}
