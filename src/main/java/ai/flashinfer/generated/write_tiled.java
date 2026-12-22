package ai.flashinfer.generated;

/** Generated from attention/hopper/epilogue.cuh:21 (function). */
public final class write_tiled implements ai.flashinfer.NativeMappable {
    private final long address;
    public write_tiled(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/epilogue.cuh:21 */
    public static native void attention_hopper_epilogue_write_tiled();
}
