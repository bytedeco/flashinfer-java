package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:470 (function). */
public final class canUseTmaKvReshape implements ai.flashinfer.NativeMappable {
    private final long address;
    public canUseTmaKvReshape(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:470 */
    public static native void trtllm_fmha_kernelParams_canUseTmaKvReshape();
}
