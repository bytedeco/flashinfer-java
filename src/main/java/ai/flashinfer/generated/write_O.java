package ai.flashinfer.generated;

/** Generated from attention/hopper/epilogue.cuh:54 (function). */
public final class write_O implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_O(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/epilogue.cuh:54 */
    public static native void attention_hopper_epilogue_write_O();
}
