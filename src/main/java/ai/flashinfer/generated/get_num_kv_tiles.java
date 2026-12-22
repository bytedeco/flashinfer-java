package ai.flashinfer.generated;

/** Generated from attention/hopper/sparse_mainloop.cuh:157 (function). */
public final class get_num_kv_tiles implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_kv_tiles(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/sparse_mainloop.cuh:157 */
    public static native void attention_hopper_sparse_mainloop_get_num_kv_tiles();
    /** attention/hopper/quantization/mainloop_sparse_load.cuh:157 */
    public static native void attention_hopper_quantization_mainloop_sparse_load_get_num_kv_tiles();
    /** attention/hopper/quantization/mainloop_load.cuh:138 */
    public static native void attention_hopper_quantization_mainloop_load_get_num_kv_tiles();
    /** attention/hopper/mainloop.cuh:139 */
    public static native void attention_hopper_mainloop_get_num_kv_tiles();
}
