package ai.flashinfer.generated;

/** Generated from pos_enc.cuh:301 (function). */
public final class RopeVectorsAligned implements ai.flashinfer.NativeMappable {
    private final long address;
    public RopeVectorsAligned(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** pos_enc.cuh:301 */
    public static native void pos_enc_RopeVectorsAligned();
    /** pos_enc.cuh:1453 */
    public static native void pos_enc_RopeVectorsAligned_2();
    /** pos_enc.cuh:1456 */
    public static native void pos_enc_RopeVectorsAligned_3();
}
