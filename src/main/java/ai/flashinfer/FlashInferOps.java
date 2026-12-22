package ai.flashinfer;

import org.bytedeco.pytorch.Tensor;

/**
 * Machine-generated Java mirror of FlashInfer Python top-level functional API.
 * Every method is a real Java method backed by its own JNI symbol; no Python runtime,
 * no string dispatch, no interpreter.
 */
public final class FlashInferOps implements AutoCloseable {
    static { NativeLibrary.load(); }
    private final long handle;
    public FlashInferOps() { this.handle = nativeCreate(); }
    public static String version() { return nativeVersion(); }
    public static boolean cudaAvailable() { return nativeCudaAvailable(); }
    @Override public void close() { if (handle != 0L) { nativeDestroy(handle); } }

    public native Tensor addRmsnormFp4quant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor appendPagedKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor appendPagedMlaKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyLlama31Rope(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyLlama31RopeInplace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyLlama31RopePosIds(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyLlama31RopePosIdsInplace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRope(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRopeInplace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRopePosIds(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRopePosIdsInplace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRopeWithCosSinCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor applyRopeWithCosSinCacheInplace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor autotune(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor autotuneV2(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor autotuneV2Reload(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor b12xFusedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor blockScaleInterleave(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    /** Swizzles a 2D/3D block-scale tensor into the FP4 128x4 layout. */
    public Tensor blockScaleInterleave(Tensor unswizzledSf) {
        return blockScaleInterleave(unswizzledSf, null, null, null, null, null);
    }
    public native Tensor bmmBf16(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor bmmFp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor bmmMxfp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cakeBatchContextWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cakeBatchDecodeWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cakeFmhaManifest(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cakeGatedDeltaProductMtp(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cakeTopKTopPSamplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor chainSpeculativeSampling(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor chunkGatedDeltaProduct(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor chunkGatedDeltaRule(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor chunkGatedDeltaRule2(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor chunkGatedDeltaRulePaged(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor computePagedMqaLogitsSchedule(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor concatMlaKvQuantFp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cudnnBatchDecodeWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cudnnFrostGroupedGemm1Swiglu(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cudnnFrostGroupedGemm1SwigluWorkspaceSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cuteDslFusedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cuteDslFusedMoeBf16(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cuteDslFusedMoeMxfp8Mxfp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cuteDslFusedMoeNvfp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor cutlassFusedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoAttention(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoAttentionPrepare(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoAttentionRun(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoAttentionWorkspaceSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoFp8Attention(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor decoFp8AttentionWorkspaceBytes(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor deinterleaveGatedRows(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor e2m1AndUfp8sfScaleToFloat(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fastDecodePlan(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fiTrace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fp4PagedMqaLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fp4Quantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fp8PagedMqaLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fp8TokenHeadQuantizeAppendPagedKvCacheWithSlotMapping(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedAddRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedAddRmsnormFp8BlockQuant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedAddRmsnormQuant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedDitGateResidualLayernormGammaBeta(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedDitGateResidualLayernormGammaBeta(Tensor[] tensors, long[] ints, double[] doubles);
    public native Tensor fusedDitGateResidualLayernormScaleShift(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedDitGateResidualLayernormScaleShift(Tensor[] tensors, long[] ints, double[] doubles);
    public native Tensor fusedDitResidualLayernormScaleShift(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedDitResidualLayernormScaleShift(Tensor[] tensors, long[] ints, double[] doubles);
    public native Tensor fusedKdaDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedQkNormRope(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedQkRmsnormRope(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor fusedRmsnormSilu(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gatedDeltaRuleDecodePaged(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gatedResidualNextRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gatedResidualRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdnFusedDecodeStep(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdnFusedDecodeStepSupported(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdnPagedDecodeSlots(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdnPagedPrefillSlots(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdpConvReplay(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdpConvReplayMaterialize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gdpGatedRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor geluAndMul(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor geluTanhAndMul(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gemmaFusedAddRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gemmaRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor gemvBf16Fp4Gather(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getBatchIndicesPositions(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getDcpSpecCounterBytes(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getDcpSpecWorkspaceSizeBytes(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getQTokenKvBlockSparseMaxWorkspaceSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getQTokenKvBlockSparseWorkspaceSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor getSeqLens(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor groupedMmBf16(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor groupedMmFp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor groupedMmFp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor groupedMmMxfp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor isGatedActivation(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor kdaPrefillSupportsFp32Checkpoints(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor launchSm110GqaDecodePrepared(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor layernorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor layernormQuant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor logProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor logSoftmax(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor makeNvfp4GlobalScale(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor makeQTokenKvBlockSparseQoIndptr(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mergeState(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mergeStateInPlace(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mergeStates(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor minBlockTableWidth(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor minPSamplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmBf16(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmBf16Fp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmBf16Fp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmBf16Fp8WorkspaceBytes(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp16Fp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp16Fp8WorkspaceBytes(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp4GeluQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmFp8Lora(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmMxfp8(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmMxfp8Mxfp4(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmNvfp4Lora(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmNvfp4Svdquant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mmTf32(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);

    /**
     * MoE LoRA "shrink" step.
     * <p>
     * a=y [num_slices, num_pairs, feat_out], b=x [num_tokens, feat_in],
     * c=w_ptr [num_slices, num_experts] int64 (expert weight pointers),
     * d=sorted_token_ids, e=expert_ids, f=lora_indices.
     * {@code loraStride} and {@code perPairInput} are passed through the
     * {@link #bgmvMoeShrink(Tensor, Tensor, Tensor, Tensor, Tensor, Tensor, int, boolean)}
     * overload. Returns {@code y}.
     */
    public Tensor bgmvMoeShrink(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f) {
        return bgmvMoeShrinkNative(a, b, c, d, e, f, 0, false);
    }

    /**
     * MoE LoRA "shrink" step, native entry point.
     * <p>
     * a=y [num_slices, num_pairs, feat_out], b=x [num_tokens, feat_in],
     * c=w_ptr [num_slices, num_experts] int64 holding expert weight pointers,
     * d=sorted_token_ids, e=expert_ids, f=lora_indices.
     */
    public native Tensor bgmvMoeShrinkNative(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e,
                                             Tensor f, int loraStride, boolean perPairInput);

    /**
     * MoE LoRA "expand" step.
     * <p>
     * a=y [num_tokens, total_feat_out] float32 accumulation buffer,
     * b=x [num_slices, num_pairs, feat_in], c=w_ptr [num_slices, num_experts],
     * d=sorted_token_ids, e=expert_ids, f=topk_weights, g=lora_indices,
     * h=slice_start_loc.
     */
    public native Tensor bgmvMoeExpandNative(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e,
                                             Tensor f, Tensor g, Tensor h, int firstFeatOut,
                                             int loraStride, boolean finalize);

    /**
     * MoE LoRA "expand" step.
     * <p>
     * a=y [num_tokens, total_feat_out] float32 accumulation buffer,
     * b=x [num_slices, num_pairs, feat_in], c=w_ptr [num_slices, num_experts],
     * d=sorted_token_ids, e=expert_ids, f=topk_weights; {@code loraIndices} and
     * {@code sliceStartLoc} plus the scalar flags go through the long overload.
     */
    public Tensor bgmvMoeExpand(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f,
                                Tensor g, Tensor h, int firstFeatOut, int loraStride,
                                boolean finalize) {
        return bgmvMoeExpandNative(a, b, c, d, e, f, g, h, firstFeatOut, loraStride, finalize);
    }

    public native Tensor mxfp4Dequantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mxfp4DequantizeHost(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mxfp4Quantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mxfp8DequantizeHost(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mxfp8GroupedQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor mxfp8Quantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nextPositivePowerOf2(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4AttentionSm120Fwd(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4AttentionSm120QuantizeQkv(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4BatchedQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4BlockScaleInterleave(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4KvDequantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4KvDequantize(Tensor[] tensors, long[] ints, double[] doubles);
    public native Tensor nvfp4KvDequantizePaged(Tensor[] tensors, long[] ints, double[] doubles);
    public native Tensor nvfp4KvDequantizePaged(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4KvQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4Quantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4QuantizeAppendPagedKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4QuantizeAppendPagedKvCacheWithSlotMapping(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4QuantizeAppendPagedMlaKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4QuantizePagedKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor nvfp4QuantizeSmooth(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor packbits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor packedFusedKdaDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor packedKdaDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor paddedSeqLen(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor planCakeFmhaRequestOrderedPagedDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor precompilePagedMqaLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareBalancedBatchDecodeWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareBf16Fp4Weights(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareBf16KdaPrefill(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareLowLatencyGemmWeights(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareNvfp4LoraAdapter(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareSm110GqaDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor prepareTf32KdaPrefill(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsBf16Moe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsBf16MoePartitioned(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsBf16RoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp4BlockScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp4BlockScaleMoePartitioned(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp4BlockScaleRoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp8BlockScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp8BlockScaleMoePartitioned(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp8BlockScaleRoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp8PerTensorScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor primsTsFp8PerTensorScaleMoePartitioned(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qTokenKvBlockSparseAttentionWithPagedKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qsaForward(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qsaIndexedForward(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qsaPrefillTopkIndexer(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qsaSparsePagedAttention(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor qsaTopkIndexer(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor recurrentKda(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor reorderRowsForGatedActGemm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor resolveNvfp44over6(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor rmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor rmsnormFp4quant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor rmsnormQuant(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor rmsnormSigmoidGate(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor samplingFromLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor samplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor scaledFp4GroupedQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor segmentPackbits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor setSmBudget(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor shuffleMatrixA(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor shuffleMatrixSfA(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor siluAndMul(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor siluAndMulMxfp8ExpertsQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor siluAndMulNvfp4Quantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor siluAndMulScaledNvfp4ExpertsQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor singleDecodeWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public Tensor singleDecodeWithKvCache(Tensor q, Tensor k, Tensor v) {
        return singleDecodeWithKvCache(q, k, v, null, null, null);
    }
    /** Returns a raw pointer to the result tensor; intended for native-only smoke tests. */
    public native long singleDecodeWithKvCacheTensor(long q, long k, long v,
            int kvLen, int qoHeads, int kvHeads, int headDim, int scalarType, int iterations);
    public Tensor singlePrefillWithKvCache(Tensor q, Tensor k, Tensor v) {
        return singlePrefillWithKvCache(q, k, v, null, null, null);
    }
    public Tensor rmsnorm(Tensor input, Tensor weight) {
        return rmsnorm(input, weight, null, null, null, null);
    }
    public Tensor layernorm(Tensor input, Tensor gemma, Tensor beta) {
        return layernorm(input, gemma, beta, null, null, null);
    }
    public Tensor siluAndMul(Tensor input) { return siluAndMul(input, null, null, null, null, null); }
    public Tensor geluAndMul(Tensor input) { return geluAndMul(input, null, null, null, null, null); }
    public Tensor geluTanhAndMul(Tensor input) { return geluTanhAndMul(input, null, null, null, null, null); }
    public Tensor softmax(Tensor logits) { return softmax(logits, null, null, null, null, null); }
    public Tensor logSoftmax(Tensor logits) { return logSoftmax(logits, null, null, null, null, null); }
    public Tensor mergeState(Tensor vA, Tensor sA, Tensor vB, Tensor sB) {
        return mergeState(vA, sA, vB, sB, null, null);
    }
    public Tensor mergeStates(Tensor v, Tensor s) { return mergeStates(v, s, null, null, null, null); }
    public native Tensor singlePrefillWithKvCache(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor sm110GqaDecode(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor smBudget(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor softcapSamplingFromLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor softmax(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor suggestQTokenKvBlockSparseGroupSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor supportsGatedResidualNextRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor supportsGatedResidualRmsnorm(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor supportsRmsnormSigmoidGate(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor svdquantLinear(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor tgvGemmSm100(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topK(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKMaskLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKPageTableTransform(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKRaggedTransform(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKRenormProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKSamplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKTopPSamplingFromLogits(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKTopPSamplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topKVarlen(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor topPRenormProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    // Strongly typed convenience overloads for the operators whose native JNI bridge
    // has been mapped to genuine upstream FlashInfer C++/CUDA kernels.
    public Tensor applyRope(Tensor q, Tensor k) { return applyRope(q, k, null, null, null, null); }
    public Tensor appendPagedKvCache(Tensor k, Tensor v) { return appendPagedKvCache(k, v, null, null, null, null); }
    public Tensor fusedAddRmsnorm(Tensor input, Tensor residual, Tensor weight) { return fusedAddRmsnorm(input, residual, weight, null, null, null); }
    public Tensor gemmaFusedAddRmsnorm(Tensor input, Tensor residual, Tensor weight) { return gemmaFusedAddRmsnorm(input, residual, weight, null, null, null); }
    public Tensor gemmaRmsnorm(Tensor input, Tensor weight) { return gemmaRmsnorm(input, weight, null, null, null, null); }
    public Tensor mergeStateInPlace(Tensor v, Tensor s, Tensor vOther, Tensor sOther) { return mergeStateInPlace(v, s, vOther, sOther, null, null); }
    public Tensor topPRenormProbs(Tensor probs) { return topPRenormProbs(probs, null, null, null, null, null); }

    public native Tensor topPSamplingFromProbs(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmBf16Moe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmBf16RoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFmhaV2Prefill(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp4BlockScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp4BlockScaleRoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp8BlockScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp8BlockScaleRoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp8PerTensorScaleMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmFp8PerTensorScaleRoutedMoe(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor trtllmSageAttentionQuantize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor validateQTokenKvBlockSparseGroupSize(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor xqa(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);
    public native Tensor xqaMla(Tensor a, Tensor b, Tensor c, Tensor d, Tensor e, Tensor f);

    private static native long nativeCreate();
    private static native void nativeDestroy(long handle);
    private static native String nativeVersion();
    private static native boolean nativeCudaAvailable();
}
