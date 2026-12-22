package ai.flashinfer.generated;

/** Generated from page.cuh:418 (function). */
public final class AppendPagedKVCacheKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public AppendPagedKVCacheKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** page.cuh:418 */
    public static native void page_AppendPagedKVCacheKernel();
}
