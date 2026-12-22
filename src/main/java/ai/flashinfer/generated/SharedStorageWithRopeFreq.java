package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:330 (class). */
public final class SharedStorageWithRopeFreq implements ai.flashinfer.NativeMappable {
    private final long address;
    public SharedStorageWithRopeFreq(long address) { this.address = address; }
    @Override public long address() { return address; }
}
