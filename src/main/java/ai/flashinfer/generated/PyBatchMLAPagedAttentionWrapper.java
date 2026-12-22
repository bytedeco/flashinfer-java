package ai.flashinfer.generated;

import org.bytedeco.pytorch.Tensor;

/** Machine-generated Java mirror of Python class flashinfer.BatchMLAPagedAttentionWrapper. */
public final class PyBatchMLAPagedAttentionWrapper implements ai.flashinfer.NativeMappable {
    private final long handle;
    public PyBatchMLAPagedAttentionWrapper(long handle) { this.handle = handle; }
    @Override public long address() { return handle; }
    public native Tensor forward(Tensor q, Tensor k, Tensor v, Tensor output);
    public native void plan(Tensor indptr, Tensor indices, Tensor lastPageLen);
}
