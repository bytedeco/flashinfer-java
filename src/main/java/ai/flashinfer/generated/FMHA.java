package ai.flashinfer.generated;

/** Generated from attention/blackwell/device/fmha.hpp:54 (class). */
public final class FMHA implements ai.flashinfer.NativeMappable {
    private final long address;
    public FMHA(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long params_();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long initialized();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long workspace_bytes();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long result();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long max_active_blocks();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long status();
    /** Mapped field from attention/blackwell/device/fmha.hpp. */
    public native long launch_result();
}
