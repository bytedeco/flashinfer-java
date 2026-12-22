package ai.flashinfer.generated;

/** Generated from logging.h:32 (function). */
public final class set_log_level implements ai.flashinfer.NativeMappable {
    private final long address;
    public set_log_level(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** logging.h:32 */
    public static native void logging_set_log_level();
}
