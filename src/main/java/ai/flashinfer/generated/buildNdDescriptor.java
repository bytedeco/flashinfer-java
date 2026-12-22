package ai.flashinfer.generated;

/** Generated from mamba/create_tensor_map.cuh:14 (function). */
public final class buildNdDescriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public buildNdDescriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/create_tensor_map.cuh:14 */
    public static native void mamba_create_tensor_map_buildNdDescriptor();
}
