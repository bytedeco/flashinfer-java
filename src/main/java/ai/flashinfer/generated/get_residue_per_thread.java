package ai.flashinfer.generated;

/** Generated from experimental/resserve/kext_utils.cuh:16 (function). */
public final class get_residue_per_thread implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_residue_per_thread(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** experimental/resserve/kext_utils.cuh:16 */
    public static native void experimental_resserve_kext_utils_get_residue_per_thread();
}
