package ai.flashinfer.generated;

import org.bytedeco.pytorch.Tensor;

/** Machine-generated Java mirror of Python class flashinfer.CUDAGraphBatchDecodeWithPagedKVCacheWrapper. */
public final class PyCUDAGraphBatchDecodeWithPagedKVCacheWrapper implements ai.flashinfer.NativeMappable {
    private final long handle;
    public PyCUDAGraphBatchDecodeWithPagedKVCacheWrapper(long handle) { this.handle = handle; }
    @Override public long address() { return handle; }
    public native Tensor forward(Tensor q, Tensor k, Tensor v, Tensor output);
    public native void plan(Tensor indptr, Tensor indices, Tensor lastPageLen);
}
