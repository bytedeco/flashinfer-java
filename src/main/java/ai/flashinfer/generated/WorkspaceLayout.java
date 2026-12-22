package ai.flashinfer.generated;

/** Generated from comm/pcie_ipc_all_reduce.cuh:2150 (class). */
public final class WorkspaceLayout implements ai.flashinfer.NativeMappable {
    private final long address;
    public WorkspaceLayout(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long signal_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_payload_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long scratch_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long ce_flag_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long ce_counter_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long ce_scratch_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long total_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long world_size();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long element_size();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_blocks();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_numel();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long pack_stride();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long counter_words();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long flag_base_word();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long call_epoch_word();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long call_blocks_arrived_word();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long copy_engine_counter_base_word();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long copy_engine_flag_base_word();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long signal_bytes_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_payload_bytes_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging_slot_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging0_offset();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging1_offset();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long copy_engine_offset();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long copy_engine_bytes();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long total_bytes_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long world_size_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long element_size_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_blocks_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_output_numel();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long pack_stride_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long counter_words_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long flag_base_word_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long call_epoch_word_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long call_blocks_arrived_word_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long signal_bytes_3();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long max_payload_bytes_3();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging_slot_bytes_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging0_offset_2();
    /** Mapped field from comm/pcie_ipc_all_reduce.cuh. */
    public native long staging1_offset_2();
}
