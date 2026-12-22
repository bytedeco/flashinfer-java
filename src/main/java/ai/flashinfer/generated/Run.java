package ai.flashinfer.generated;

/** Generated from attention/persistent.cuh:182 (function). */
public final class Run implements ai.flashinfer.NativeMappable {
    private final long address;
    public Run(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/persistent.cuh:182 */
    public static native void attention_persistent_Run();
    /** attention/persistent.cuh:548 */
    public static native void attention_persistent_Run_2();
}
