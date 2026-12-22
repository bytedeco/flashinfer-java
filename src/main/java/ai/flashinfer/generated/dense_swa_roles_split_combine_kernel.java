package ai.flashinfer.generated;

/** Generated from attention/mla_swa_sm90/device/combine.cuh:1 (function). */
public final class dense_swa_roles_split_combine_kernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public dense_swa_roles_split_combine_kernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_swa_sm90/device/combine.cuh:1 */
    public static native void attention_mla_swa_sm90_device_combine_dense_swa_roles_split_combine_kernel();
}
