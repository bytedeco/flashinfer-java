package ai.flashinfer.generated;

/** Generated from page.cuh:488 (function). */
public final class AppendPagedKVCache implements ai.flashinfer.NativeMappable {
    private final long address;
    public AppendPagedKVCache(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** page.cuh:488 */
    public static native void page_AppendPagedKVCache();
}
