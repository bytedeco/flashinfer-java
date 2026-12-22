package ai.flashinfer.generated;

/** Generated from comm/mixed_comm_decl.cuh:299 (class). */
public final class MixedCommArgs implements ai.flashinfer.NativeMappable {
    private final long address;
    public MixedCommArgs(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long coef_tp();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long num_elems_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long max_num_elems();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long grid_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long block_size_x();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long block_size_y();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long vm_buffer_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long vm_buffer_size_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long ns_data_size_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long ns_signal_size_all();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long elems_per_blk();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long local_tp_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long local_dp_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_tp_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_dp_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_tp_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_dp_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long local_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long inter_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long world_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long world_size();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long tp_rank();
    /** Mapped field from comm/mixed_comm_decl.cuh. */
    public native long tp_size();
}
