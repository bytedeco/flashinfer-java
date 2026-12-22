package ai.flashinfer.generated;

/** Generated from attention/hopper/quantization/epilogue.cuh:200 (function). */
public final class elem_less implements ai.flashinfer.NativeMappable {
    private final long address;
    public elem_less(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/quantization/epilogue.cuh:200 */
    public static native void attention_hopper_quantization_epilogue_elem_less();
    /** attention/hopper/epilogue.cuh:49 */
    public static native void attention_hopper_epilogue_elem_less();
    /** attention/hopper/epilogue.cuh:241 */
    public static native void attention_hopper_epilogue_elem_less_2();
}
