package ai.flashinfer.generated;

/** Generated from attention/hopper/mainloop.cuh:26 (class). */
public final class CollectiveMainloop implements ai.flashinfer.NativeMappable {
    private final long address;
    public CollectiveMainloop(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/hopper/mainloop.cuh. */
    public native long layout_Q();
    /** Mapped field from attention/hopper/mainloop.cuh. */
    public native long layout_K();
    /** Mapped field from attention/hopper/mainloop.cuh. */
    public native long layout_V();
    /** Mapped field from attention/hopper/mainloop.cuh. */
    public native long window_left();
    /** Mapped field from attention/hopper/mainloop.cuh. */
    public native long additional_params();
}
