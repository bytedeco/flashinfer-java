package ai.flashinfer.generated;

/** Generated from mamba/conversion.cuh:64 (function). */
public final class fromFloat2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fromFloat2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/conversion.cuh:64 */
    public static native void mamba_conversion_fromFloat2();
}
