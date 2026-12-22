package ai.flashinfer.generated;

/** Generated from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:59 (class). */
public final class QTokenKvBlockSparseTouchedMetadataParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public QTokenKvBlockSparseTouchedMetadataParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_indices_row_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_indices_column_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_indices_head_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_table_request_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_table_page_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long rows();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long groups();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long num_requests();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long page_table_width();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long block_topk();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long page_capacity();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long membership_words();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long max_seq_len_kv();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long model_block_bound();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long entry_map_blocks();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long model_radix_end_bit();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long sparse_block_size();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long sparse_block_shift();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long fragment_size();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long fragments_per_block();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long candidates_per_query();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long subpages_per_storage_page();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long pattern_heads();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long locator_page_stride();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long enable_pdl();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long count_current_block_in_topk();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long fixed_query_len();
    /** Mapped field from attention/prims_ts/q_token_kv_block_sparse_metadata.cuh. */
    public native long route_order_tail();
}
