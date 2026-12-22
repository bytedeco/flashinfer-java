package ai.flashinfer.generated;

/** Generated from cutlass_utils.cuh:93 (function). */
public final class compileTimeDebug implements ai.flashinfer.NativeMappable {
    private final long address;
    public compileTimeDebug(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cutlass_utils.cuh:93 */
    public static native void cutlass_utils_compileTimeDebug();
}
