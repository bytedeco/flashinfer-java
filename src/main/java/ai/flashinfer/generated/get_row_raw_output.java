package ai.flashinfer.generated;

/** Generated from topk.cuh:1032 (function). */
public final class get_row_raw_output implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_row_raw_output(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** topk.cuh:1032 */
    public static native void topk_get_row_raw_output();
    /** topk.cuh:1064 */
    public static native void topk_get_row_raw_output_2();
}
