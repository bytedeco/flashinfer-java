package ai.flashinfer.generated;

/** Generated from attention/blackwell/common/pow_2.hpp:40 (class). */
public final class Pow2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public Pow2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/blackwell/common/pow_2.hpp. */
    public native long n();
    /** Mapped field from attention/blackwell/common/pow_2.hpp. */
    public native long log2_n();
    /** attention/blackwell/common/pow_2.hpp:44 */
    public static native void attention_blackwell_common_pow_2_Pow2();
}
