package ai.flashinfer.generated;

import org.bytedeco.pytorch.Tensor;

/** Machine-generated Java mirror of Python class flashinfer.NVFP44Over6ErrMode. */
public final class PyNVFP44Over6ErrMode implements ai.flashinfer.NativeMappable {
    private final long handle;
    public PyNVFP44Over6ErrMode(long handle) { this.handle = handle; }
    @Override public long address() { return handle; }
    public native Tensor forward(Tensor q, Tensor k, Tensor v, Tensor output);
    public native void plan(Tensor indptr, Tensor indices, Tensor lastPageLen);
}
