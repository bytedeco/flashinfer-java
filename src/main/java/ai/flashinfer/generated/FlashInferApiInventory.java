package ai.flashinfer.generated;

/** Machine-generated inventory of FlashInfer's public C++ API. */
public final class FlashInferApiInventory {
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:526 */
    public static final String ACCLAYOUT = "AccLayout";
    /** comm/ulysses_pcie.cuh:42 */
    public static final String ACQUIRESIGNAL = "AcquireSignal";
    /** trtllm/batched_gemm/KernelRunner.h:53 */
    public static final String ACTTYPE = "ActType";
    /** trtllm/fused_moe/runner.h:177 */
    public static final String ACTIVATIONTYPE = "ActivationType";
    /** fused_moe/da_moe.cuh:38 */
    public static final String ACTIVECAPTURECONTEXT = "ActiveCaptureContext";
    /** fused_moe/da_moe.cuh:319 */
    public static final String ADDDASWITCHTOCAPTURE = "AddDASwitchToCapture";
    /** fused_moe/da_moe.cuh:103 */
    public static final String ADDGRAPHNODE = "AddGraphNode";
    /** windows_builtin_compat.h:37 */
    public static final String ADDOVERFLOW = "AddOverflow";
    /** fused_moe/da_moe.cuh:135 */
    public static final String ADDTOGRAPH = "AddToGraph";
    /** attention/hopper/default_params.cuh:37 */
    public static final String ADDITIONALPARAMS = "AdditionalParams";
    /** comm/ulysses_pcie.cuh:55 */
    public static final String ADVANCEEPOCH = "AdvanceEpoch";
    /** topk.cuh:202 */
    public static final String ADVANCERADIXGROUPBARRIER = "AdvanceRadixGroupBarrier";
    /** air_top_p.cuh:456 */
    public static final String AIRTOPPRENORMAPPLYKERNEL = "AirTopPRenormApplyKernel";
    /** air_top_p.cuh:429 */
    public static final String AIRTOPPRENORMINITKERNEL = "AirTopPRenormInitKernel";
    /** air_top_p.cuh:515 */
    public static final String AIRTOPPRENORMPROB = "AirTopPRenormProb";
    /** air_top_p.cuh:306 */
    public static final String AIRTOPPRENORMRADIXKERNEL = "AirTopPRenormRadixKernel";
    /** allocator.h:32 */
    public static final String ALIGNEDALLOCATOR = "AlignedAllocator";
    /** comm/trtllm_allreduce.cuh:1587 */
    public static final String ALLREDUCEDISPATCH = "AllReduceDispatch";
    /** comm/trtllm_allreduce.cuh:1630 */
    public static final String ALLREDUCEDISPATCHMEMCPY = "AllReduceDispatchMemcpy";
    /** comm/trtllm_allreduce.cuh:1645 */
    public static final String ALLREDUCEDISPATCHPUSHMODE = "AllReduceDispatchPushMode";
    /** comm/trtllm_allreduce.cuh:1662 */
    public static final String ALLREDUCEDISPATCHRANKSPERNODE = "AllReduceDispatchRanksPerNode";
    /** comm/trtllm_allreduce.cuh:1676 */
    public static final String ALLREDUCEDISPATCHTYPE = "AllReduceDispatchType";
    /** comm/trtllm_allreduce.cuh:66 */
    public static final String ALLREDUCEFUSIONOP = "AllReduceFusionOp";
    /** comm/trtllm_moe_allreduce_fusion.cuh:658 */
    public static final String ALLREDUCEFUSIONPARAMS = "AllReduceFusionParams";
    /** comm/trtllm_allreduce_fusion.cuh:974 */
    public static final String ALLREDUCEFUSIONPATTERN = "AllReduceFusionPattern";
    /** comm/trtllm_mnnvl_allreduce.cuh:85 */
    public static final String ALLREDUCEKERNELPARAMS = "AllReduceKernelParams";
    /** comm/trtllm_allreduce.cuh:1567 */
    public static final String ALLREDUCENORMDISPATCH = "AllReduceNormDispatch";
    /** comm/trtllm_allreduce.cuh:1520 */
    public static final String ALLREDUCENORMKERNELLAUNCH = "AllReduceNormKernelLaunch";
    /** comm/trtllm_allreduce.cuh:115 */
    public static final String ALLREDUCEPARAMS = "AllReduceParams";
    /** comm/trtllm_allreduce.cuh:59 */
    public static final String ALLREDUCESTRATEGYCONFIG = "AllReduceStrategyConfig";
    /** comm/trtllm_allreduce.cuh:49 */
    public static final String ALLREDUCESTRATEGYTYPE = "AllReduceStrategyType";
    /** attention/hopper/attention_updater.cuh:34 */
    public static final String ALLREDUCE = "Allreduce";
    /** page.cuh:488 */
    public static final String APPENDPAGEDKVCACHE = "AppendPagedKVCache";
    /** page.cuh:456 */
    public static final String APPENDPAGEDKVCACHEDECODE = "AppendPagedKVCacheDecode";
    /** page.cuh:382 */
    public static final String APPENDPAGEDKVCACHEDECODEKERNEL = "AppendPagedKVCacheDecodeKernel";
    /** page.cuh:418 */
    public static final String APPENDPAGEDKVCACHEKERNEL = "AppendPagedKVCacheKernel";
    /** page.cuh:1094 */
    public static final String APPENDPAGEDKVMLACACHE = "AppendPagedKVMlaCache";
    /** page.cuh:1065 */
    public static final String APPENDPAGEDKVMLACACHEKERNEL = "AppendPagedKVMlaCacheKernel";
    /** attention/mla_swa_sm90/config.cuh:10 */
    public static final String ARENA = "Arena";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:235 */
    public static final String ARGS = "Args";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:105 */
    public static final String ARGUMENTS = "Arguments";
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:68 */
    public static final String ASYNCHORIZONTALSTORAGE = "AsyncHorizontalStorage";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:64 */
    public static final String ASYNCRING = "AsyncRing";
    /** attention/hopper/kernel_traits.cuh:41 */
    public static final String ATTENTIONKERNELTRAITS = "AttentionKernelTraits";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:124 */
    public static final String ATTENTIONMETADATA = "AttentionMetadata";
    /** attention/sparse_mla_sm120/execution/attention_params.cuh:72 */
    public static final String ATTENTIONPARAMS = "AttentionParams";
    /** attention/cascade.cuh:679 */
    public static final String ATTENTIONSUM = "AttentionSum";
    /** attention/cascade.cuh:185 */
    public static final String ATTENTIONSUMKERNEL = "AttentionSumKernel";
    /** attention/mla_swa_sm90/config.cuh:74 */
    public static final String ATTENTIONTACTIC = "AttentionTactic";
    /** attention/variant_helper.cuh:74 */
    public static final String ATTENTIONVARIANTBASE = "AttentionVariantBase";
    /** megamoe/detail/mma_sm90.cuh:120 */
    public static final String BF16MMA = "BF16MMA";
    /** megamoe/detail/mma_sm90.cuh:147 */
    public static final String BF16MMASELECTOR = "BF16MMASelector";
    /** attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:32 */
    public static final String BLAYOUT = "BLayout";
    /** comm/trtllm_allreduce_fusion.cuh:1169 */
    public static final String BARRIER = "Barrier";
    /** attention/default_decode_params.cuh:107 */
    public static final String BATCHDECODEPARAMS = "BatchDecodeParams";
    /** attention/default_decode_params.cuh:195 */
    public static final String BATCHDECODEPARAMSMLA = "BatchDecodeParamsMLA";
    /** attention/decode.cuh:406 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEDEVICE = "BatchDecodeWithPagedKVCacheDevice";
    /** attention/decode.cuh:763 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEDISPATCHED = "BatchDecodeWithPagedKVCacheDispatched";
    /** attention/decode.cuh:1133 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEDISPATCHEDMLA = "BatchDecodeWithPagedKVCacheDispatchedMLA";
    /** attention/decode_mla_cute_sm80.cuh:508 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEDISPATCHEDMLACUTESM80 = "BatchDecodeWithPagedKVCacheDispatchedMlaCuteSM80";
    /** attention/decode.cuh:625 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEKERNEL = "BatchDecodeWithPagedKVCacheKernel";
    /** attention/decode.cuh:921 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEKERNELMLA = "BatchDecodeWithPagedKVCacheKernelMLA";
    /** attention/decode_mla_cute_sm80.cuh:86 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEKERNELMLACUTESM80 = "BatchDecodeWithPagedKVCacheKernelMlaCuteSM80";
    /** attention/scheduler.cuh:148 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEWORKESTIMATIONDISPATCHED = "BatchDecodeWithPagedKVCacheWorkEstimationDispatched";
    /** attention/scheduler.cuh:217 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEWORKESTIMATIONDISPATCHEDMLA = "BatchDecodeWithPagedKVCacheWorkEstimationDispatchedMLA";
    /** attention/scheduler.cuh:290 */
    public static final String BATCHDECODEWITHPAGEDKVCACHEWORKESTIMATIONDISPATCHEDMLACUTESM80 = "BatchDecodeWithPagedKVCacheWorkEstimationDispatchedMlaCuteSM80";
    /** attention/hopper/quantization/prefill_sm90.cuh:433 */
    public static final String BATCHFP8PREFILLWITHPAGEDKVCACHEDISPATCHED = "BatchFP8PrefillWithPagedKVCacheDispatched";
    /** attention/hopper/quantization/prefill_sm90.cuh:314 */
    public static final String BATCHFP8PREFILLWITHPAGEDKVCACHEKERNELTRAITSDISPATCHED = "BatchFP8PrefillWithPagedKVCacheKernelTraitsDispatched";
    /** attention/hopper/quantization/prefill_sm90.cuh:553 */
    public static final String BATCHFP8PREFILLWITHRAGGEDKVCACHEDISPATCHED = "BatchFP8PrefillWithRaggedKVCacheDispatched";
    /** attention/hopper/quantization/prefill_sm90.cuh:478 */
    public static final String BATCHFP8PREFILLWITHRAGGEDKVCACHEKERNELTRAITSDISPATCHED = "BatchFP8PrefillWithRaggedKVCacheKernelTraitsDispatched";
    /** megamoe/batch_invariant_topk_reduce.cuh:29 */
    public static final String BATCHINVARIANTREDUCE = "BatchInvariantReduce";
    /** attention/mla_hopper.cuh:1273 */
    public static final String BATCHMLAPAGEATTENTIONHOPPER = "BatchMLAPageAttentionHopper";
    /** attention/mla.cuh:1243 */
    public static final String BATCHMLAPAGEDATTENTION = "BatchMLAPagedAttention";
    /** attention/batch_pod.cuh:160 */
    public static final String BATCHPODWITHKVCACHETENSORDISPATCHED = "BatchPODWithKVCacheTensorDispatched";
    /** attention/persistent.cuh:657 */
    public static final String BATCHPAGEDATTENTIONPERSISTENT = "BatchPagedAttentionPersistent";
    /** attention/default_prefill_params.cuh:300 */
    public static final String BATCHPREFILLPAGEDPARAMS = "BatchPrefillPagedParams";
    /** attention/hopper/tile_scheduler.cuh:79 */
    public static final String BATCHPREFILLPERSISTENTTILESCHEDULER = "BatchPrefillPersistentTileScheduler";
    /** attention/default_prefill_params.cuh:129 */
    public static final String BATCHPREFILLRAGGEDPARAMS = "BatchPrefillRaggedParams";
    /** attention/hopper/tile_scheduler.cuh:201 */
    public static final String BATCHPREFILLTILESCHEDULER = "BatchPrefillTileScheduler";
    /** attention/prefill.cuh:4278 */
    public static final String BATCHPREFILLWITHPAGEDKVCACHEDEVICE = "BatchPrefillWithPagedKVCacheDevice";
    /** attention/prefill.cuh:5205 */
    public static final String BATCHPREFILLWITHPAGEDKVCACHEDISPATCHED = "BatchPrefillWithPagedKVCacheDispatched";
    /** attention/hopper/prefill_sm90.cuh:353 */
    public static final String BATCHPREFILLWITHPAGEDKVCACHEKERNELTRAITSDISPATCHED = "BatchPrefillWithPagedKVCacheKernelTraitsDispatched";
    /** attention/prefill.cuh:4964 */
    public static final String BATCHPREFILLWITHRAGGEDKVCACHEDISPATCHED = "BatchPrefillWithRaggedKVCacheDispatched";
    /** attention/hopper/prefill_sm90.cuh:430 */
    public static final String BATCHPREFILLWITHRAGGEDKVCACHEKERNELTRAITSDISPATCHED = "BatchPrefillWithRaggedKVCacheKernelTraitsDispatched";
    /** pos_enc.cuh:1968 */
    public static final String BATCHQKAPPLYLLAMA31ROTARY = "BatchQKApplyLlama31Rotary";
    /** pos_enc.cuh:2046 */
    public static final String BATCHQKAPPLYLLAMA31ROTARYPOSIDS = "BatchQKApplyLlama31RotaryPosIds";
    /** pos_enc.cuh:1880 */
    public static final String BATCHQKAPPLYROTARY = "BatchQKApplyRotary";
    /** pos_enc.cuh:1950 */
    public static final String BATCHQKAPPLYROTARYINPLACE = "BatchQKApplyRotaryInPlace";
    /** pos_enc.cuh:889 */
    public static final String BATCHQKAPPLYROTARYKERNEL = "BatchQKApplyRotaryKernel";
    /** pos_enc.cuh:1795 */
    public static final String BATCHQKAPPLYROTARYPOSIDS = "BatchQKApplyRotaryPosIds";
    /** pos_enc.cuh:1676 */
    public static final String BATCHQKAPPLYROTARYPOSIDSCOSSINCACHE = "BatchQKApplyRotaryPosIdsCosSinCache";
    /** pos_enc.cuh:349 */
    public static final String BATCHQKAPPLYROTARYPOSIDSCOSSINCACHEHEADPARALLELISMKERNEL = "BatchQKApplyRotaryPosIdsCosSinCacheHeadParallelismKernel";
    /** pos_enc.cuh:416 */
    public static final String BATCHQKAPPLYROTARYPOSIDSCOSSINCACHEKERNEL = "BatchQKApplyRotaryPosIdsCosSinCacheKernel";
    /** pos_enc.cuh:701 */
    public static final String BATCHQKAPPLYROTARYPOSIDSHEADPARALLELISMKERNEL = "BatchQKApplyRotaryPosIdsHeadParallelismKernel";
    /** pos_enc.cuh:772 */
    public static final String BATCHQKAPPLYROTARYPOSIDSKERNEL = "BatchQKApplyRotaryPosIdsKernel";
    /** trtllm/fmha/fmhaRunnerParams.h:160 */
    public static final String BF16QFP8KVTRANSFORMMODE = "Bf16QFp8KvTransformMode";
    /** quantization.cuh:31 */
    public static final String BITORDER = "BitOrder";
    /** attention/persistent.cuh:177 */
    public static final String BLOCKBATCHPAGEDATTENTIONPERSISTENT = "BlockBatchPagedAttentionPersistent";
    /** attention/persistent.cuh:544 */
    public static final String BLOCKBATCHREDUCTIONPERSISTENT = "BlockBatchReductionPersistent";
    /** attention/sm120/nvfp4_attention_sm120/common/block_info.h:23 */
    public static final String BLOCKINFO = "BlockInfo";
    /** megamoe/scheduler.cuh:12 */
    public static final String BLOCKPHASE = "BlockPhase";
    /** norm/ln_silu_headers.cuh:1569 */
    public static final String BLOCKSCALECOLHELPER = "BlockScaleColHelper";
    /** norm/ln_silu_headers.cuh:1474 */
    public static final String BLOCKSCALEHELPERBASE = "BlockScaleHelperBase";
    /** norm/ln_silu_headers.cuh:1567 */
    public static final String BLOCKSCALEROWHELPER = "BlockScaleRowHelper";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:26 */
    public static final String BLOCKSCALEDBASICCHUNK = "BlockScaledBasicChunk";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:36 */
    public static final String BLOCKSCALEDCONFIG = "BlockScaledConfig";
    /** sampling.cuh:128 */
    public static final String BOOLDIFFOP = "BoolDiffOp";
    /** megamoe/layout.cuh:294 */
    public static final String BUFFER = "Buffer";
    /** comm/mixed_comm_decl.cuh:207 */
    public static final String BUFFERINFO = "BufferInfo";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:597 */
    public static final String BUILDTOUCHEDUNION = "BuildTouchedUnion";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:58 */
    public static final String BULKREADY = "BulkReady";
    /** trtllm/common/reduceKernelUtils.cuh:39 */
    public static final String BYTESTOTYPE = "BytesToType";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:156 */
    public static final String CLOSE = "CLOSE";
    /** attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:62 */
    public static final String CLAYOUT = "CLayout";
    /** attention/sparse_mla_sm120/model/kv_cache_traits.cuh:266 */
    public static final String CACHEFORMATINFO = "CacheFormatInfo";
    /** air_top_p.cuh:483 */
    public static final String CALCAIRTOPPBLOCKNUM = "CalcAirTopPBlockNum";
    /** topk.cuh:3412 */
    public static final String CANIMPLEMENTFILTEREDTOPK = "CanImplementFilteredTopK";
    /** gemm/cutlass_gemm_configs.h:333 */
    public static final String CANDIDATECONFIGTYPEPARAM = "CandidateConfigTypeParam";
    /** attention/mla_swa_sm90/launch.cuh:76 */
    public static final String CAPACITY = "Capacity";
    /** attention/blackwell/collective/fmha_fusion.hpp:105 */
    public static final String CAUSALMASK = "CausalMask";
    /** comm/pcie_ipc_ce_ring.cuh:323 */
    public static final String CEPIPEDGEOMETRY = "CePipedGeometry";
    /** comm/pcie_ipc_ce_ring.cuh:50 */
    public static final String CERESOURCES = "CeResources";
    /** sampling.cuh:2465 */
    public static final String CHAINSPECULATIVESAMPLING = "ChainSpeculativeSampling";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/wrapper.cuh:20 */
    public static final String CHECK = "Check";
    /** mamba/kernel_checkpointing_ssu_main.cuh:26 */
    public static final String CHECKPOINTINGSSUMAINSTORAGE = "CheckpointingSsuMainStorage";
    /** mamba/checkpointing_ssu.cuh:22 */
    public static final String CHECKPOINTINGSSUPARAMS = "CheckpointingSsuParams";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:27 */
    public static final String CHECKPOINTINGSSUPRECOMPUTESTORAGE = "CheckpointingSsuPrecomputeStorage";
    /** mamba/kernel_checkpointing_ssu.cuh:76 */
    public static final String CHECKPOINTINGSSUSTORAGE = "CheckpointingSsuStorage";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:43 */
    public static final String CHECKPOINTINGSSUSTORAGE8BIT = "CheckpointingSsuStorage8bit";
    /** comm/ulysses_lowp.cuh:182 */
    public static final String CHUNKSPEC = "ChunkSpec";
    /** gemm/cutlass_gemm_configs.h:278 */
    public static final String CLUSTERSHAPE = "ClusterShape";
    /** attention/hopper/epilogue.cuh:65 */
    public static final String COLLECTIVEEPILOGUE = "CollectiveEpilogue";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:63 */
    public static final String COLLECTIVEEPILOGUEFWD = "CollectiveEpilogueFwd";
    /** attention/hopper/mainloop.cuh:26 */
    public static final String COLLECTIVEMAINLOOP = "CollectiveMainloop";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:37 */
    public static final String COLLECTIVEMAINLOOPFWD = "CollectiveMainloopFwd";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:66 */
    public static final String COLLECTIVEMMALORA = "CollectiveMmaLoRA";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:145 */
    public static final String COLLECTIVEMMALORASM120 = "CollectiveMmaLoRaSm120";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:214 */
    public static final String COLLECTIVESTORAGEWITHC = "CollectiveStorageWithC";
    /** comm/moe_alltoall_sentinel.cuh:174 */
    public static final String COMBINEPARAMS = "CombineParams";
    /** topk.cuh:3005 */
    public static final String COMPUTEFILTEREDTOPKVECSIZE = "ComputeFilteredTopKVecSize";
    /** fused_qk_norm_rope.cuh:93 */
    public static final String COMPUTEFREQYARN = "ComputeFreqYarn";
    /** trtllm/fmha/lse.cuh:51 */
    public static final String COMPUTELSEFROMMD = "ComputeLSEFromMD";
    /** trtllm/fmha/lse.cuh:31 */
    public static final String COMPUTELSEFROMMDKERNEL = "ComputeLSEFromMDKernel";
    /** attention/sparse_mla_sm120/compute/tile_traits.cuh:16 */
    public static final String COMPUTETRAITS = "ComputeTraits";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:237 */
    public static final String COMPUTETRAITSSWAPAB = "ComputeTraitsSwapAB";
    /** concat_mla.cuh:230 */
    public static final String CONCATMLAK = "ConcatMLAK";
    /** concat_mla.cuh:140 */
    public static final String CONCATMLAKKERNEL = "ConcatMLAKKernel";
    /** concat_mla.cuh:42 */
    public static final String CONCATMLAVECTRAITS = "ConcatMLAVecTraits";
    /** topk.cuh:1044 */
    public static final String CONFIGURABLEPAGETABLEKERNELPOLICY = "ConfigurablePageTableKernelPolicy";
    /** gemm/fp8_gemm_template_sm100.h:127 */
    public static final String CONSUMERSTORECALLBACKS = "ConsumerStoreCallbacks";
    /** comm/dcp_lse_reduce.cuh:108 */
    public static final String CONV = "Conv";
    /** norm/ln_silu_headers.cuh:248 */
    public static final String CONVERTER = "Converter";
    /** trtllm/fused_moe/RoutingKernel.cuh:61 */
    public static final String COOPLAUNCHSMCOUNTS = "CoopLaunchSMCounts";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:966 */
    public static final String COPYATOMC_ = "CopyAtomC_";
    /** comm/pcie_ipc_all_gather.cuh:220 */
    public static final String COPYENGINEBARRIERPARAMS = "CopyEngineBarrierParams";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:965 */
    public static final String COPYOPS2R_ = "CopyOpS2R_";
    /** attention/scheduler.cuh:52 */
    public static final String COPYTOPAGELOCKEDBUFFER = "CopyToPageLockedBuffer";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/copy_atom.cuh:40 */
    public static final String COPY_TRAITS = "Copy_Traits";
    /** mamba/kernel_checkpointing_ssu_common.cuh:172 */
    public static final String COPY_PROP = "Copy_prop";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:47 */
    public static final String COUNTEDHANDOFF = "CountedHandoff";
    /** trtllm/fmha/fmhaKernels.cuh:105 */
    public static final String CTALAUNCHPARAMS = "CtaLaunchParams";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:1196 */
    public static final String CTATILECOORD = "CtaTileCoord";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:963 */
    public static final String CTATILEMNK_ = "CtaTileMNK_";
    /** attention/qsa_sparse_paged.cuh:856 */
    public static final String CTASPERSM = "CtasPerSm";
    /** gemm/bmm_fp8.cuh:66 */
    public static final String CUBLASLTDELETER = "CuBlasLtDeleter";
    /** gemm/bmm_fp8.cuh:75 */
    public static final String CUBLASLTDESCRIPTOR = "CuBlasLtDescriptor";
    /** gemm/bmm_fp8.cuh:85 */
    public static final String CUBLASLTMATMULDESCRIPTOR = "CuBlasLtMatmulDescriptor";
    /** gemm/bmm_fp8.cuh:117 */
    public static final String CUBLASLTMATMULPREFERENCE = "CuBlasLtMatmulPreference";
    /** gemm/bmm_fp8.cuh:100 */
    public static final String CUBLASLTMATRIXLAYOUT = "CuBlasLtMatrixLayout";
    /** comm/vllm_custom_all_reduce.cuh:293 */
    public static final String CUSTOMALLREDUCE = "CustomAllreduce";
    /** attention/blackwell/kernel/gather_tensor.hpp:83 */
    public static final String CUSTOMSTRIDE = "CustomStride";
    /** gemm/bf16_gemm_cutlass.h:42 */
    public static final String CUTLASSBF16GEMMRUNNER = "CutlassBf16GemmRunner";
    /** gemm/bf16_gemm_cutlass.h:28 */
    public static final String CUTLASSBF16GEMMRUNNERINTERFACE = "CutlassBf16GemmRunnerInterface";
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:73 */
    public static final String CUTLASSFP8GROUPWISESCALEDGROUPGEMMSM100 = "CutlassFP8GroupwiseScaledGroupGEMMSM100";
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:84 */
    public static final String CUTLASSFP8GROUPWISESCALEDGROUPGEMMSM120 = "CutlassFP8GroupwiseScaledGroupGEMMSM120";
    /** gemm/fp4_gemm_cutlass.h:62 */
    public static final String CUTLASSFP4GEMMRUNNER = "CutlassFp4GemmRunner";
    /** gemm/fp4_gemm_cutlass.h:41 */
    public static final String CUTLASSFP4GEMMRUNNERINTERFACE = "CutlassFp4GemmRunnerInterface";
    /** gemm/fp8_gemm_cutlass.h:43 */
    public static final String CUTLASSFP8GEMMRUNNER = "CutlassFp8GemmRunner";
    /** gemm/fp8_gemm_cutlass.h:28 */
    public static final String CUTLASSFP8GEMMRUNNERINTERFACE = "CutlassFp8GemmRunnerInterface";
    /** gemm/cutlass_gemm_configs.h:331 */
    public static final String CUTLASSGEMMCONFIG = "CutlassGemmConfig";
    /** gemm/gemm_groupwise_sm100.cuh:31 */
    public static final String CUTLASSGROUPWISESCALEDGEMMSM100 = "CutlassGroupwiseScaledGEMMSM100";
    /** gemm/gemm_groupwise_sm100.cuh:151 */
    public static final String CUTLASSGROUPWISESCALEDGEMMSM100LOWLATENCY = "CutlassGroupwiseScaledGEMMSM100LowLatency";
    /** gemm/gemm_groupwise_sm120.cuh:111 */
    public static final String CUTLASSGROUPWISESCALEDGEMMSM120 = "CutlassGroupwiseScaledGEMMSM120";
    /** gemm/gemm_groupwise_sm120.cuh:225 */
    public static final String CUTLASSGROUPWISESCALEDGEMMSM120LOWLATENCY = "CutlassGroupwiseScaledGEMMSM120LowLatency";
    /** gemm/group_gemm_mxfp4_groupwise_sm100.cuh:95 */
    public static final String CUTLASSMXFP4GROUPWISESCALEDGROUPGEMMSM100 = "CutlassMXFP4GroupwiseScaledGroupGEMMSM100";
    /** gemm/group_gemm_mxfp4_groupwise_sm120.cuh:112 */
    public static final String CUTLASSMXFP4GROUPWISESCALEDGROUPGEMMSM120 = "CutlassMXFP4GroupwiseScaledGroupGEMMSM120";
    /** gemm/mxfp8_gemm_cutlass.h:61 */
    public static final String CUTLASSMXFP8GEMMRUNNER = "CutlassMxfp8GemmRunner";
    /** gemm/mxfp8_gemm_cutlass.h:40 */
    public static final String CUTLASSMXFP8GEMMRUNNERINTERFACE = "CutlassMxfp8GemmRunnerInterface";
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:85 */
    public static final String CUTLASSMXFP8GEMMRUNNERSM120 = "CutlassMxfp8GemmRunnerSm120";
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:112 */
    public static final String CUTLASSNVFP4GROUPWISESCALEDGROUPGEMMSM120 = "CutlassNVFP4GroupwiseScaledGroupGEMMSM120";
    /** gemm/group_gemm.cuh:45 */
    public static final String CUTLASSSEGMENTGEMMRUN = "CutlassSegmentGEMMRun";
    /** gemm/group_gemm_sm90.cuh:50 */
    public static final String CUTLASSSEGMENTGEMMSM90RUN = "CutlassSegmentGEMMSM90Run";
    /** gemm/cutlass_gemm_configs.h:36 */
    public static final String CUTLASSTILECONFIG = "CutlassTileConfig";
    /** gemm/cutlass_gemm_configs.h:109 */
    public static final String CUTLASSTILECONFIGSM100 = "CutlassTileConfigSM100";
    /** gemm/cutlass_gemm_configs.h:146 */
    public static final String CUTLASSTILECONFIGSM120 = "CutlassTileConfigSM120";
    /** gemm/cutlass_gemm_configs.h:84 */
    public static final String CUTLASSTILECONFIGSM90 = "CutlassTileConfigSM90";
    /** fused_moe/da_moe.cuh:525 */
    public static final String DACOMPACTCOUNTSFORSORT = "DACompactCountsForSort";
    /** fused_moe/da_moe.cuh:626 */
    public static final String DACOMPUTESIMILARITIES = "DAComputeSimilarities";
    /** fused_moe/da_moe.cuh:655 */
    public static final String DAFINISHSELECTION = "DAFinishSelection";
    /** fused_moe/da_moe.cuh:430 */
    public static final String DANEXTPOWEROFTWO = "DANextPowerOfTwo";
    /** fused_moe/da_moe.cuh:701 */
    public static final String DASELECTORKERNEL = "DASelectorKernel";
    /** fused_moe/da_moe.cuh:494 */
    public static final String DASORTCOUNTSCUBDESCENDING = "DASortCountsCubDescending";
    /** fused_moe/da_moe.cuh:441 */
    public static final String DASORTCOUNTSREGISTERBITONICDESCENDING = "DASortCountsRegisterBitonicDescending";
    /** fused_moe/da_moe.cuh:466 */
    public static final String DASORTCOUNTSWARPBITONICDESCENDING = "DASortCountsWarpBitonicDescending";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1185 */
    public static final String DISPATCH_BOOL_ = "DISPATCH_BOOL_";
    /** gemm/tgv_gemm.cuh:199 */
    public static final String DMA_A_WARP = "DMA_A_warp";
    /** gemm/tgv_gemm.cuh:325 */
    public static final String DMA_B_WARP = "DMA_B_warp";
    /** quantization.cuh:38 */
    public static final String DTYPEOUT = "DTypeOut";
    /** comm/pcie_ipc_reduce_scatter.cuh:104 */
    public static final String DTYPEPACK = "DTypePack";
    /** comm/pcie_ipc_reduce_scatter.cuh:101 */
    public static final String DTYPETRAITS = "DTypeTraits";
    /** megamoe/layout.cuh:269 */
    public static final String DATA = "Data";
    /** sampling.cuh:658 */
    public static final String DATAANDINDEX = "DataAndIndex";
    /** trtllm/fused_moe/RoutingKernel.h:39 */
    public static final String DATABASE = "DataBase";
    /** trtllm/common.h:210 */
    public static final String DATA_TYPE = "Data_type";
    /** utils.cuh:399 */
    public static final String DEBUGPRINTCUDAARRAY = "DebugPrintCUDAArray";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:52 */
    public static final String DECODENVFP4SMEM = "DecodeNVFP4Smem";
    /** attention/scheduler.cuh:521 */
    public static final String DECODEPLAN = "DecodePlan";
    /** attention/scheduler.cuh:435 */
    public static final String DECODEPLANIMPL = "DecodePlanImpl";
    /** attention/scheduler.cuh:377 */
    public static final String DECODEPLANINFO = "DecodePlanInfo";
    /** attention/scheduler.cuh:538 */
    public static final String DECODEPLANWORKSPACESIZE = "DecodePlanWorkspaceSize";
    /** attention/scheduler.cuh:360 */
    public static final String DECODESPLITKVINDPTR = "DecodeSplitKVIndptr";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:42 */
    public static final String DECODETILECFG = "DecodeTileCfg";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:21 */
    public static final String DECODETILEPRIMARY = "DecodeTilePrimary";
    /** megamoe/mxfp4_dequant.cuh:127 */
    public static final String DECODETILEROW = "DecodeTileRow";
    /** attention/variants.cuh:30 */
    public static final String DEFAULTATTENTION = "DefaultAttention";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1134 */
    public static final String DEFAULTROUTINGLAUNCHCONFIG = "DefaultRoutingLaunchConfig";
    /** attention/hopper/attention_updater.cuh:143 */
    public static final String DEFAULTUPDATER = "DefaultUpdater";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/delta_correction.cuh:25 */
    public static final String DELTASCORRECTION = "DeltaSCorrection";
    /** topk.cuh:821 */
    public static final String DETERMINISTICCOLLECTCOUNTPAIR = "DeterministicCollectCountPair";
    /** topk.cuh:826 */
    public static final String DETERMINISTICCOLLECTCOUNTPAIRSUM = "DeterministicCollectCountPairSum";
    /** topk.cuh:326 */
    public static final String DETERMINISTICCONTIGUOUSCOLLECT = "DeterministicContiguousCollect";
    /** sampling.cuh:191 */
    public static final String DETERMINISTICINCLUSIVESUM = "DeterministicInclusiveSum";
    /** topk.cuh:283 */
    public static final String DETERMINISTICTHREADSTRIDEDCOLLECT = "DeterministicThreadStridedCollect";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:148 */
    public static final String DEVICECAPS = "DeviceCaps";
    /** gemm/mxfp8_gemm_template_sm120.h:78 */
    public static final String DEVICEGEMMMXFP8GEMMSM120_ = "DeviceGemmMxfp8GemmSm120_";
    /** attention/mla.cuh:767 */
    public static final String DEVICEPERSISTENTMERGESTATES = "DevicePersistentMergeStates";
    /** sampling.cuh:584 */
    public static final String DEVICESAMPLINGFROMPROB = "DeviceSamplingFromProb";
    /** topk.cuh:1022 */
    public static final String DIRECTPAGETABLEKERNELPOLICY = "DirectPageTableKernelPolicy";
    /** comm/moe_alltoall_sentinel.cuh:135 */
    public static final String DISPATCHPARAMS = "DispatchParams";
    /** attention/mla_swa_sm90/device/contracts.cuh:13 */
    public static final String DSMDIRECTACCUMLAYOUT = "DsmDirectAccumLayout";
    /** attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:89 */
    public static final String DSTTENSOR = "DstTensor";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:22 */
    public static final String DSV32DECODESMEM = "Dsv32DecodeSmem";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/resources.cuh:38 */
    public static final String DSV41BF16CACHE = "Dsv41Bf16Cache";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/resources.cuh:8 */
    public static final String DSV41BF16RESOURCES = "Dsv41Bf16Resources";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/resources.cuh:24 */
    public static final String DSV41BF16SMEM = "Dsv41Bf16Smem";
    /** attention/sparse_mla_sm120/model/dsv41_layout.cuh:47 */
    public static final String DSV41FP4LAYOUTT = "Dsv41Fp4LayoutT";
    /** attention/sparse_mla_sm120/model/dsv41_layout.cuh:19 */
    public static final String DSV41FP8LAYOUTT = "Dsv41Fp8LayoutT";
    /** attention/sparse_mla_sm120/model/dsv41_layout.cuh:6 */
    public static final String DSV41GEOMETRY = "Dsv41Geometry";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:62 */
    public static final String DSV41MIXEDCACHEDECODERESOURCES = "Dsv41MixedCacheDecodeResources";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/decode_schedule.cuh:13 */
    public static final String DSV41MIXEDCACHEDECODESCHEDULE = "Dsv41MixedCacheDecodeSchedule";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:69 */
    public static final String DSV41MIXEDCACHEPREFILLRESOURCES = "Dsv41MixedCachePrefillResources";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:10 */
    public static final String DSV41MIXEDCACHEPREFILLSCHEDULE = "Dsv41MixedCachePrefillSchedule";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:42 */
    public static final String DSV41MIXEDCACHEROLERESOURCES = "Dsv41MixedCacheRoleResources";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:14 */
    public static final String DSV41MIXEDCACHESHAREDLAYOUT = "Dsv41MixedCacheSharedLayout";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_gather.cuh:10 */
    public static final String DSV41PREFILLGATHERSCHEDULE = "Dsv41PrefillGatherSchedule";
    /** attention/sparse_mla_sm120/model/dsv4_geometry.cuh:4 */
    public static final String DSV4GEOMETRY = "Dsv4Geometry";
    /** attention/sparse_mla_sm120/execution/attention_params.cuh:44 */
    public static final String DSV4NVFP4ATTENTIONPARAMS = "Dsv4Nvfp4AttentionParams";
    /** attention/sparse_mla_sm120/model/dsv4_nvfp4_layout.cuh:13 */
    public static final String DSV4NVFP4LAYOUT = "Dsv4Nvfp4Layout";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:18 */
    public static final String DSV4NVFP4OPERANDRESOURCES = "Dsv4Nvfp4OperandResources";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:10 */
    public static final String DSV4NVFP4SYNC = "Dsv4Nvfp4Sync";
    /** attention/sparse_mla_sm120/execution/attention_params.cuh:35 */
    public static final String DSV4PAGEDIVISORS = "Dsv4PageDivisors";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:527 */
    public static final String DYNADDRESS = "DynAddress";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:164 */
    public static final String DYNAMICPERSISTENTTILESCHEDULER = "DynamicPersistentTileScheduler";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:11 */
    public static final String E2M1ENCODING = "E2m1Encoding";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:15 */
    public static final String E4M3ENCODING = "E4m3Encoding";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:18 */
    public static final String E4M3G16SCALESPEC = "E4m3G16ScaleSpec";
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:16 */
    public static final String EPEXCEPTION = "EPException";
    /** gemm/tgv_gemm.cuh:599 */
    public static final String EPILOG_WARP = "EPILOG_warp";
    /** trtllm/batched_gemm/KernelRunner.h:94 */
    public static final String ELTWISEACTTYPE = "EltwiseActType";
    /** comm/ulysses_pcie.cuh:118 */
    public static final String ENQUEUEABORT = "EnqueueAbort";
    /** comm/ulysses_pcie.cuh:110 */
    public static final String ENQUEUEBARRIER = "EnqueueBarrier";
    /** comm/ulysses_pcie.cuh:134 */
    public static final String ENQUEUEPEERCOPY = "EnqueuePeerCopy";
    /** pos_enc.cuh:1276 */
    public static final String ENTRY = "Entry";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:276 */
    public static final String EPILOGUEARGUMENTS = "EpilogueArguments";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:309 */
    public static final String EPILOGUEPARAMS = "EpilogueParams";
    /** gemm/cutlass_gemm_configs.h:187 */
    public static final String EPILOGUESCHEDULETYPE = "EpilogueScheduleType";
    /** exception.h:74 */
    public static final String ERROR = "Error";
    /** attention/mla_swa_sm90/config.cuh:138 */
    public static final String EVENTTRAITS = "EventTraits";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:155 */
    public static final String EXECUTIONPLAN = "ExecutionPlan";
    /** trtllm/fused_moe/RoutingKernel.h:247 */
    public static final String EXPERTIDTYPE = "ExpertIdType";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:28 */
    public static final String F8 = "F8";
    /** utils.cuh:410 */
    public static final String FA2DETERMINECTATILEQ = "FA2DetermineCtaTileQ";
    /** comm/pcie_ipc_all_reduce.cuh:2365 */
    public static final String FI_PCIE_IPC_LAUNCH = "FI_PCIE_IPC_LAUNCH";
    /** sampling.cuh:302 */
    public static final String FLASHINFER_SAMPLING_LAUNCH_BOUNDS = "FLASHINFER_SAMPLING_LAUNCH_BOUNDS";
    /** attention/blackwell/device/fmha.hpp:54 */
    public static final String FMHA = "FMHA";
    /** norm/fused_dit_layernorm.cuh:291 */
    public static final String FP4CONVERTER = "FP4Converter";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_convert.cuh:49 */
    public static final String FP4E2M1CONVERTER = "FP4E2M1Converter";
    /** gemm/fp4_gemm_cutlass.h:58 */
    public static final String FP4GEMMTYPE = "FP4GemmType";
    /** attention/hopper/quantization/kernel_traits.cuh:165 */
    public static final String FP8ATTENTIONKERNELTRAITS = "FP8AttentionKernelTraits";
    /** attention/hopper/quantization/epilogue.cuh:22 */
    public static final String FP8COLLECTIVEEPILOGUE = "FP8CollectiveEpilogue";
    /** attention/hopper/quantization/mainloop_load.cuh:26 */
    public static final String FP8COLLECTIVEMAINLOOP = "FP8CollectiveMainloop";
    /** norm/fused_dit_layernorm.cuh:388 */
    public static final String FP8CONVERTER = "FP8Converter";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_convert.cuh:36 */
    public static final String FP8E4M3CONVERTER = "FP8E4M3Converter";
    /** megamoe/detail/mma_sm90.cuh:13 */
    public static final String FP8MMA = "FP8MMA";
    /** megamoe/detail/mma_sm90.cuh:75 */
    public static final String FP8MMARS = "FP8MMARS";
    /** megamoe/detail/mma_sm90.cuh:32 */
    public static final String FP8MMASELECTOR = "FP8MMASelector";
    /** megamoe/detail/mma_sm90.cuh:95 */
    public static final String FP8RSMMASELECTOR = "FP8RSMMASelector";
    /** attention/hopper/quantization/mainloop_sparse_load.cuh:36 */
    public static final String FP8SPARSECOLLECTIVEMAINLOOP = "FP8SparseCollectiveMainloop";
    /** page.cuh:870 */
    public static final String FP8TOKENHEADQUANTIZEAPPENDPAGEDKVCACHEWITHSLOTMAPPING = "FP8TokenHeadQuantizeAppendPagedKVCacheWithSlotMapping";
    /** page.cuh:788 */
    public static final String FP8TOKENHEADQUANTIZEAPPENDPAGEDKVCACHEWITHSLOTMAPPINGKERNEL = "FP8TokenHeadQuantizeAppendPagedKVCacheWithSlotMappingKernel";
    /** comm/ulysses_pcie.cuh:96 */
    public static final String FILLPEERSIGNALS = "FillPeerSignals";
    /** topk.cuh:3386 */
    public static final String FILTEREDTOPK = "FilteredTopK";
    /** topk.cuh:2386 */
    public static final String FILTEREDTOPKMODE = "FilteredTopKMode";
    /** topk.cuh:2299 */
    public static final String FILTEREDTOPKORDEREDBITS = "FilteredTopKOrderedBits";
    /** topk.cuh:3355 */
    public static final String FILTEREDTOPKPAGETABLETRANSFORM = "FilteredTopKPageTableTransform";
    /** topk.cuh:3369 */
    public static final String FILTEREDTOPKRAGGEDTRANSFORM = "FilteredTopKRaggedTransform";
    /** topk.cuh:2322 */
    public static final String FILTEREDTOPKTRAITS = "FilteredTopKTraits";
    /** attention/sm120/nvfp4_attention_sm120/kernel/traits.h:69 */
    public static final String FLASH_FWD_KERNEL_TRAITS = "Flash_fwd_kernel_traits";
    /** attention/sm120/nvfp4_attention_sm120/common/params.h:64 */
    public static final String FLASH_FWD_PARAMS = "Flash_fwd_params";
    /** sampling.cuh:134 */
    public static final String FLOAT2SOFTMAXREDUCEOP = "Float2SoftmaxReduceOp";
    /** norm/fused_dit_layernorm.cuh:511 */
    public static final String FLOAT2SUM = "Float2Sum";
    /** trtllm/fmha/fmhaRunnerParams.h:65 */
    public static final String FMHAKERNELTYPE = "FmhaKernelType";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:52 */
    public static final String FOOTERSCALELAYOUT = "FooterScaleLayout";
    /** comm/trtllm_mnnvl_allreduce.cuh:141 */
    public static final String FP16BITCAST = "Fp16BitCast";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh:23 */
    public static final String FP8DECODEGATHERSCHEDULE = "Fp8DecodeGatherSchedule";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:97 */
    public static final String FP8DECODESHAREDLAYOUT = "Fp8DecodeSharedLayout";
    /** gemm/bmm_fp8.cuh:310 */
    public static final String FP8GEMMDESCRIPTORS = "Fp8GemmDescriptors";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/resources.cuh:9 */
    public static final String FP8PREFILLRESOURCES = "Fp8PrefillResources";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:82 */
    public static final String FP8PREFILLSYNC = "Fp8PrefillSync";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:35 */
    public static final String FP8WEIGHTQUAD = "Fp8WeightQuad";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:37 */
    public static final String FRAG8 = "Frag8";
    /** norm/fused_qk_rmsnorm_rope.cuh:635 */
    public static final String FREQCACHEENTRY = "FreqCacheEntry";
    /** topk_common.cuh:40 */
    public static final String FROMORDERED = "FromOrdered";
    /** attention/scheduler.cuh:417 */
    public static final String FROMVECTOR = "FromVector";
    /** norm.cuh:521 */
    public static final String FUSEDADDRMSNORM = "FusedAddRMSNorm";
    /** norm.cuh:804 */
    public static final String FUSEDADDRMSNORMFP8BLOCKQUANT = "FusedAddRMSNormFP8BlockQuant";
    /** norm.cuh:711 */
    public static final String FUSEDADDRMSNORMFP8BLOCKQUANTKERNEL = "FusedAddRMSNormFP8BlockQuantKernel";
    /** norm.cuh:424 */
    public static final String FUSEDADDRMSNORMKERNEL = "FusedAddRMSNormKernel";
    /** norm.cuh:662 */
    public static final String FUSEDADDRMSNORMQUANT = "FusedAddRMSNormQuant";
    /** norm.cuh:558 */
    public static final String FUSEDADDRMSNORMQUANTKERNEL = "FusedAddRMSNormQuantKernel";
    /** comm/dcp_lse_reduce.cuh:177 */
    public static final String FUSEDKERNEL = "FusedKernel";
    /** norm/fused_dit_layernorm.cuh:479 */
    public static final String FUSEDLAYERNORMMODE = "FusedLayerNormMode";
    /** comm/trtllm_allreduce_fusion.cuh:1239 */
    public static final String FUSEDOP = "FusedOp";
    /** fused_qk_norm_rope.cuh:132 */
    public static final String FUSEDQKNORMROPEKERNEL = "FusedQKNormRopeKernel";
    /** fused_qk_norm_rope.cuh:327 */
    public static final String FUSEDQKNORMROPELAUNCHER = "FusedQKNormRopeLauncher";
    /** gemm/fp4_gemm_epilogue_sm103.h:125 */
    public static final String FUSIONCALLBACKS = "FusionCallbacks";
    /** comm/trtllm_allreduce_fusion.cuh:1006 */
    public static final String FUSIONPATTERNTRAITS = "FusionPatternTraits";
    /** norm/fused_dit_layernorm.cuh:97 */
    public static final String FWDPARAM = "FwdParam";
    /** attention/blackwell/fmha_cutlass_sm100.cuh:39 */
    public static final String FWDRUNNER = "FwdRunner";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:803 */
    public static final String GATHER = "Gather";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:308 */
    public static final String GATHERSCHEDULE = "GatherSchedule";
    /** gemm/mm_bf16_cublaslt.cuh:56 */
    public static final String GEMMDESCRIPTORS = "GemmDescriptors";
    /** megamoe/detail/common.cuh:135 */
    public static final String GEMMTYPE = "GemmType";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1870 */
    public static final String GEMMUNIVERSALLORASM120 = "GemmUniversalLoRaSm120";
    /** norm.cuh:875 */
    public static final String GEMMAFUSEDADDRMSNORM = "GemmaFusedAddRMSNorm";
    /** norm.cuh:840 */
    public static final String GEMMARMSNORM = "GemmaRMSNorm";
    /** sampling.cuh:681 */
    public static final String GENERATEGUMBELNOISE = "GenerateGumbelNoise";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:40 */
    public static final String GEO = "Geo";
    /** trtllm/fmha/fmhaKernels.cuh:1671 */
    public static final String GET = "Get";
    /** fused_moe/da_moe.cuh:298 */
    public static final String GETACTIVECAPTURECONTEXT = "GetActiveCaptureContext";
    /** attention/hopper/variants.cuh:94 */
    public static final String GETATTENTIONUPDATER = "GetAttentionUpdater";
    /** fused_moe/da_moe.cuh:90 */
    public static final String GETCAPTUREINFO = "GetCaptureInfo";
    /** utils.cuh:386 */
    public static final String GETCUDAMULTIPROCESSORCOUNT = "GetCudaMultiProcessorCount";
    /** fused_moe/da_moe.cuh:193 */
    public static final String GETGRAPHEDGECOUNT = "GetGraphEdgeCount";
    /** fused_moe/da_moe.cuh:212 */
    public static final String GETGRAPHNODEDEPENDENCIES = "GetGraphNodeDependencies";
    /** fused_moe/da_moe.cuh:202 */
    public static final String GETGRAPHNODEDEPENDENCIESVIEW = "GetGraphNodeDependenciesView";
    /** utils.cuh:371 */
    public static final String GETMAXCLUSTERSIZE = "GetMaxClusterSize";
    /** sampling.cuh:271 */
    public static final String GETMAXVALUE = "GetMaxValue";
    /** allocator.h:28 */
    public static final String GETPTRFROMBASEOFFSET = "GetPtrFromBaseOffset";
    /** topk.cuh:41 */
    public static final String GETRADIXTOPKLAUNCHCONFIG = "GetRadixTopKLaunchConfig";
    /** pos_enc.cuh:1307 */
    public static final String GETROPELAUNCHOVERRIDE = "GetRopeLaunchOverride";
    /** sampling.cuh:1658 */
    public static final String GETSPLITROWSAMPLINGCLUSTERSIZE = "GetSplitRowSamplingClusterSize";
    /** topk.cuh:3425 */
    public static final String GETTOPKALGOOVERRIDE = "GetTopKAlgoOverride";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:220 */
    public static final String GIN = "Gin";
    /** comm/rdma_moe_alltoall/gin_layout.cuh:21 */
    public static final String GINARENALAYOUT = "GinArenaLayout";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:26 */
    public static final String GINLAUNCH = "GinLaunch";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:830 */
    public static final String GINOPAQUEDISPATCH = "GinOpaqueDispatch";
    /** fused_moe/da_moe.cuh:234 */
    public static final String GRAPHNODEDEPENDSON = "GraphNodeDependsOn";
    /** fused_moe/da_moe.cuh:50 */
    public static final String GRAPHTOPOLOGY = "GraphTopology";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:68 */
    public static final String GROUPSTORAGE = "GroupStorage";
    /** mamba/kernel_selective_state_update_mtp_horizontal.cuh:62 */
    public static final String GROUPSTORAGEHORIZONTAL = "GroupStorageHorizontal";
    /** comm/ulysses_lowp.cuh:472 */
    public static final String GROUPEDAMAXKERNEL = "GroupedAmaxKernel";
    /** gemm/gemm_groupwise_sm120.cuh:53 */
    public static final String HANDLETRIVIALGROUPWISEGEMMDIMS = "HandleTrivialGroupwiseGemmDims";
    /** fused_moe/da_moe.cuh:227 */
    public static final String HAVESAMEGRAPHDEPENDENCIES = "HaveSameGraphDependencies";
    /** mamba/kernel_checkpointing_ssu_main.cuh:723 */
    public static final String HEADCOORDS = "HeadCoords";
    /** mamba/kernel_checkpointing_ssu_main.cuh:707 */
    public static final String HEADMETASSU = "HeadMetaSSU";
    /** attention/scheduler.cuh:1214 */
    public static final String HOLISTICPLANINFO = "HolisticPlanInfo";
    /** attention/mla_hopper.cuh:124 */
    public static final String HOPPERKERNELTRAITS = "HopperKernelTraits";
    /** attention/mla_hopper.cuh:67 */
    public static final String HOPPERSHAREDSTORAGEQKVO = "HopperSharedStorageQKVO";
    /** attention/blackwell/kernel/fmha_tile_scheduler.hpp:39 */
    public static final String HOSTPRECOMPUTEDTILESCHEDULER = "HostPrecomputedTileScheduler";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:109 */
    public static final String IMPLEMENTATION = "Implementation";
    /** fast_topk_clusters_exact.cuh:20 */
    public static final String INCLUSIVEWARPDOWNSCAN = "InclusiveWarpDownScan";
    /** comm/trtllm_allreduce_fusion.cuh:1616 */
    public static final String INDEXHELPER = "IndexHelper";
    /** attention/blackwell/kernel/gather_tensor.hpp:48 */
    public static final String INDEXEDGATHER = "IndexedGather";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:200 */
    public static final String INITROUTE = "InitRoute";
    /** mamba/seq_chunk_cumsum.cuh:163 */
    public static final String INITTILESTATEKERNEL = "InitTileStateKernel";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:83 */
    public static final String INLINESCALELAYOUT = "InlineScaleLayout";
    /** trtllm/fused_moe/IntFastDiv.h:32 */
    public static final String INTFASTDIV = "IntFastDiv";
    /** norm/ln_silu_headers.cuh:609 */
    public static final String INTERCTASYNC = "InterCTASync";
    /** megamoe/scheduler.cuh:325 */
    public static final String INTERLEAVEDMEGAMOESCHEDULER = "InterleavedMegaMoEScheduler";
    /** comm/pcie_ipc_all_reduce.cuh:890 */
    public static final String IPCTP2REMOTEPUSHDATA = "IpcTp2RemotePushData";
    /** attention/prefill.cuh:457 */
    public static final String ISINVALID = "IsInvalid";
    /** attention/cutlass_mla.cuh:34 */
    public static final String ISPERSISTENT = "IsPersistent";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:120 */
    public static final String ISPOWEROF2 = "IsPowerOf2";
    /** attention/mla_swa_sm90/primitives.cuh:7 */
    public static final String ITERATOR = "Iterator";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_k.cuh:35 */
    public static final String KLOADER = "KLoader";
    /** comm/ulysses_lowp.cuh:397 */
    public static final String KSUMVAMAXCOMBINEKERNEL = "KSumVAmaxCombineKernel";
    /** comm/ulysses_lowp.cuh:345 */
    public static final String KSUMVAMAXPARTIALKERNEL = "KSumVAmaxPartialKernel";
    /** trtllm/fmha/decoder_impl_common.h:42 */
    public static final String KVCACHELISTPARAMS = "KVCacheListParams";
    /** attention/sparse_mla_sm120/model/kv_cache_traits.cuh:53 */
    public static final String KVCACHETRAITS = "KVCacheTraits";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:58 */
    public static final String KVIOTRAITS = "KVIOTraits";
    /** attention/prefill.cuh:183 */
    public static final String KVREPACKSMEM = "KVRepackSmem";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:49 */
    public static final String KVROPEPREFETCH = "KVRopePrefetch";
    /** attention/prefill.cuh:148 */
    public static final String KVSCALEFACTORSMEM = "KVScaleFactorSmem";
    /** attention/prefill.cuh:196 */
    public static final String KVTOKENHEADSCALESMEM = "KVTokenHeadScaleSmem";
    /** trtllm/fmha/fmhaKernels.cuh:1622 */
    public static final String KERNELINFO = "KernelInfo";
    /** comm/pcie_ipc_all_gather.cuh:205 */
    public static final String KERNELPARAMS = "KernelParams";
    /** trtllm/fused_moe/RoutingKernel.h:141 */
    public static final String KERNELPARAMSBASE = "KernelParamsBase";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:143 */
    public static final String KERNELSHAPE = "KernelShape";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:393 */
    public static final String KERNELSHAPESM120 = "KernelShapeSm120";
    /** attention/prefill.cuh:335 */
    public static final String KERNELTRAITS = "KernelTraits";
    /** megamoe/detail/common.cuh:144 */
    public static final String KERNELTYPE = "KernelType";
    /** norm/ln_silu_headers.cuh:1399 */
    public static final String KERNEL_TRAITS = "Kernel_traits";
    /** norm/ln_silu_headers.cuh:1371 */
    public static final String KERNEL_TRAITS_BASE = "Kernel_traits_base";
    /** attention/variant_helper.cuh:37 */
    public static final String KEYTRANSFORM = "KeyTransform";
    /** colonels/fused_moe_activation.h:9 */
    public static final String KIND = "Kind";
    /** attention/qsa_sparse_paged.cuh:56 */
    public static final String KVFORMAT = "KvFormat";
    /** attention/qsa_sparse_paged.cuh:68 */
    public static final String KVTRAITS = "KvTraits";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/lse_writer.cuh:25 */
    public static final String LSEWRITER = "LSEWriter";
    /** comm/trtllm_mnnvl_allreduce.cuh:231 */
    public static final String LAMPORTBUFFERLAYOUT = "LamportBufferLayout";
    /** comm/trtllm_moe_allreduce_fusion.cuh:718 */
    public static final String LAMPORTCOMM = "LamportComm";
    /** comm/trtllm_mnnvl_allreduce.cuh:264 */
    public static final String LAMPORTFLAGS = "LamportFlags";
    /** comm/moe_alltoall_sentinel.cuh:127 */
    public static final String LANDINGLAYOUT = "LandingLayout";
    /** fused_moe/da_moe.cuh:127 */
    public static final String LAUNCH = "Launch";
    /** top_p_renorm_specialized.cuh:739 */
    public static final String LAUNCHCONFIG = "LaunchConfig";
    /** topk.cuh:3273 */
    public static final String LAUNCHFILTEREDTOPKUNIFIED = "LaunchFilteredTopKUnified";
    /** topk.cuh:3121 */
    public static final String LAUNCHFINALIZETOPKINDICES = "LaunchFinalizeTopKIndices";
    /** fused_moe/hash_topk.cuh:158 */
    public static final String LAUNCHHASHTOPK = "LaunchHashTopK";
    /** quantization.cuh:145 */
    public static final String LAUNCHPERTOKENGROUPQUANT8BITREGISTER = "LaunchPerTokenGroupQuant8BitRegister";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1800 */
    public static final String LAUNCHQTOKENKVBLOCKSPARSEMETADATAKERNEL = "LaunchQTokenKvBlockSparseMetadataKernel";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:2000 */
    public static final String LAUNCHQTOKENKVBLOCKSPARSEQ1METADATATYPED = "LaunchQTokenKvBlockSparseQ1MetadataTyped";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:2011 */
    public static final String LAUNCHQTOKENKVBLOCKSPARSETOUCHEDMETADATA = "LaunchQTokenKvBlockSparseTouchedMetadata";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1921 */
    public static final String LAUNCHQTOKENKVBLOCKSPARSETOUCHEDMETADATATYPED = "LaunchQTokenKvBlockSparseTouchedMetadataTyped";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1850 */
    public static final String LAUNCHQTOKENKVBLOCKSPARSEWIDEMETADATATYPED = "LaunchQTokenKvBlockSparseWideMetadataTyped";
    /** norm.cuh:1155 */
    public static final String LAYERNORM = "LayerNorm";
    /** norm/fused_dit_layernorm.cuh:485 */
    public static final String LAYERNORMMODETRAIT = "LayerNormModeTrait";
    /** norm.cuh:1209 */
    public static final String LAYERNORMQUANT = "LayerNormQuant";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:35 */
    public static final String LAYOUT = "Layout";
    /** gemm/fp4_gemm_epilogue_sm103.h:90 */
    public static final String LINEARCOMBINATIONF32X2 = "LinearCombinationF32x2";
    /** gemm/fp4_gemm_epilogue_sm103.h:65 */
    public static final String LINEARCOMBINATIONF32X2OPERATION = "LinearCombinationF32x2Operation";
    /** norm/ln_fwd_silu_kernel.cuh:9 */
    public static final String LNFWDSHARED = "LnFwdShared";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:732 */
    public static final String LORADEDICATEDTMA = "LoRaDedicatedTma";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:737 */
    public static final String LORADEDICATEDTMANONE = "LoRaDedicatedTmaNone";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2299 */
    public static final String LORAPIPELINE = "LoRaPipeline";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2283 */
    public static final String LORAPIPELINENONE = "LoRaPipelineNone";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:406 */
    public static final String LOADPARAMS = "LoadParams";
    /** topk.cuh:453 */
    public static final String LOADTOSHAREDORDERED = "LoadToSharedOrdered";
    /** trtllm/fused_moe/runner.h:512 */
    public static final String LOCALIZEDMOE = "LocalizedMoE";
    /** trtllm/common.h:123 */
    public static final String LOGLEVEL = "LogLevel";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:275 */
    public static final String LOGITBIASPREPROCESS = "LogitBiasPreprocess";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:652 */
    public static final String LOGITBIASSCALEDSUMPOSTPROCESS = "LogitBiasScaledSumPostprocess";
    /** sampling.cuh:740 */
    public static final String LOGITSARGMAXOP = "LogitsArgMaxOp";
    /** attention/variant_helper.cuh:52 */
    public static final String LOGITSMASK = "LogitsMask";
    /** attention/hopper/variants.cuh:103 */
    public static final String LOGITSSOFTCAP = "LogitsSoftCap";
    /** attention/variant_helper.cuh:44 */
    public static final String LOGITSTRANSFORM = "LogitsTransform";
    /** attention/mla_swa_sm90/config.cuh:44 */
    public static final String LOOKAHEADQK = "LookaheadQK";
    /** comm/rdma_moe_alltoall/config.hpp:24 */
    public static final String LOWLATENCYBUFFER = "LowLatencyBuffer";
    /** comm/rdma_moe_alltoall/config.hpp:44 */
    public static final String LOWLATENCYLAYOUT = "LowLatencyLayout";
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:184 */
    public static final String LOWPRECISIONTYPE = "LowPrecisionType";
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:186 */
    public static final String LOWPRECISIONTYPETRAITS = "LowPrecisionTypeTraits";
    /** attention/blackwell/device/sm100_mla.hpp:60 */
    public static final String MLA = "MLA";
    /** mla_kv_pack_fp8.cuh:145 */
    public static final String MLAKVPACKFP8 = "MLAKVPackFP8";
    /** attention/mla_params.cuh:24 */
    public static final String MLAPARAMS = "MLAParams";
    /** attention/scheduler.cuh:1633 */
    public static final String MLAPLAN = "MLAPlan";
    /** attention/scheduler.cuh:1565 */
    public static final String MLAPLANINFO = "MLAPlanInfo";
    /** mma.cuh:56 */
    public static final String MMAMODE = "MMAMode";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:341 */
    public static final String MMA_TRAITS = "MMA_Traits";
    /** mamba/kernel_checkpointing_ssu_common.cuh:189 */
    public static final String MMA_PROP = "MMA_prop";
    /** gemm/tgv_gemm.cuh:393 */
    public static final String MMA_WARP = "MMA_warp";
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:100 */
    public static final String MNKHASH = "MNKHash";
    /** comm/trtllm_mnnvl_allreduce.cuh:1483 */
    public static final String MNNVLTWOSHOTSTAGE = "MNNVLTwoShotStage";
    /** gemm/mxfp8_gemm_cutlass.h:57 */
    public static final String MXFP8GEMMTYPE = "MXFP8GemmType";
    /** attention/mla_swa_sm90/config.cuh:6 */
    public static final String MAILBOX = "Mailbox";
    /** mamba/launch_checkpointing_ssu.cuh:248 */
    public static final String MAINREGIME = "MainRegime";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:251 */
    public static final String MAINLOOPARGUMENTS = "MainloopArguments";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:301 */
    public static final String MAINLOOPPARAMS = "MainloopParams";
    /** attention/hopper/prefill_sm90.cuh:107 */
    public static final String MAINLOOPPIPELINE = "MainloopPipeline";
    /** gemm/cutlass_gemm_configs.h:166 */
    public static final String MAINLOOPSCHEDULETYPE = "MainloopScheduleType";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:975 */
    public static final String MAKESM120LORAOVERLAPEPILOGUE = "MakeSm120LoRaOverlapEpilogue";
    /** fused_moe/da_moe.cuh:173 */
    public static final String MAKETYPEDKERNELLAUNCH = "MakeTypedKernelLaunch";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1098 */
    public static final String MAP = "Map";
    /** attention/mask.cuh:20 */
    public static final String MASKMODE = "MaskMode";
    /** attention/hopper/attention_updater.cuh:18 */
    public static final String MAXOP = "MaxOp";
    /** topk.cuh:182 */
    public static final String MAYBEGETRADIXDETERMINISTICCOLLECTSCRATCHBUFFER = "MaybeGetRadixDeterministicCollectScratchBuffer";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:127 */
    public static final String MAYBELORASMEMSWIZZLE = "MaybeLoRaSmemSwizzle";
    /** megamoe/layout.cuh:343 */
    public static final String MEGAMOEBUFFERS = "MegaMoEBuffers";
    /** megamoe/scheduler.cuh:13 */
    public static final String MEGAMOESCHEDULER = "MegaMoEScheduler";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:123 */
    public static final String MERGE = "Merge";
    /** attention/qsa_sparse_paged.cuh:120 */
    public static final String MERGEPARAMS = "MergeParams";
    /** attention/cascade.cuh:582 */
    public static final String MERGESTATE = "MergeState";
    /** attention/cascade.cuh:614 */
    public static final String MERGESTATEINPLACE = "MergeStateInPlace";
    /** attention/cascade.cuh:89 */
    public static final String MERGESTATEINPLACEKERNEL = "MergeStateInPlaceKernel";
    /** attention/cascade.cuh:44 */
    public static final String MERGESTATEKERNEL = "MergeStateKernel";
    /** attention/cascade.cuh:647 */
    public static final String MERGESTATES = "MergeStates";
    /** attention/cascade.cuh:222 */
    public static final String MERGESTATESKERNEL = "MergeStatesKernel";
    /** attention/cascade.cuh:285 */
    public static final String MERGESTATESLARGENUMINDEXSETSKERNEL = "MergeStatesLargeNumIndexSetsKernel";
    /** attention/heap.h:30 */
    public static final String MINHEAP = "MinHeap";
    /** sampling.cuh:2025 */
    public static final String MINPSAMPLINGFROMPROB = "MinPSamplingFromProb";
    /** comm/mixed_comm_decl.cuh:299 */
    public static final String MIXEDCOMMARGS = "MixedCommArgs";
    /** comm/mixed_comm_decl.cuh:48 */
    public static final String MIXEDCOMMMODE = "MixedCommMode";
    /** comm/mixed_comm_decl.cuh:40 */
    public static final String MIXEDCOMMOP = "MixedCommOp";
    /** attention/cutlass_mla.cuh:41 */
    public static final String MLASM100 = "MlaSm100";
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:46 */
    public static final String MMABF16RESULT = "MmaBf16Result";
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:42 */
    public static final String MMAFP8RESULT = "MmaFp8Result";
    /** megamoe/detail/common.cuh:130 */
    public static final String MMAKIND = "MmaKind";
    /** attention/sparse_mla_sm120/arch/mma_sm120_nvfp4.cuh:34 */
    public static final String MMANVFP4RESULT = "MmaNvfp4Result";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:465 */
    public static final String MMAPARAMS = "MmaParams";
    /** trtllm/fused_moe/runner.h:530 */
    public static final String MOECONFIG = "MoEConfig";
    /** fused_moe/hash_topk.cuh:71 */
    public static final String MOEHASHTOPKPARAMS = "MoEHashTopKParams";
    /** trtllm/fused_moe/runner.h:349 */
    public static final String MOERUNNERARGS = "MoERunnerArgs";
    /** trtllm/fused_moe/runner.h:455 */
    public static final String MOEWORKSPACE = "MoEWorkspace";
    /** attention/sparse_mla_sm120/model/model_type.h:59 */
    public static final String MODELTYPE = "ModelType";
    /** comm/trtllm_moe_allreduce_fusion.cuh:703 */
    public static final String MOEFINALIZEALLREDUCEFUSIONPARAMS = "MoeFinalizeAllReduceFusionParams";
    /** comm/trtllm_moe_allreduce_fusion.cuh:688 */
    public static final String MOEREDUCTIONALLREDUCEFUSIONPARAMS = "MoeReductionAllReduceFusionParams";
    /** windows_builtin_compat.h:63 */
    public static final String MULOVERFLOW = "MulOverflow";
    /** trtllm/fmha/fmhaRunnerParams.h:141 */
    public static final String MULTICTASKVMODE = "MultiCtasKvMode";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:78 */
    public static final String MULTIPIPELINEMANAGER = "MultiPipelineManager";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:123 */
    public static final String NAME = "NAME";
    /** attention/hopper/quantization/kernel_traits.cuh:26 */
    public static final String NOTE = "NOTE";
    /** page.cuh:639 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVCACHE = "NVFP4QuantizeAppendPagedKVCache";
    /** page.cuh:523 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVCACHEKERNEL = "NVFP4QuantizeAppendPagedKVCacheKernel";
    /** page.cuh:674 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVCACHEWITHSLOTMAPPING = "NVFP4QuantizeAppendPagedKVCacheWithSlotMapping";
    /** page.cuh:574 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVCACHEWITHSLOTMAPPINGKERNEL = "NVFP4QuantizeAppendPagedKVCacheWithSlotMappingKernel";
    /** page.cuh:1179 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVMLACACHE = "NVFP4QuantizeAppendPagedKVMlaCache";
    /** page.cuh:1138 */
    public static final String NVFP4QUANTIZEAPPENDPAGEDKVMLACACHEKERNEL = "NVFP4QuantizeAppendPagedKVMlaCacheKernel";
    /** attention/mla_hopper.cuh:47 */
    public static final String NAMEDBARRIERS = "NamedBarriers";
    /** mamba/kernel_checkpointing_ssu_common.cuh:84 */
    public static final String NATIVEOF = "NativeOf";
    /** topk_common.cuh:45 */
    public static final String NEGINF = "NegInf";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:126 */
    public static final String NEXTPOW2 = "NextPow2";
    /** attention/blackwell/kernel/gather_tensor.hpp:42 */
    public static final String NOGATHER = "NoGather";
    /** trtllm/batched_gemm/KernelRunner.h:38 */
    public static final String NOLOADABLEKERNELERROR = "NoLoadableKernelError";
    /** attention/blackwell/collective/fmha_fusion.hpp:39 */
    public static final String NOMASK = "NoMask";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:373 */
    public static final String NOOPPOSTPROCESS = "NoOpPostprocess";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:54 */
    public static final String NOOPPREPROCESS = "NoOpPreprocess";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:522 */
    public static final String NOOPREFILL = "NoOpRefill";
    /** colonels/fused_moe_activation.h:13 */
    public static final String NOPARAMS = "NoParams";
    /** trtllm/batched_gemm/KernelRunner.h:46 */
    public static final String NOVALIDCONFIGERROR = "NoValidConfigError";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:100 */
    public static final String NUMERICROUTE = "NumericRoute";
    /** attention/qsa_sparse_paged.cuh:222 */
    public static final String NVFP4SOURCES = "Nvfp4Sources";
    /** gemm/nvfp4_svdquant_gemm_cutlass.h:39 */
    public static final String NVFP4SVDQUANTGEMMTACTIC = "Nvfp4SvdquantGemmTactic";
    /** attention/hopper/variants.cuh:156 */
    public static final String ODEQUANTIZE = "ODequantize";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:145 */
    public static final String OPEN = "OPEN";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:456 */
    public static final String OFFSET = "Offset";
    /** attention/hopper/attention_updater.cuh:167 */
    public static final String ONLINESOFTMAX = "OnlineSoftmax";
    /** sampling.cuh:168 */
    public static final String ONLINESOFTMAXTEMPSTORAGE = "OnlineSoftmaxTempStorage";
    /** attention/batch_pod.cuh:31 */
    public static final String OPERATION = "Operation";
    /** attention/blackwell/kernel/fmha_options.hpp:71 */
    public static final String OPTION = "Option";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:33 */
    public static final String ORDEREDSEQUENCEBARRIER = "OrderedSequenceBarrier";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:103 */
    public static final String ORDEREDSEQUENCEBARRIERSTART = "OrderedSequenceBarrierStart";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:179 */
    public static final String ORDEREDSEQUENCEBARRIERVARGROUPSIZE = "OrderedSequenceBarrierVarGroupSize";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:173 */
    public static final String ORDEREDSEQUENCEBARRIERVARGROUPSIZESHAREDSTORAGE = "OrderedSequenceBarrierVarGroupSizeSharedStorage";
    /** norm/fused_dit_layernorm.cuh:494 */
    public static final String OUTPUTFORMAT = "OutputFormat";
    /** attention/variant_helper.cuh:69 */
    public static final String OUTPUTTRANSFORM = "OutputTransform";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:27 */
    public static final String OUTPUTWRITER = "OutputWriter";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:2 */
    public static final String OWNERROWSCALECACHE = "OwnerRowScaleCache";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:9 */
    public static final String OWNERSCALEPLAN = "OwnerScalePlan";
    /** attention/pod.cuh:171 */
    public static final String PODWITHKVCACHETENSORDISPATCHED = "PODWithKVCacheTensorDispatched";
    /** attention/hopper/variants.cuh:148 */
    public static final String PQUANTIZE = "PQuantize";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/pv_gemm.cuh:42 */
    public static final String PVGEMMCOMPUTER = "PVGemmComputer";
    /** attention/mla_swa_sm90/config.cuh:117 */
    public static final String PVOWNERSHIP = "PVOwnership";
    /** attention/mla_swa_sm90/device/contracts.cuh:1 */
    public static final String PVROLEOPS = "PVRoleOps";
    /** attention/mla_swa_sm90/device/contracts.cuh:25 */
    public static final String PVTASK = "PVTask";
    /** quantization.cuh:265 */
    public static final String PACKBITS = "PackBits";
    /** quantization.cuh:213 */
    public static final String PACKBITSKERNEL = "PackBitsKernel";
    /** comm/pcie_ipc_all_reduce.cuh:135 */
    public static final String PACKTRAITS = "PackTraits";
    /** trtllm/common/cudaFp8Utils.h:120 */
    public static final String PACKTYPE = "PackType";
    /** fast_topk_clusters_exact.cuh:59 */
    public static final String PACKEDCACHEDDATA = "PackedCachedData";
    /** gemm/fp4_gemm_epilogue_sm103.h:23 */
    public static final String PACKEDF32X2MULTIPLIES = "PackedF32x2Multiplies";
    /** trtllm/fused_moe/RoutingKernel.h:31 */
    public static final String PACKEDSCOREIDX = "PackedScoreIdx";
    /** comm/trtllm_mnnvl_allreduce.cuh:218 */
    public static final String PACKEDT = "PackedT";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:188 */
    public static final String PACKEDVEC = "PackedVec";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:70 */
    public static final String PAGEGEOM = "PageGeom";
    /** attention/mla_swa_sm90/primitives.cuh:5 */
    public static final String PAGERANGE = "PageRange";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:42 */
    public static final String PAGEDPARAMS = "PagedParams";
    /** mamba/kernel_checkpointing_ssu_common.cuh:103 */
    public static final String PAIR = "Pair";
    /** comm/allreduce_fusion_ws2_specialized.cuh:126 */
    public static final String PARAMS = "Params";
    /** attention/mla_swa_sm90/config.cuh:7 */
    public static final String PARTIALFORM = "PartialForm";
    /** sampling.cuh:181 */
    public static final String PARTIALSOFTMAXRESULT = "PartialSoftmaxResult";
    /** attention/scheduler.cuh:73 */
    public static final String PARTITIONPAGEDKVCACHEBINARYSEARCHMINNUMPAGEPERBATCH = "PartitionPagedKVCacheBinarySearchMinNumPagePerBatch";
    /** megamoe/detail/common.cuh:151 */
    public static final String PATTERNVISITOR = "PatternVisitor";
    /** comm/moe_alltoall_sentinel.cuh:108 */
    public static final String PAYLOADFORMAT = "PayloadFormat";
    /** comm/moe_alltoall_sentinel.cuh:116 */
    public static final String PAYLOADKIND = "PayloadKind";
    /** comm/dcp_lse_reduce.cuh:87 */
    public static final String PAYLOADOFFSET = "PayloadOffset";
    /** comm/ulysses_pcie.cuh:32 */
    public static final String PEERSIGNALPOINTERS = "PeerSignalPointers";
    /** comm/pcie_ipc_all_reduce.cuh:2208 */
    public static final String PEERVIEWS = "PeerViews";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:205 */
    public static final String PEERS = "Peers";
    /** attention/mla_hopper.cuh:82 */
    public static final String PERSTAGEKV = "PerStageKV";
    /** quantization.cuh:164 */
    public static final String PERTOKENGROUPQUANT8BITREGISTER = "PerTokenGroupQuant8BitRegister";
    /** quantization.cuh:66 */
    public static final String PERTOKENGROUPQUANT8BITREGISTERKERNEL = "PerTokenGroupQuant8BitRegisterKernel";
    /** norm/ln_silu_headers.cuh:586 */
    public static final String PERSISTENTLNFWDPARAMS = "PersistentLnFwdParams";
    /** norm/ln_silu_headers.cuh:557 */
    public static final String PERSISTENTLNPARAMSBASE = "PersistentLnParamsBase";
    /** attention/persistent_template.cuh:30 */
    public static final String PERSISTENTPROFILEEVENTTYPE = "PersistentProfileEventType";
    /** attention/cascade.cuh:478 */
    public static final String PERSISTENTVARIABLELENGTHATTENTIONSUMKERNEL = "PersistentVariableLengthAttentionSumKernel";
    /** attention/cascade.cuh:376 */
    public static final String PERSISTENTVARIABLELENGTHMERGESTATESKERNEL = "PersistentVariableLengthMergeStatesKernel";
    /** attention/mla_swa_sm90/device/storage.cuh:1 */
    public static final String PHYSICALSTORAGE = "PhysicalStorage";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:103 */
    public static final String PIPELINESTORAGE = "PipelineStorage";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:14 */
    public static final String PLAN = "Plan";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:688 */
    public static final String POLICYPAIRNEEDSAUX = "PolicyPairNeedsAux";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:731 */
    public static final String POLICYPAIRSUPPORTSBLOCKPERTOKEN = "PolicyPairSupportsBlockPerToken";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1025 */
    public static final String POLICYTRAITS = "PolicyTraits";
    /** pos_enc.cuh:66 */
    public static final String POSENCODINGMODE = "PosEncodingMode";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:682 */
    public static final String POSTPROCESSNEEDSAUX = "PostprocessNeedsAux";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:695 */
    public static final String POSTPROCESSNEEDSRAWSCORES = "PostprocessNeedsRawScores";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:706 */
    public static final String POSTPROCESSSUPPORTSLANEOWNEDTOPK = "PostprocessSupportsLaneOwnedTopK";
    /** attention/blackwell/common/pow_2.hpp:40 */
    public static final String POW2 = "Pow2";
    /** cp_async.cuh:31 */
    public static final String PREFETCHMODE = "PrefetchMode";
    /** attention/scheduler.cuh:100 */
    public static final String PREFILLBINARYSEARCHKVCHUNKSIZE = "PrefillBinarySearchKVChunkSize";
    /** attention/sparse_mla_sm120/execution/attention_params.cuh:14 */
    public static final String PREFILLCOLDPARAMS = "PrefillColdParams";
    /** attention/sparse_mla_sm120/execution/prefill_result.h:8 */
    public static final String PREFILLLAUNCHRESULT = "PrefillLaunchResult";
    /** attention/scheduler.cuh:949 */
    public static final String PREFILLPLAN = "PrefillPlan";
    /** attention/scheduler.cuh:781 */
    public static final String PREFILLPLANIMPL = "PrefillPlanImpl";
    /** attention/scheduler.cuh:703 */
    public static final String PREFILLPLANINFO = "PrefillPlanInfo";
    /** attention/scheduler.cuh:1014 */
    public static final String PREFILLPLANSM90INFO = "PrefillPlanSM90Info";
    /** attention/scheduler.cuh:973 */
    public static final String PREFILLPLANWORKSPACESIZE = "PrefillPlanWorkspaceSize";
    /** attention/scheduler.cuh:1062 */
    public static final String PREFILLSM90PLAN = "PrefillSM90Plan";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:37 */
    public static final String PREFILLSECTION = "PrefillSection";
    /** attention/scheduler.cuh:555 */
    public static final String PREFILLSPLITQOKVINDPTR = "PrefillSplitQOKVIndptr";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/tile_config.cuh:47 */
    public static final String PREFILLTILECFG = "PrefillTileCfg";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/tile_config.cuh:14 */
    public static final String PREFILLTILEPRIMARY = "PrefillTilePrimary";
    /** attention/sparse_mla_sm120/model/model_type.h:72 */
    public static final String PREFILLVARIANT = "PrefillVariant";
    /** attention/qsa_sparse_paged.cuh:847 */
    public static final String PREPAREKERNEL = "PrepareKernel";
    /** comm/allreduce_fusion_ws2_specialized.cuh:258 */
    public static final String PROBE = "Probe";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:489 */
    public static final String PROBLEMSHAPE = "ProblemShape";
    /** attention/mla_swa_sm90/config.cuh:9 */
    public static final String PRODUCER = "Producer";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:28 */
    public static final String PRODUCERCONSUMERPIPELINE = "ProducerConsumerPipeline";
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:93 */
    public static final String PRODUCERWARPROLE = "ProducerWarpRole";
    /** attention/mla_hopper.cuh:35 */
    public static final String PROFILEEVENTTYPE = "ProfileEventType";
    /** attention/persistent_template.cuh:35 */
    public static final String PROFILERCLOSURE = "ProfilerClosure";
    /** profiler.cuh:61 */
    public static final String PROFILERENTRY = "ProfilerEntry";
    /** attention/mla_swa_sm90/config.cuh:8 */
    public static final String PROTOCOL = "Protocol";
    /** comm/ulysses_pcie.cuh:38 */
    public static final String PUBLISHSIGNAL = "PublishSignal";
    /** comm/pcie_ipc_all_reduce.cuh:872 */
    public static final String PUSHONESHOTPARAMDATA = "PushOneshotParamData";
    /** attention/mla_swa_sm90/device/qk_sequence.cuh:2 */
    public static final String QKEXECUTOR = "QKExecutor";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:34 */
    public static final String QKGEMMCOMPUTER = "QKGemmComputer";
    /** attention/mla_swa_sm90/config.cuh:23 */
    public static final String QKPAIR = "QKPair";
    /** norm.cuh:380 */
    public static final String QKRMSNORM = "QKRMSNorm";
    /** norm.cuh:301 */
    public static final String QKRMSNORMKERNEL = "QKRMSNormKernel";
    /** attention/mla_swa_sm90/config.cuh:33 */
    public static final String QKSEQUENCE = "QKSequence";
    /** attention/mla_swa_sm90/config.cuh:28 */
    public static final String QKSINGLE = "QKSingle";
    /** layout.cuh:28 */
    public static final String QKVLAYOUT = "QKVLayout";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_q.cuh:35 */
    public static final String QLOADER = "QLoader";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:43 */
    public static final String QROPEREGS = "QRopeRegs";
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:159 */
    public static final String QROTATION = "QRotation";
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:93 */
    public static final String QSWAPABREGS = "QSwapABRegs";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:992 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPBITSTRIDE = "QTokenKvBlockSparseBitmapBitStride";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:970 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPFIXEDSMEMBYTES = "QTokenKvBlockSparseBitmapFixedSmemBytes";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1046 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPFOOTPRINT = "QTokenKvBlockSparseBitmapFootprint";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:888 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPMINBLOCKS = "QTokenKvBlockSparseBitmapMinBlocks";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:983 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPMODELSTRIDE = "QTokenKvBlockSparseBitmapModelStride";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:894 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPSHAREDSTORAGE = "QTokenKvBlockSparseBitmapSharedStorage";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1008 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPSMEMBYTES = "QTokenKvBlockSparseBitmapSmemBytes";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1000 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPSUMMARYWORDS = "QTokenKvBlockSparseBitmapSummaryWords";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:878 */
    public static final String QTOKENKVBLOCKSPARSEBITMAPTHREADS = "QTokenKvBlockSparseBitmapThreads";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:935 */
    public static final String QTOKENKVBLOCKSPARSEENTRYBITS = "QTokenKvBlockSparseEntryBits";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:977 */
    public static final String QTOKENKVBLOCKSPARSEENTRYMAPBLOCKS = "QTokenKvBlockSparseEntryMapBlocks";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:945 */
    public static final String QTOKENKVBLOCKSPARSEENTRYMAPWORDS = "QTokenKvBlockSparseEntryMapWords";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:939 */
    public static final String QTOKENKVBLOCKSPARSEENTRYSHIFT = "QTokenKvBlockSparseEntryShift";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1101 */
    public static final String QTOKENKVBLOCKSPARSEMAPMODE = "QTokenKvBlockSparseMapMode";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:965 */
    public static final String QTOKENKVBLOCKSPARSEMAPSTRIDE = "QTokenKvBlockSparseMapStride";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:917 */
    public static final String QTOKENKVBLOCKSPARSEMAPWORDS = "QTokenKvBlockSparseMapWords";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:145 */
    public static final String QTOKENKVBLOCKSPARSEMEMBERSHIPSEGMENT = "QTokenKvBlockSparseMembershipSegment";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:155 */
    public static final String QTOKENKVBLOCKSPARSEMEMBERSHIPSEGMENTEDOR = "QTokenKvBlockSparseMembershipSegmentedOr";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:293 */
    public static final String QTOKENKVBLOCKSPARSEROUTEORDERLAUNCHBYTES = "QTokenKvBlockSparseRouteOrderLaunchBytes";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:285 */
    public static final String QTOKENKVBLOCKSPARSEROUTEORDERSMEMINTS = "QTokenKvBlockSparseRouteOrderSmemInts";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:181 */
    public static final String QTOKENKVBLOCKSPARSEROUTESTATE = "QTokenKvBlockSparseRouteState";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:39 */
    public static final String QTOKENKVBLOCKSPARSETOUCHEDMETADATAKERNELTRAITS = "QTokenKvBlockSparseTouchedMetadataKernelTraits";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:59 */
    public static final String QTOKENKVBLOCKSPARSETOUCHEDMETADATAPARAMS = "QTokenKvBlockSparseTouchedMetadataParams";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:190 */
    public static final String QTOKENKVBLOCKSPARSETOUCHEDMETADATASHAREDSTORAGE = "QTokenKvBlockSparseTouchedMetadataSharedStorage";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1820 */
    public static final String QTOKENKVBLOCKSPARSEUNIONLAUNCHSTATE = "QTokenKvBlockSparseUnionLaunchState";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1833 */
    public static final String QTOKENKVBLOCKSPARSEWIDEMETADATAMINSMEMBYTES = "QTokenKvBlockSparseWideMetadataMinSmemBytes";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:961 */
    public static final String QTOKENKVBLOCKSPARSEWORDSPERTHREAD = "QTokenKvBlockSparseWordsPerThread";
    /** attention/sparse_mla_sm120/model/model_type.h:80 */
    public static final String QKCOMPUTEMODE = "QkComputeMode";
    /** trtllm/fmha/fmhaRunnerParams.h:100 */
    public static final String QKVLAYOUT_2 = "QkvLayout";
    /** attention/sm120/nvfp4_attention_sm120/common/params.h:24 */
    public static final String QKV_PARAMS = "Qkv_params";
    /** comm/ulysses_lowp.cuh:550 */
    public static final String QUANTINT8GROUPSCALEPACKKERNEL = "QuantInt8GroupScalePackKernel";
    /** comm/trtllm_mnnvl_allreduce.cuh:43 */
    public static final String QUANTTYPE = "QuantType";
    /** norm.cuh:37 */
    public static final String QUANTTYPESTATICVALS = "QuantTypeStaticVals";
    /** comm/ulysses_lowp.cuh:213 */
    public static final String QUANTVFP8WITHSCALEKERNEL = "QuantVFP8WithScaleKernel";
    /** comm/ulysses_lowp.cuh:271 */
    public static final String QUANTVFP8WITHSCALEPACKKERNEL = "QuantVFP8WithScalePackKernel";
    /** fp4_layout.cuh:20 */
    public static final String QUANTIZATIONSFLAYOUT = "QuantizationSFLayout";
    /** quantization.cuh:35 */
    public static final String QUANTIZE8BIT = "Quantize8Bit";
    /** experimental/resserve/grouped_q.cuh:22 */
    public static final String QUANTIZEGROUPEDQ = "QuantizeGroupedQ";
    /** trtllm/common/cudaFp8Utils.h:38 */
    public static final String QUANTIZEMODE = "QuantizeMode";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:122 */
    public static final String QUERYPOSITION = "QueryPosition";
    /** attention/variant_helper.cuh:31 */
    public static final String QUERYTRANSFORM = "QueryTransform";
    /** norm.cuh:144 */
    public static final String RMSNORM = "RMSNorm";
    /** norm.cuh:63 */
    public static final String RMSNORMKERNEL = "RMSNormKernel";
    /** norm.cuh:267 */
    public static final String RMSNORMQUANT = "RMSNormQuant";
    /** norm.cuh:179 */
    public static final String RMSNORMQUANTKERNEL = "RMSNormQuantKernel";
    /** topk.cuh:753 */
    public static final String RADIXCOLLECTINDICES = "RadixCollectIndices";
    /** topk.cuh:869 */
    public static final String RADIXCOLLECTINDICESDETERMINISTIC = "RadixCollectIndicesDeterministic";
    /** topk.cuh:177 */
    public static final String RADIXDETERMINISTICCOLLECTSCRATCH = "RadixDeterministicCollectScratch";
    /** topk.cuh:231 */
    public static final String RADIXGROUPRESETSTATELASTCTA = "RadixGroupResetStateLastCTA";
    /** topk.cuh:157 */
    public static final String RADIXROWSTATE = "RadixRowState";
    /** topk.cuh:503 */
    public static final String RADIXSELECTFROMSHAREDMEMORY = "RadixSelectFromSharedMemory";
    /** topk.cuh:416 */
    public static final String RADIXSUFFIXSUM = "RadixSuffixSum";
    /** topk.cuh:1531 */
    public static final String RADIXTOPKMASKLOGITSMULTICTA = "RadixTopKMaskLogitsMultiCTA";
    /** topk.cuh:999 */
    public static final String RADIXTOPKMODE = "RadixTopKMode";
    /** topk.cuh:2211 */
    public static final String RADIXTOPKMULTICTA = "RadixTopKMultiCTA";
    /** topk.cuh:1968 */
    public static final String RADIXTOPKPAGETABLETRANSFORMMULTICTA = "RadixTopKPageTableTransformMultiCTA";
    /** topk.cuh:2106 */
    public static final String RADIXTOPKRAGGEDTRANSFORMMULTICTA = "RadixTopKRaggedTransformMultiCTA";
    /** topk.cuh:1881 */
    public static final String RADIXTOPKRENORMPROBMULTICTA = "RadixTopKRenormProbMultiCTA";
    /** topk_common.cuh:21 */
    public static final String RADIXTOPKTRAITS = "RadixTopKTraits";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:442 */
    public static final String RASTERORDERSM120 = "RasterOrderSm120";
    /** attention/mla_swa_sm90/config.cuh:5 */
    public static final String REDUCE = "Reduce";
    /** megamoe/detail/common.cuh:295 */
    public static final String REDUCEAND = "ReduceAnd";
    /** megamoe/detail/common.cuh:287 */
    public static final String REDUCEMAX = "ReduceMax";
    /** megamoe/detail/common.cuh:291 */
    public static final String REDUCEMIN = "ReduceMin";
    /** megamoe/detail/common.cuh:299 */
    public static final String REDUCEOR = "ReduceOr";
    /** attention/mla_swa_sm90/config.cuh:61 */
    public static final String REDUCEPOLICY = "ReducePolicy";
    /** megamoe/detail/common.cuh:283 */
    public static final String REDUCESUM = "ReduceSum";
    /** attention/mla_swa_sm90/config.cuh:11 */
    public static final String REDUCESYNC = "ReduceSync";
    /** topk.cuh:1006 */
    public static final String REDUCEVECSIZEFORPOINTERALIGNMENT = "ReduceVecSizeForPointerAlignment";
    /** comm/trtllm_allreduce.cuh:598 */
    public static final String REDUCER = "Reducer";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:268 */
    public static final String RELEASEPDLDEPENDENTS = "ReleasePdlDependents";
    /** colonels/fused_moe_activation.h:15 */
    public static final String RELUCLAMPPARAMS = "ReluClampParams";
    /** sampling.cuh:2097 */
    public static final String RENORMTEMPSTORAGE = "RenormTempStorage";
    /** windows_builtin_compat.h:31 */
    public static final String REQUIRESAMEINTEGERTYPE = "RequireSameIntegerType";
    /** trtllm/fused_moe/RoutingKernel.cuh:55 */
    public static final String RESERVEDSMSFOROVERLAPPINGCONFIG = "ReservedSMsForOverlappingConfig";
    /** attention/blackwell/collective/fmha_fusion.hpp:65 */
    public static final String RESIDUALMASK = "ResidualMask";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:467 */
    public static final String RESOLVEFRAGMENT = "ResolveFragment";
    /** gemm/bmm_fp8.cuh:202 */
    public static final String RESOLVEDALGO = "ResolvedAlgo";
    /** gemm/bmm_fp8.cuh:253 */
    public static final String RESOLVEDALGOCACHE = "ResolvedAlgoCache";
    /** fused_moe/bf16_moe_decode_sm103.cuh:344 */
    public static final String RING = "Ring";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:23 */
    public static final String ROLE = "Role";
    /** attention/mla_swa_sm90/config.cuh:18 */
    public static final String ROLEPOLICY = "RolePolicy";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:72 */
    public static final String ROLESYNC = "RoleSync";
    /** pos_enc.cuh:1251 */
    public static final String ROPEGRIDSPLIT = "RopeGridSplit";
    /** pos_enc.cuh:1340 */
    public static final String ROPEHEADSPLIT = "RopeHeadSplit";
    /** pos_enc.cuh:1303 */
    public static final String ROPELAUNCHOVERRIDE = "RopeLaunchOverride";
    /** pos_enc.cuh:1374 */
    public static final String ROPEQUANTIZE = "RopeQuantize";
    /** pos_enc.cuh:1503 */
    public static final String ROPEQUANTIZEAPPENDPAGEDKVCACHE = "RopeQuantizeAppendPagedKVCache";
    /** pos_enc.cuh:976 */
    public static final String ROPEQUANTIZEAPPENDPAGEDKVCACHEKERNEL = "RopeQuantizeAppendPagedKVCacheKernel";
    /** pos_enc.cuh:37 */
    public static final String ROPEQUANTIZEAPPENDPAGEDKVCACHEPARAMS = "RopeQuantizeAppendPagedKVCacheParams";
    /** pos_enc.cuh:1586 */
    public static final String ROPEQUANTIZEAPPENDPAGEDMLACACHE = "RopeQuantizeAppendPagedMLACache";
    /** pos_enc.cuh:527 */
    public static final String ROPEQUANTIZEKERNEL = "RopeQuantizeKernel";
    /** pos_enc.cuh:1275 */
    public static final String ROPERESIDENTCTAS = "RopeResidentCtas";
    /** pos_enc.cuh:1244 */
    public static final String ROPESPLITCOST = "RopeSplitCost";
    /** pos_enc.cuh:1315 */
    public static final String ROPEUSETWOHEADSPERSTEP = "RopeUseTwoHeadsPerStep";
    /** pos_enc.cuh:298 */
    public static final String ROPEVECTORPATHISWRONG = "RopeVectorPathIsWrong";
    /** pos_enc.cuh:301 */
    public static final String ROPEVECTORSALIGNED = "RopeVectorsAligned";
    /** comm/moe_alltoall_sentinel.cuh:119 */
    public static final String ROUNDSTATEWORD = "RoundStateWord";
    /** quantization.cuh:52 */
    public static final String ROUNDUPTOPOWEROFTWO = "RoundUpToPowerOfTwo";
    /** trtllm/fused_moe/runner.h:43 */
    public static final String ROUTINGMETHODTYPE = "RoutingMethodType";
    /** trtllm/fused_moe/RoutingKernel.h:405 */
    public static final String ROUTINGPOSTPROCESSTYPE = "RoutingPostprocessType";
    /** trtllm/fused_moe/RoutingKernel.h:397 */
    public static final String ROUTINGPREPROCESSTYPE = "RoutingPreprocessType";
    /** attention/mla_swa_sm90/config.cuh:133 */
    public static final String ROWOWNERSHIP = "RowOwnership";
    /** attention/persistent.cuh:182 */
    public static final String RUN = "Run";
    /** gemm/gemm_groupwise_sm120.cuh:71 */
    public static final String RUNGROUPWISEGEMMOPERATOR = "RunGroupwiseGemmOperator";
    /** trtllm/fused_moe/runner.h:35 */
    public static final String RUNNER = "Runner";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:154 */
    public static final String RUNTIMETACTIC = "RuntimeTactic";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:443 */
    public static final String RUNTIMETACTICSM120 = "RuntimeTacticSm120";
    /** megamoe/detail/ptx.cuh:110 */
    public static final String SM100_U8X4_STSM_T = "SM100_U8x4_STSM_T";
    /** megamoe/detail/ptx.cuh:121 */
    public static final String SM100_U8X8_STSM_T = "SM100_U8x8_STSM_T";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:87 */
    public static final String SM120_16X32X64_TN_VS_NVFP4 = "SM120_16x32x64_TN_VS_NVFP4";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:223 */
    public static final String SM120_16X64X64_TN_VS_NVFP4 = "SM120_16x64x64_TN_VS_NVFP4";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_copy.cuh:11 */
    public static final String SM120_BULK_COPY_G2S = "SM120_BULK_COPY_G2S";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/copy_atom.cuh:29 */
    public static final String SM120_U8X16_LDSM_T_RAW = "SM120_U8x16_LDSM_T_RAW";
    /** megamoe/detail/ptx.cuh:68 */
    public static final String SM90_U32X2_LDSM_N = "SM90_U32x2_LDSM_N";
    /** megamoe/detail/ptx.cuh:84 */
    public static final String SM90_U32X2_STSM_N = "SM90_U32x2_STSM_N";
    /** megamoe/detail/ptx.cuh:75 */
    public static final String SM90_U32X4_LDSM_N = "SM90_U32x4_LDSM_N";
    /** megamoe/detail/ptx.cuh:96 */
    public static final String SM90_U32X4_STSM_T = "SM90_U32x4_STSM_T";
    /** gemm/fp8_gemm_template_sm100.h:48 */
    public static final String SMTYPEADAPTER = "SMTypeAdapter";
    /** gemm/fp4_gemm_template_sm103.h:51 */
    public static final String SMTYPEADAPTER_SM103 = "SMTypeAdapter_sm103";
    /** mamba/selective_state_update.cuh:26 */
    public static final String SSUALGORITHM = "SSUAlgorithm";
    /** mamba/selective_state_update.cuh:33 */
    public static final String SSUALGORITHMTOSTRING = "SSUAlgorithmToString";
    /** fused_moe/bf16_moe_decode_sm103.cuh:88 */
    public static final String SSTATIC = "SStatic";
    /** trtllm/common/sageQuant.h:25 */
    public static final String SAGEQUANTPARAMS = "SageQuantParams";
    /** sampling.cuh:1892 */
    public static final String SAMPLINGFROMLOGITS = "SamplingFromLogits";
    /** sampling.cuh:1919 */
    public static final String SAMPLINGFROMPROB = "SamplingFromProb";
    /** sampling.cuh:145 */
    public static final String SAMPLINGTEMPSTORAGE = "SamplingTempStorage";
    /** gemm/fp8_gemm_template_sm100.h:74 */
    public static final String SCALARBROADCASTAFTERPDLWAIT = "ScalarBroadcastAfterPdlWait";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:81 */
    public static final String SCALECONVERT = "ScaleConvert";
    /** attention/sparse_mla_sm120/model/model_type.h:73 */
    public static final String SCALEFORMAT = "ScaleFormat";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:21 */
    public static final String SCALEMODE = "ScaleMode";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:33 */
    public static final String SCALESPEC = "ScaleSpec";
    /** megamoe/mxfp4_dequant.cuh:46 */
    public static final String SCALEDLUT = "ScaledLut";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:529 */
    public static final String SCALEDSIGMOIDPOSTPROCESSBASE = "ScaledSigmoidPostprocessBase";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:648 */
    public static final String SCALEDSUMNORMALIZEPOSTPROCESS = "ScaledSumNormalizePostprocess";
    /** attention/mla_swa_sm90/config.cuh:48 */
    public static final String SCHEDULEPOLICY = "SchedulePolicy";
    /** comm/pcie_ipc_all_reduce.cuh:129 */
    public static final String SCRATCHREGION = "ScratchRegion";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh:244 */
    public static final String SECTION = "Section";
    /** quantization.cuh:277 */
    public static final String SEGMENTPACKBITS = "SegmentPackBits";
    /** quantization.cuh:239 */
    public static final String SEGMENTPACKBITSKERNEL = "SegmentPackBitsKernel";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:1052 */
    public static final String SELECTQTOKENKVBLOCKSPARSEBITMAPFOOTPRINT = "SelectQTokenKvBlockSparseBitmapFootprint";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:139 */
    public static final String SELECTEDBLOCKBOUND = "SelectedBlockBound";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:16 */
    public static final String SELECTIVESLOTPHASES = "SelectiveSlotPhases";
    /** mamba/selective_state_update.cuh:91 */
    public static final String SELECTIVESTATEMTPPARAMS = "SelectiveStateMTPParams";
    /** mamba/selective_state_update.cuh:50 */
    public static final String SELECTIVESTATEUPDATEPARAMS = "SelectiveStateUpdateParams";
    /** mamba/seq_chunk_cumsum.cuh:62 */
    public static final String SEQCHUNKCUMSUMKERNEL = "SeqChunkCumsumKernel";
    /** mamba/seq_chunk_cumsum.cuh:89 */
    public static final String SEQCHUNKCUMSUMKERNELMULTIBLOCK = "SeqChunkCumsumKernelMultiBlock";
    /** mamba/seq_chunk_cumsum.cuh:193 */
    public static final String SEQCHUNKCUMSUMLAUNCHER = "SeqChunkCumsumLauncher";
    /** fused_moe/da_moe.cuh:181 */
    public static final String SETCAPTUREDEPENDENCIES = "SetCaptureDependencies";
    /** attention/mla_swa_sm90/config.cuh:12 */
    public static final String SHAPEPOLICY = "ShapePolicy";
    /** cp_async.cuh:26 */
    public static final String SHAREDMEMFILLMODE = "SharedMemFillMode";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:42 */
    public static final String SHAREDSTORAGE = "SharedStorage";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:582 */
    public static final String SHAREDSTORAGEBYTEEXACT = "SharedStorageByteExact";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:597 */
    public static final String SHAREDSTORAGEDEDICATEDTMA = "SharedStorageDedicatedTma";
    /** mamba/kernel_selective_state_update_stp.cuh:804 */
    public static final String SHAREDSTORAGEHORIZONTAL = "SharedStorageHorizontal";
    /** attention/prefill.cuh:226 */
    public static final String SHAREDSTORAGEQKVO = "SharedStorageQKVO";
    /** attention/hopper/quantization/kernel_traits.cuh:29 */
    public static final String SHAREDSTORAGEQKVOVT = "SharedStorageQKVOVt";
    /** attention/sm120/nvfp4_attention_sm120/kernel/traits.h:34 */
    public static final String SHAREDSTORAGEQKVOWITHSF = "SharedStorageQKVOwithSF";
    /** mamba/kernel_selective_state_update_stp.cuh:60 */
    public static final String SHAREDSTORAGESIMPLE = "SharedStorageSimple";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:84 */
    public static final String SHAREDSTORAGEVERTICAL = "SharedStorageVertical";
    /** attention/prefill.cuh:330 */
    public static final String SHAREDSTORAGEWITHROPEFREQ = "SharedStorageWithRopeFreq";
    /** topk.cuh:3445 */
    public static final String SHOULDUSEFILTEREDTOPK = "ShouldUseFilteredTopK";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:216 */
    public static final String SIGMOIDBIASPREPROCESS = "SigmoidBiasPreprocess";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:483 */
    public static final String SIGMOIDPOSTPROCESS = "SigmoidPostprocess";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:171 */
    public static final String SIGMOIDPREPROCESS = "SigmoidPreprocess";
    /** comm/vllm_custom_all_reduce.cuh:52 */
    public static final String SIGNAL = "Signal";
    /** comm/dcp_lse_reduce.cuh:83 */
    public static final String SIGNALREGIONBYTES = "SignalRegionBytes";
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:69 */
    public static final String SIMPLESTORAGE = "SimpleStorage";
    /** attention/default_decode_params.cuh:27 */
    public static final String SINGLEDECODEPARAMS = "SingleDecodeParams";
    /** attention/decode.cuh:674 */
    public static final String SINGLEDECODEWITHKVCACHEDISPATCHED = "SingleDecodeWithKVCacheDispatched";
    /** attention/decode.cuh:218 */
    public static final String SINGLEDECODEWITHKVCACHEKERNEL = "SingleDecodeWithKVCacheKernel";
    /** attention/hopper/quantization/prefill_sm90.cuh:390 */
    public static final String SINGLEFP8PREFILLWITHKVCACHEDISPATCHED = "SingleFP8PrefillWithKVCacheDispatched";
    /** attention/hopper/quantization/prefill_sm90.cuh:251 */
    public static final String SINGLEFP8PREFILLWITHKVCACHEKERNELTRAITSDISPATCHED = "SingleFP8PrefillWithKVCacheKernelTraitsDispatched";
    /** attention/default_prefill_params.cuh:27 */
    public static final String SINGLEPREFILLPARAMS = "SinglePrefillParams";
    /** attention/prefill.cuh:2634 */
    public static final String SINGLEPREFILLWITHKVCACHEDEVICE = "SinglePrefillWithKVCacheDevice";
    /** attention/prefill.cuh:3100 */
    public static final String SINGLEPREFILLWITHKVCACHEDISPATCHED = "SinglePrefillWithKVCacheDispatched";
    /** attention/hopper/prefill_sm90.cuh:291 */
    public static final String SINGLEPREFILLWITHKVCACHEKERNELTRAITSDISPATCHED = "SinglePrefillWithKVCacheKernelTraitsDispatched";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:26 */
    public static final String SINGLETILESCHEDULER = "SingleTileScheduler";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:33 */
    public static final String SLOTRELEASE = "SlotRelease";
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:47 */
    public static final String SM100FMHACTXKERNELWARPSPECIALIZEDSCHEDULE = "Sm100FmhaCtxKernelWarpspecializedSchedule";
    /** attention/blackwell/collective/sm100_fmha_fwd_epilogue_tma_warpspecialized.hpp:40 */
    public static final String SM100FMHAFWDEPILOGUETMAWARPSPECIALIZED = "Sm100FmhaFwdEpilogueTmaWarpspecialized";
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:75 */
    public static final String SM100FMHAFWDKERNELTMAWARPSPECIALIZED = "Sm100FmhaFwdKernelTmaWarpspecialized";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:54 */
    public static final String SM100FMHAFWDMAINLOOPTMAWARPSPECIALIZED = "Sm100FmhaFwdMainloopTmaWarpspecialized";
    /** attention/blackwell/collective/sm100_fmha_gen_epilogue_warpspecialized.hpp:37 */
    public static final String SM100FMHAGENEPILOGUEWARPSPECIALIZED = "Sm100FmhaGenEpilogueWarpspecialized";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:71 */
    public static final String SM100FMHAGENKERNELWARPSPECIALIZED = "Sm100FmhaGenKernelWarpspecialized";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:46 */
    public static final String SM100FMHAGENKERNELWARPSPECIALIZEDSCHEDULE = "Sm100FmhaGenKernelWarpspecializedSchedule";
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:55 */
    public static final String SM100FMHAGENMAINLOOPWARPSPECIALIZED = "Sm100FmhaGenMainloopWarpspecialized";
    /** attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:44 */
    public static final String SM100FMHALOADCPASYNCWARPSPECIALIZED = "Sm100FmhaLoadCpAsyncWarpspecialized";
    /** attention/blackwell/collective/sm100_fmha_load_tma_warpspecialized.hpp:45 */
    public static final String SM100FMHALOADTMAWARPSPECIALIZED = "Sm100FmhaLoadTmaWarpspecialized";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:49 */
    public static final String SM100FMHAMLAKERNELTMAWARPSPECIALIZED = "Sm100FmhaMlaKernelTmaWarpspecialized";
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:41 */
    public static final String SM100FMHAMLAREDUCTIONKERNEL = "Sm100FmhaMlaReductionKernel";
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:41 */
    public static final String SM100MLAINDIVIDUALTILESCHEDULER = "Sm100MlaIndividualTileScheduler";
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:81 */
    public static final String SM100MLAPERSISTENTTILESCHEDULER = "Sm100MlaPersistentTileScheduler";
    /** gemm/cutlass_gemm_configs.h:469 */
    public static final String SM100TILECLUSTER = "Sm100TileCluster";
    /** gemm/fp4_gemm_template_sm103.h:155 */
    public static final String SM103ONLY = "Sm103Only";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:60 */
    public static final String SM103STORE256TYPEADAPTER = "Sm103Store256TypeAdapter";
    /** gemm/mxfp8_gemm_template_sm100.h:149 */
    public static final String SM10X11XONLY = "Sm10x11xOnly";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:78 */
    public static final String SM120LORANOOPHOOK = "Sm120LoRaNoopHook";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:110 */
    public static final String SM120LORAOVERLAPEPILOGUE = "Sm120LoRaOverlapEpilogue";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:144 */
    public static final String SM120LORAPATH = "Sm120LoRaPath";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:87 */
    public static final String SM120LORASUBTILEHOOK = "Sm120LoRaSubtileHook";
    /** gemm/mxfp8_gemm_template_sm120.h:125 */
    public static final String SM12XONLY = "Sm12xOnly";
    /** comm/allreduce_fusion_ws2_specialized.cuh:405 */
    public static final String SMEM = "Smem";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:44 */
    public static final String SMEMLAYOUT = "SmemLayout";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:119 */
    public static final String SMEMLAYOUTMG = "SmemLayoutMG";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:260 */
    public static final String SMEMLAYOUTSWAPAB = "SmemLayoutSwapAB";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:322 */
    public static final String SMEMPTRS = "SmemPtrs";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:174 */
    public static final String SMEMPTRSMG = "SmemPtrsMG";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:297 */
    public static final String SMEMPTRSSWAPAB = "SmemPtrsSwapAB";
    /** mamba/kernel_checkpointing_ssu_common.cuh:233 */
    public static final String SMEMSWIZZLE = "SmemSwizzle";
    /** attention/hopper/quantization/kernel_traits.cuh:97 */
    public static final String SMEMTRANSPOSEFP8_64X64 = "SmemTransposeFP8_64x64";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:46 */
    public static final String SOFTMAXFUSED = "SoftmaxFused";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:401 */
    public static final String SOFTMAXPOSTPROCESS = "SoftmaxPostprocess";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:93 */
    public static final String SOFTMAXPREPROCESS = "SoftmaxPreprocess";
    /** attention/mla_swa_sm90/device/contracts.cuh:4 */
    public static final String SOFTMAXROWSTATE = "SoftmaxRowState";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:198 */
    public static final String SORT = "Sort";
    /** topk.cuh:3015 */
    public static final String SORTTOPKBYINDEXBLOCKRADIXSORT = "SortTopKByIndexBlockRadixSort";
    /** attention/hopper/sparse_mainloop.cuh:35 */
    public static final String SPARSECOLLECTIVEMAINLOOP = "SparseCollectiveMainloop";
    /** attention/sparse_mla_sm120/compute/mega.cuh:13 */
    public static final String SPARSEMLAMEGAPARAMS = "SparseMlaMegaParams";
    /** attention/qsa_sparse_paged.cuh:863 */
    public static final String SPARSEPAGEDATTENTION = "SparsePagedAttention";
    /** comm/allreduce_fusion_ws2_specialized.cuh:207 */
    public static final String SPINDEADLINE = "SpinDeadline";
    /** comm/pcie_ipc_all_reduce.cuh:234 */
    public static final String SPINGUARD = "SpinGuard";
    /** gemm/cutlass_gemm_configs.h:77 */
    public static final String SPLITKSTYLE = "SplitKStyle";
    /** attention/mla_swa_sm90/device/contracts.cuh:8 */
    public static final String SPLITOUTPUTTRAITS = "SplitOutputTraits";
    /** sampling.cuh:1697 */
    public static final String SPLITROWREJECTIONSAMPLINGFROMPROB = "SplitRowRejectionSamplingFromProb";
    /** sampling.cuh:1370 */
    public static final String SPLITROWSAMPLINGMODE = "SplitRowSamplingMode";
    /** sampling.cuh:1375 */
    public static final String SPLITROWSAMPLINGTEMPSTORAGE = "SplitRowSamplingTempStorage";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:627 */
    public static final String SPLITKMAILBOX = "SplitkMailbox";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:135 */
    public static final String STMATRIXTRANSB8TILE = "StMatrixTransB8Tile";
    /** topk.cuh:3235 */
    public static final String STABLESORTTOPKBYVALUE = "StableSortTopKByValue";
    /** attention/mla.cuh:32 */
    public static final String STANDARDATTENTION = "StandardAttention";
    /** attention/hopper/variants.cuh:127 */
    public static final String STANDARDFP8ATTENTION = "StandardFP8Attention";
    /** attention/persistent.cuh:517 */
    public static final String STATEREDUCTIONKERNELTRAITS = "StateReductionKernelTraits";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:73 */
    public static final String STATICPERSISTENTTILESCHEDULER = "StaticPersistentTileScheduler";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:201 */
    public static final String STATICPERSISTENTTILESCHEDULEROLD = "StaticPersistentTileSchedulerOld";
    /** norm/ln_silu_headers.cuh:986 */
    public static final String STATS = "Stats";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:22 */
    public static final String STOREHANDOFF = "StoreHandoff";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:487 */
    public static final String STOREPAGEMETADATA = "StorePageMetadata";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:574 */
    public static final String STOREQUERYMAJORMEMBERSHIPS = "StoreQueryMajorMemberships";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:176 */
    public static final String STREAMINGNVFP4SMEM = "StreamingNVFP4Smem";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:964 */
    public static final String STRIDED_ = "StrideD_";
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:49 */
    public static final String STRIDEO_ = "StrideO_";
    /** attention/blackwell/collective/sm100_fmha_gen_mainloop_warpspecialized.hpp:48 */
    public static final String STRIDEQ_ = "StrideQ_";
    /** attention/blackwell/kernel/gather_tensor.hpp:64 */
    public static final String STRIDEDGATHER = "StridedGather";
    /** windows_builtin_compat.h:50 */
    public static final String SUBOVERFLOW = "SubOverflow";
    /** norm/ln_silu_headers.cuh:389 */
    public static final String SUM = "Sum";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:437 */
    public static final String SUMNORMALIZEPOSTPROCESS = "SumNormalizePostprocess";
    /** attention/hopper/attention_updater.cuh:29 */
    public static final String SUMOP = "SumOp";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:76 */
    public static final String SVDQUANTGEMMCONFIG = "SvdquantGemmConfig";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:103 */
    public static final String SVDQUANTGEMMCONFIGSM120 = "SvdquantGemmConfigSm120";
    /** permuted_smem.cuh:29 */
    public static final String SWIZZLEMODE = "SwizzleMode";
    /** megamoe/sym_buffer.cuh:8 */
    public static final String SYMBUFFER = "SymBuffer";
    /** comm/trtllm_allreduce_fusion.cuh:1090 */
    public static final String SYNCCOMM = "SyncComm";
    /** megamoe/detail/mma_sm90.cuh:193 */
    public static final String TF32MMARS = "TF32MMARS";
    /** megamoe/detail/mma_sm90.cuh:213 */
    public static final String TF32MMASELECTOR = "TF32MMASelector";
    /** gemm/tgv_gemm_configs.h:57 */
    public static final String TGVGEMMCONFIG = "TGVGemmConfig";
    /** gemm/tgv_gemm_configs.h:30 */
    public static final String TGVGEMMCONFIGSM100 = "TGVGemmConfigSM100";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:52 */
    public static final String TMALOADER = "TMALoader";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:74 */
    public static final String TMASTORER = "TMAStorer";
    /** attention/blackwell/kernel/fmha_options.hpp:52 */
    public static final String TAG = "Tag";
    /** attention/mla_swa_sm90/device/pv.cuh:79 */
    public static final String TASK = "Task";
    /** megamoe/scheduler.cuh:299 */
    public static final String TASKINFO = "TaskInfo";
    /** attention/mla_swa_sm90/device/wgmma.cuh:3 */
    public static final String TENSORB = "TensorB";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1179 */
    public static final String TENSORL1 = "TensorL1";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:229 */
    public static final String TENSORSTORAGE = "TensorStorage";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:53 */
    public static final String THREADSHAPE = "ThreadShape";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:988 */
    public static final String TIER = "Tier";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:994 */
    public static final String TIERLIST = "TierList";
    /** trtllm/fmha/fmhaRunnerParams.h:132 */
    public static final String TILESCHEDULER = "TileScheduler";
    /** gemm/cutlass_gemm_configs.h:193 */
    public static final String TILESHAPE = "TileShape";
    /** attention/blackwell/fmha_cutlass_sm100.cuh:165 */
    public static final String TILESHAPEPV = "TileShapePV";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:48 */
    public static final String TILESHAPEPV_ = "TileShapePV_";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:116 */
    public static final String TILEDMMATRAITS = "TiledMmaTraits";
    /** trtllm/fmha/fmhaKernels.cuh:1632 */
    public static final String TLLMFMHAKERNELFACTORY = "TllmFmhaKernelFactory";
    /** trtllm/fmha/fmhaKernels.cuh:81 */
    public static final String TLLMGENFMHAKERNEL = "TllmGenFmhaKernel";
    /** trtllm/fmha/fmhaRunner.cuh:24 */
    public static final String TLLMGENFMHARUNNER = "TllmGenFmhaRunner";
    /** trtllm/fmha/fmhaRunnerParams.h:195 */
    public static final String TLLMGENFMHARUNNERPARAMS = "TllmGenFmhaRunnerParams";
    /** trtllm/fmha/fmhaRunnerParams.h:451 */
    public static final String TLLMGENSELECTKERNELPARAMS = "TllmGenSelectKernelParams";
    /** gemm/tgv_gemm.cuh:878 */
    public static final String TMAATOMA = "TmaAtomA";
    /** attention/mla_swa_sm90/kernel.cuh:21 */
    public static final String TMAPARAMS = "TmaParams";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:211 */
    public static final String TMEMALLOCATION = "TmemAllocation";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:399 */
    public static final String TMEMSTORAGE = "TmemStorage";
    /** topk.cuh:2331 */
    public static final String TOCOARSEKEY = "ToCoarseKey";
    /** topk.cuh:2338 */
    public static final String TOORDERED = "ToOrdered";
    /** megamoe/layout.cuh:84 */
    public static final String TOKENSRCMETADATA = "TokenSrcMetadata";
    /** trtllm/common/reduceKernelUtils.cuh:297 */
    public static final String TOPK = "TopK";
    /** topk.cuh:3424 */
    public static final String TOPKALGOOVERRIDE = "TopKAlgoOverride";
    /** topk.cuh:3576 */
    public static final String TOPKDISPATCH = "TopKDispatch";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:738 */
    public static final String TOPKEXPERTSELECT = "TopKExpertSelect";
    /** topk.cuh:3501 */
    public static final String TOPKPAGETABLETRANSFORMDISPATCH = "TopKPageTableTransformDispatch";
    /** topk.cuh:3542 */
    public static final String TOPKRAGGEDTRANSFORMDISPATCH = "TopKRaggedTransformDispatch";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:38 */
    public static final String TOPKREDTYPE = "TopKRedType";
    /** sampling.cuh:1946 */
    public static final String TOPKSAMPLINGFROMPROB = "TopKSamplingFromProb";
    /** topk.cuh:35 */
    public static final String TOPKTIEBREAK = "TopKTieBreak";
    /** sampling.cuh:2055 */
    public static final String TOPKTOPPSAMPLINGFROMPROB = "TopKTopPSamplingFromProb";
    /** trtllm/common/reduceKernelUtils.cuh:347 */
    public static final String TOPK_2 = "TopK_2";
    /** sampling.cuh:2297 */
    public static final String TOPPRENORMPROB = "TopPRenormProb";
    /** sampling.cuh:1985 */
    public static final String TOPPSAMPLINGFROMPROB = "TopPSamplingFromProb";
    /** fast_topk_clusters_exact.cuh:64 */
    public static final String TOPKRESULTS = "TopkResults";
    /** attention/mla_swa_sm90/device/traits.cuh:1 */
    public static final String TRAITS = "Traits";
    /** attention/hopper/quantization/kernel_traits.cuh:53 */
    public static final String TRANPOSETRAITS_64X64 = "TranposeTraits_64x64";
    /** mamba/kernel_checkpointing_ssu_common.cuh:581 */
    public static final String TREESCANPLAN = "TreeScanPlan";
    /** trtllm/fmha/fmhaRunnerParams.h:30 */
    public static final String TRTLLMGENATTENTIONMASKTYPE = "TrtllmGenAttentionMaskType";
    /** trtllm/batched_gemm/KernelRunner.h:139 */
    public static final String TRTLLMGENBATCHEDGEMMPARTITION = "TrtllmGenBatchedGemmPartition";
    /** trtllm/batched_gemm/KernelRunner.h:147 */
    public static final String TRTLLMGENBATCHEDGEMMRUNNER = "TrtllmGenBatchedGemmRunner";
    /** trtllm/batched_gemm/KernelRunner.h:108 */
    public static final String TRTLLMGENBATCHEDGEMMRUNNEROPTIONS = "TrtllmGenBatchedGemmRunnerOptions";
    /** trtllm/fmha/fmhaRunnerParams.h:155 */
    public static final String TRTLLMGENSPARSEMLATYPE = "TrtllmGenSparseMlaType";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:10 */
    public static final String TWOSLOTCURSOR = "TwoSlotCursor";
    /** attention/scheduler.cuh:1295 */
    public static final String TWOSTAGEHOLISTICPLAN = "TwoStageHolisticPlan";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:76 */
    public static final String TYPECMP = "TypeCmp";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:55 */
    public static final String TYPECONVERTER = "TypeConverter";
    /** trtllm/common.h:246 */
    public static final String TYPETODATATYPE = "TypeToDataType";
    /** norm/ln_silu_headers.cuh:196 */
    public static final String TYPETOVEC2 = "TypeToVec2";
    /** fused_moe/da_moe.cuh:114 */
    public static final String TYPEDKERNELLAUNCH = "TypedKernelLaunch";
    /** comm/ulysses_all_to_all.cuh:94 */
    public static final String ULYSSESA2A = "UlyssesA2A";
    /** comm/ulysses_pcie.cuh:85 */
    public static final String ULYSSESPCIEBARRIER = "UlyssesPcieBarrier";
    /** comm/ulysses_pcie.cuh:68 */
    public static final String ULYSSESPCIEBARRIERBODY = "UlyssesPcieBarrierBody";
    /** comm/ulysses_pcie.cuh:92 */
    public static final String ULYSSESPCIEPUBLISHABORT = "UlyssesPciePublishAbort";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/wrapper.cuh:39 */
    public static final String UNPACK = "Unpack";
    /** comm/ulysses_lowp.cuh:652 */
    public static final String UNPACKFORSAGEUNALIGNEDKERNEL = "UnpackForSageUnalignedKernel";
    /** utils.cuh:491 */
    public static final String UPPOWEROFTWO = "UpPowerOfTwo";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:35 */
    public static final String VLOADER = "VLoader";
    /** attention/prefill.cuh:211 */
    public static final String VOSPLITSMEM = "VOSplitSmem";
    /** fused_moe/da_moe.cuh:265 */
    public static final String VALIDATEWORKSPACELANESEQUENCE = "ValidateWorkspaceLaneSequence";
    /** sampling.cuh:113 */
    public static final String VALUECOUNT = "ValueCount";
    /** attention/blackwell/collective/fmha_fusion.hpp:156 */
    public static final String VARIABLELENGTH = "VariableLength";
    /** attention/cascade.cuh:747 */
    public static final String VARIABLELENGTHATTENTIONSUM = "VariableLengthAttentionSum";
    /** attention/cascade.cuh:695 */
    public static final String VARIABLELENGTHMERGESTATES = "VariableLengthMergeStates";
    /** comm/pcie_ipc_all_reduce.cuh:99 */
    public static final String VARIANT = "Variant";
    /** norm/ln_silu_headers.cuh:335 */
    public static final String VEC = "Vec";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:28 */
    public static final String VECINT = "VecInt";
    /** megamoe/detail/common.cuh:162 */
    public static final String VECTORIZED = "Vectorized";
    /** attention/hopper.cuh:39 */
    public static final String WGMMA_ASYNC_RS = "WGMMA_ASYNC_RS";
    /** attention/hopper.cuh:36 */
    public static final String WGMMA_ASYNC_SS = "WGMMA_ASYNC_SS";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:458 */
    public static final String WAITFORPDLPRIMARY = "WaitForPdlPrimary";
    /** exception.h:88 */
    public static final String WARNING = "Warning";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:25 */
    public static final String WARPGROUPCONSTANTS = "WarpGroupConstants";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:89 */
    public static final String WARPGROUPELECT = "WarpGroupElect";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:31 */
    public static final String WARPGROUPINDEX = "WarpGroupIndex";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:99 */
    public static final String WARPGROUPLAYOUT = "WarpGroupLayout";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:113 */
    public static final String WARPGROUPMMA = "WarpGroupMMA";
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:85 */
    public static final String WARPGROUPROLE = "WarpGroupRole";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:59 */
    public static final String WARPGROUPSYNC = "WarpGroupSync";
    /** fused_qk_norm_rope.cuh:82 */
    public static final String WARPREDUCESUM = "WarpReduceSum";
    /** sampling.cuh:1390 */
    public static final String WARPREDUCEVALUECOUNT = "WarpReduceValueCount";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:48 */
    public static final String WARPROLE = "WarpRole";
    /** attention/hopper/named_barrier.cuh:60 */
    public static final String WARPSCHEDULER = "WarpScheduler";
    /** sampling.cuh:1405 */
    public static final String WARPSELECTLANE = "WarpSelectLane";
    /** attention/sparse_mla_sm120/compute/tile_traits.cuh:8 */
    public static final String WEIGHTFP8PASSTRAITS = "WeightFp8PassTraits";
    /** comm/moe_alltoall_sentinel.cuh:395 */
    public static final String WIREVECTOR = "WireVector";
    /** fused_moe/da_moe.cuh:128 */
    public static final String WITHARGUMENTPOINTERS = "WithArgumentPointers";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:44 */
    public static final String WORKTILEINFO = "WorkTileInfo";
    /** megamoe/layout.cuh:89 */
    public static final String WORKSPACE = "Workspace";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:3228 */
    public static final String WORKSPACEISUNUSEDAFTEROOM = "WorkspaceIsUnusedAfterOOM";
    /** comm/pcie_ipc_all_reduce.cuh:2150 */
    public static final String WORKSPACELAYOUT = "WorkspaceLayout";
    /** attention/prims_ts/q_token_kv_block_sparse_metadata.cuh:312 */
    public static final String WRITELONGESTFIRSTROUTEORDER = "WriteLongestFirstRouteOrder";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:41 */
    public static final String X16 = "X16";
    /** trtllm/fmha/decoder_impl_common.h:138 */
    public static final String XQAKERNELFULLHASHKEY = "XQAKernelFullHashKey";
    /** trtllm/fmha/decoder_impl_common.h:164 */
    public static final String XQAKERNELFULLHASHER = "XQAKernelFullHasher";
    /** trtllm/fmha/decoder_impl_common.h:73 */
    public static final String XQAKERNELLOADHASHKEY = "XQAKernelLoadHashKey";
    /** trtllm/fmha/decoder_impl_common.h:82 */
    public static final String XQAKERNELLOADHASHER = "XQAKernelLoadHasher";
    /** trtllm/fmha/decoder_impl_common.h:91 */
    public static final String XQAKERNELRUNTIMEHASHKEY = "XQAKernelRuntimeHashKey";
    /** trtllm/fmha/decoder_impl_common.h:115 */
    public static final String XQAKERNELRUNTIMEHASHER = "XQAKernelRuntimeHasher";
    /** trtllm/fmha/decoder_impl_common.h:60 */
    public static final String XQALAUNCHPARAM = "XQALaunchParam";
    /** trtllm/fmha/decoder_params.h:19 */
    public static final String XQAPARAMS = "XQAParams";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:501 */
    public static final String XRING = "XRing";
    /** comm/pcie_ipc_all_reduce.cuh:387 */
    public static final String ZEROBITS = "ZeroBits";
    /** norm/ln_silu_headers.cuh:278 */
    public static final String ZEROS = "Zeros";
    /** gemm/fp8_gemm_template_sm100.h:51 */
    public static final String _1SM = "_1SM";
    /** gemm/fp4_gemm_template_sm103.h:47 */
    public static final String _1SM_SM103 = "_1SM_sm103";
    /** gemm/fp8_gemm_template_sm100.h:53 */
    public static final String _2SM = "_2SM";
    /** gemm/fp4_gemm_template_sm103.h:49 */
    public static final String _2SM_SM103 = "_2SM_sm103";
    /** trtllm/common/cudaFp8Utils.h:127 */
    public static final String __CUDA_ALIGN__ = "__CUDA_ALIGN__";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1174 */
    public static final String __VA_ARGS__ = "__VA_ARGS__";
    /** mhc/mhc_pre_glm/compact_t256.cuh:271 */
    public static final String __ALIGN__ = "__align__";
    /** comm/trtllm_mnnvl_allreduce.cuh:261 */
    public static final String __ATTRIBUTE__ = "__attribute__";
    /** attention/qsa_sparse_paged.cuh:427 */
    public static final String __BALLOT_SYNC = "__ballot_sync";
    /** comm/pcie_ipc_all_reduce.cuh:341 */
    public static final String __BFLOAT1622FLOAT2 = "__bfloat1622float2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:239 */
    public static final String __BFLOAT162BFLOAT162 = "__bfloat162bfloat162";
    /** comm/ulysses_lowp.cuh:140 */
    public static final String __BFLOAT162FLOAT = "__bfloat162float";
    /** attention/qsa_sparse_paged.cuh:167 */
    public static final String __BYTE_PERM = "__byte_perm";
    /** mhc/mhc_pre_glm/compact_t256.cuh:254 */
    public static final String __CLUSTER_DIMS__ = "__cluster_dims__";
    /** sampling.cuh:372 */
    public static final String __EXPF = "__expf";
    /** comm/moe_alltoall_sentinel.cuh:785 */
    public static final String __FADD_RN = "__fadd_rn";
    /** comm/trtllm_moe_allreduce_fusion.cuh:257 */
    public static final String __FLOAT22BFLOAT162_RN = "__float22bfloat162_rn";
    /** comm/trtllm_moe_allreduce_fusion.cuh:60 */
    public static final String __FLOAT22HALF2_RN = "__float22half2_rn";
    /** comm/vllm_custom_all_reduce.cuh:113 */
    public static final String __FLOAT2BFLOAT16 = "__float2bfloat16";
    /** comm/trtllm_moe_allreduce_fusion.cuh:250 */
    public static final String __FLOAT2BFLOAT162_RN = "__float2bfloat162_rn";
    /** comm/ulysses_lowp.cuh:152 */
    public static final String __FLOAT2BFLOAT16_RN = "__float2bfloat16_rn";
    /** comm/vllm_custom_all_reduce.cuh:97 */
    public static final String __FLOAT2HALF = "__float2half";
    /** comm/trtllm_moe_allreduce_fusion.cuh:65 */
    public static final String __FLOAT2HALF2_RN = "__float2half2_rn";
    /** comm/ulysses_lowp.cuh:150 */
    public static final String __FLOAT2HALF_RN = "__float2half_rn";
    /** top_p_renorm_specialized.cuh:99 */
    public static final String __FLOAT2ULL_RN = "__float2ull_rn";
    /** comm/trtllm_mnnvl_allreduce.cuh:201 */
    public static final String __FLOAT_AS_UINT = "__float_as_uint";
    /** comm/trtllm_moe_allreduce_fusion.cuh:255 */
    public static final String __FLOATS2BFLOAT162_RN = "__floats2bfloat162_rn";
    /** attention/sparse_mla_sm120/compute/mega.cuh:35 */
    public static final String __FMAF_RN = "__fmaf_rn";
    /** megamoe/detail/common.cuh:229 */
    public static final String __FMUL2_RN = "__fmul2_rn";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:97 */
    public static final String __FRCP_RN = "__frcp_rn";
    /** norm/fused_dit_layernorm.cuh:67 */
    public static final String __FRSQRT_RN = "__frsqrt_rn";
    /** comm/trtllm_moe_allreduce_fusion.cuh:304 */
    public static final String __HABS = "__habs";
    /** comm/trtllm_moe_allreduce_fusion.cuh:309 */
    public static final String __HABS2 = "__habs2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:105 */
    public static final String __HADD = "__hadd";
    /** trtllm/common/cudaBf16Fallbacks.cuh:97 */
    public static final String __HADD2 = "__hadd2";
    /** comm/pcie_ipc_all_reduce.cuh:335 */
    public static final String __HALF22FLOAT2 = "__half22float2";
    /** comm/ulysses_lowp.cuh:138 */
    public static final String __HALF2FLOAT = "__half2float";
    /** comm/trtllm_moe_allreduce_fusion.cuh:70 */
    public static final String __HALF2HALF2 = "__half2half2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:172 */
    public static final String __HFMA = "__hfma";
    /** trtllm/common/cudaBf16Fallbacks.cuh:163 */
    public static final String __HFMA2 = "__hfma2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:337 */
    public static final String __HMAX = "__hmax";
    /** comm/trtllm_moe_allreduce_fusion.cuh:367 */
    public static final String __HMAX2 = "__hmax2";
    /** trtllm/common/cudaTypeUtils.cuh:567 */
    public static final String __HMIN2 = "__hmin2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:147 */
    public static final String __HMUL = "__hmul";
    /** trtllm/common/cudaBf16Fallbacks.cuh:139 */
    public static final String __HMUL2 = "__hmul2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:126 */
    public static final String __HSUB = "__hsub";
    /** trtllm/common/cudaBf16Fallbacks.cuh:118 */
    public static final String __HSUB2 = "__hsub2";
    /** attention/mla_swa_sm90/device/softmax.cuh:20 */
    public static final String __INT_AS_FLOAT = "__int_as_float";
    /** mhc/mhc_pre_glm/out_norm.cuh:22 */
    public static final String __LAUNCH_BOUNDS__ = "__launch_bounds__";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_mg.cuh:168 */
    public static final String __LDG = "__ldg";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:786 */
    public static final String __LOW2FLOAT = "__low2float";
    /** mamba/kernel_checkpointing_ssu_main.cuh:944 */
    public static final String __MAXNREG__ = "__maxnreg__";
    /** comm/trtllm_moe_allreduce_fusion.cuh:347 */
    public static final String __NV_BFLOAT16 = "__nv_bfloat16";
    /** norm/ln_silu_headers.cuh:307 */
    public static final String __NV_CVT_FLOAT_TO_E8M0 = "__nv_cvt_float_to_e8m0";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:40 */
    public static final String __NV_FP8_E4M3 = "__nv_fp8_e4m3";
    /** trtllm/common/cudaTypeUtils.cuh:656 */
    public static final String __NV_FP8_E5M2 = "__nv_fp8_e5m2";
    /** trtllm/common/cudaTypeUtils.cuh:605 */
    public static final String __NV_FP8X2_E4M3 = "__nv_fp8x2_e4m3";
    /** trtllm/common/cudaTypeUtils.cuh:651 */
    public static final String __NV_FP8X2_E5M2 = "__nv_fp8x2_e5m2";
    /** norm/ln_silu_headers.cuh:397 */
    public static final String __NV_PTX_BUILTIN_OCG_FENCE_VIEW_ASYNC_SHARED = "__nv_ptx_builtin_ocg_fence_view_async_shared";
    /** norm/ln_silu_headers.cuh:405 */
    public static final String __NV_PTX_BUILTIN_OCG_WRITE_ASYNC_SHARED_B32 = "__nv_ptx_builtin_ocg_write_async_shared_b32";
    /** norm/ln_silu_headers.cuh:407 */
    public static final String __NV_PTX_BUILTIN_OCG_WRITE_ASYNC_SHARED_B64 = "__nv_ptx_builtin_ocg_write_async_shared_b64";
    /** norm/ln_silu_headers.cuh:409 */
    public static final String __NV_PTX_BUILTIN_OCG_WRITE_ASYNC_SHARED_V2_B32 = "__nv_ptx_builtin_ocg_write_async_shared_v2_b32";
    /** norm/ln_silu_headers.cuh:412 */
    public static final String __NV_PTX_BUILTIN_OCG_WRITE_ASYNC_SHARED_V4_B32 = "__nv_ptx_builtin_ocg_write_async_shared_v4_b32";
    /** norm/ln_silu_headers.cuh:404 */
    public static final String __NVVM_GET_SMEM_POINTER = "__nvvm_get_smem_pointer";
    /** attention/prefill.cuh:1172 */
    public static final String __POWF = "__powf";
    /** megamoe/scheduler.cuh:86 */
    public static final String __REDUCE_ADD_SYNC = "__reduce_add_sync";
    /** norm/ln_silu_headers.cuh:435 */
    public static final String __SHFL_DOWN_SYNC = "__shfl_down_sync";
    /** comm/ulysses_pcie.cuh:60 */
    public static final String __SHFL_SYNC = "__shfl_sync";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:70 */
    public static final String __SHFL_XOR_SYNC = "__shfl_xor_sync";
    /** mhc/mhc_pre_glm/compact_small_split.cuh:731 */
    public static final String __SYNCTHREADS = "__syncthreads";
    /** comm/trtllm_allreduce_fusion.cuh:50 */
    public static final String __UINT_AS_FLOAT = "__uint_as_float";
    /** norm/ln_silu_headers.cuh:1334 */
    public static final String __UMULHI = "__umulhi";
    /** topk_common.cuh:95 */
    public static final String __USHORT_AS_BFLOAT16 = "__ushort_as_bfloat16";
    /** math.cuh:202 */
    public static final String __USHORT_AS_HALF = "__ushort_as_half";
    /** attention/hopper/quantization/kernel_traits.cuh:122 */
    public static final String _TRANPOSE = "_tranpose";
    /** comm/moe_alltoall_sentinel.cuh:506 */
    public static final String ACCEPT_IDS_VECTOR = "accept_ids_vector";
    /** comm/trtllm_allreduce.cuh:361 */
    public static final String ACCUMULATE = "accumulate";
    /** comm/trtllm_mnnvl_allreduce.cuh:515 */
    public static final String ACCUMULATEONESHOTRANK = "accumulateOneshotRank";
    /** comm/trtllm_mnnvl_allreduce.cuh:526 */
    public static final String ACCUMULATEONESHOTRANKS = "accumulateOneshotRanks";
    /** comm/trtllm_mnnvl_allreduce.cuh:506 */
    public static final String ACCUMULATEPACKED = "accumulatePacked";
    /** comm/pcie_ipc_reduce_scatter.cuh:140 */
    public static final String ACCUMULATE_PACK = "accumulate_pack";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:41 */
    public static final String ACQUIRE = "acquire";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:128 */
    public static final String ACT_BYTES = "act_bytes";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:817 */
    public static final String ACT_LANE_WORD = "act_lane_word";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:129 */
    public static final String ACT_SCALE_BYTES = "act_scale_bytes";
    /** fused_moe/hash_topk.cuh:50 */
    public static final String ACT_SQRT_SOFTPLUS = "act_sqrt_softplus";
    /** trtllm/fused_moe/DevKernel.h:54 */
    public static final String ACTIVETOKENCOUNT = "activeTokenCount";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:581 */
    public static final String ACTIVE_TILES = "active_tiles";
    /** math.cuh:75 */
    public static final String ADD = "add";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:84 */
    public static final String ADD4 = "add4";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1540 */
    public static final String ADD_D_SKIP = "add_D_skip";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1941 */
    public static final String ADD_D_SKIP_SWAPPED = "add_D_skip_swapped";
    /** comm/allreduce_fusion_ws2_specialized.cuh:250 */
    public static final String ADD_BF16X2 = "add_bf16x2";
    /** comm/pcie_ipc_all_reduce.cuh:304 */
    public static final String ADD_BFLOAT162_U32 = "add_bfloat162_u32";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1518 */
    public static final String ADD_CB_OLD_X = "add_cb_old_x";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1491 */
    public static final String ADD_CB_X = "add_cb_x";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1918 */
    public static final String ADD_CBX_SWAPPED = "add_cbx_swapped";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/delta_correction.cuh:34 */
    public static final String ADD_DELTA_S = "add_delta_s";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:319 */
    public static final String ADD_F32 = "add_f32";
    /** comm/pcie_ipc_all_reduce.cuh:297 */
    public static final String ADD_HALF2_U32 = "add_half2_u32";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1836 */
    public static final String ADD_INIT_OUT = "add_init_out";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:967 */
    public static final String ADD_INIT_OUT_8BIT = "add_init_out_8bit";
    /** mamba/kernel_checkpointing_ssu_main.cuh:281 */
    public static final String ADD_INIT_OUT_MAIN = "add_init_out_main";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1883 */
    public static final String ADD_INIT_OUT_SWAPPED = "add_init_out_swapped";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:152 */
    public static final String ADDBF2 = "addbf2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:183 */
    public static final String ADDH2 = "addh2";
    /** comm/rdma_moe_alltoall/config.hpp:48 */
    public static final String ADVANCE = "advance";
    /** megamoe/scheduler.cuh:88 */
    public static final String ADVANCE_EXPERT_IDX = "advance_expert_idx";
    /** permuted_smem.cuh:84 */
    public static final String ADVANCE_OFFSET_BY_COLUMN = "advance_offset_by_column";
    /** permuted_smem.cuh:105 */
    public static final String ADVANCE_OFFSET_BY_ROW = "advance_offset_by_row";
    /** megamoe/detail/common.cuh:187 */
    public static final String ADVANCE_PTR = "advance_ptr";
    /** megamoe/scheduler.cuh:364 */
    public static final String ADVANCE_SCHEDULE_PIPELINE = "advance_schedule_pipeline";
    /** comm/pcie_ipc_all_reduce.cuh:634 */
    public static final String ADVANCE_SCRATCH_EPOCH = "advance_scratch_epoch";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:250 */
    public static final String ADVANCE_TO_NEXT_WORK = "advance_to_next_work";
    /** sampling.cuh:823 */
    public static final String AGGREGATE = "aggregate";
    /** sampling.cuh:2416 */
    public static final String AGGREGATE_RELU_Q_MINUS_P = "aggregate_relu_q_minus_p";
    /** comm/rdma_moe_alltoall/config.hpp:19 */
    public static final String ALIGN = "align";
    /** attention/mla_swa_sm90/launch.cuh:19 */
    public static final String ALIGN256 = "align256";
    /** trtllm/fmha/decoder_impl_common.h:172 */
    public static final String ALIGNPTR = "alignPtr";
    /** air_top_p.cuh:71 */
    public static final String ALIGNTO = "alignTo";
    /** comm/pcie_ipc_all_reduce.cuh:130 */
    public static final String ALIGNAS = "alignas";
    /** comm/rdma_moe_alltoall/gin_layout.cuh:26 */
    public static final String ALIGNED = "aligned";
    /** allocator.h:53 */
    public static final String ALIGNED_ALLOC = "aligned_alloc";
    /** allocator.h:75 */
    public static final String ALIGNED_ALLOC_OFFSET = "aligned_alloc_offset";
    /** comm/pcie_ipc_all_gather.cuh:598 */
    public static final String ALL_GATHER = "all_gather";
    /** comm/pcie_ipc_all_reduce.cuh:2289 */
    public static final String ALL_REDUCE = "all_reduce";
    /** comm/mixed_comm_decl.cuh:428 */
    public static final String ALLGATHER_KERNEL = "allgather_kernel";
    /** comm/mixed_comm.cuh:1581 */
    public static final String ALLGATHER_MULTICAST_MULTI = "allgather_multicast_multi";
    /** comm/mixed_comm.cuh:1454 */
    public static final String ALLGATHER_MULTICAST_SINGLE = "allgather_multicast_single";
    /** comm/mixed_comm.cuh:1708 */
    public static final String ALLGATHER_UNICAST_MULTI = "allgather_unicast_multi";
    /** comm/mixed_comm.cuh:1517 */
    public static final String ALLGATHER_UNICAST_SINGLE = "allgather_unicast_single";
    /** attention/blackwell/fmha_cutlass_sm100.cuh:134 */
    public static final String ALLOCATOR = "allocator";
    /** comm/moe_alltoall_sentinel.cuh:223 */
    public static final String ALLOW_NEXT_KERNEL = "allow_next_kernel";
    /** comm/vllm_custom_all_reduce.cuh:441 */
    public static final String ALLREDUCE_2 = "allreduce";
    /** norm/ln_silu_headers.cuh:845 */
    public static final String ALLREDUCE_ = "allreduce_";
    /** comm/trtllm_allreduce_fusion.cuh:1842 */
    public static final String ALLREDUCE_FUSION_KERNEL_LAUNCHER = "allreduce_fusion_kernel_launcher";
    /** comm/trtllm_allreduce_fusion.cuh:1646 */
    public static final String ALLREDUCE_FUSION_KERNEL_ONESHOT_LAMPORT = "allreduce_fusion_kernel_oneshot_lamport";
    /** comm/trtllm_allreduce_fusion.cuh:1724 */
    public static final String ALLREDUCE_FUSION_KERNEL_TWOSHOT_SYNC = "allreduce_fusion_kernel_twoshot_sync";
    /** comm/trtllm_allreduce_fusion.cuh:2031 */
    public static final String ALLREDUCE_FUSION_OP = "allreduce_fusion_op";
    /** comm/mixed_comm_decl.cuh:423 */
    public static final String ALLREDUCE_KERNEL = "allreduce_kernel";
    /** comm/mixed_comm.cuh:674 */
    public static final String ALLREDUCE_OPT_BYTES1_MULTICAST_MULTI = "allreduce_opt_bytes1_multicast_multi";
    /** comm/mixed_comm.cuh:487 */
    public static final String ALLREDUCE_OPT_BYTES1_MULTICAST_SINGLE = "allreduce_opt_bytes1_multicast_single";
    /** comm/mixed_comm.cuh:816 */
    public static final String ALLREDUCE_OPT_BYTES1_UNICAST_MULTI = "allreduce_opt_bytes1_unicast_multi";
    /** comm/mixed_comm.cuh:582 */
    public static final String ALLREDUCE_OPT_BYTES1_UNICAST_SINGLE = "allreduce_opt_bytes1_unicast_single";
    /** comm/mixed_comm.cuh:954 */
    public static final String ALLREDUCE_OPT_BYTES2_MULTICAST = "allreduce_opt_bytes2_multicast";
    /** comm/mixed_comm.cuh:1184 */
    public static final String ALLREDUCE_OPT_BYTES2_UNICAST = "allreduce_opt_bytes2_unicast";
    /** comm/mixed_comm.cuh:384 */
    public static final String ALLREDUCE_OPT_WAITS_MULTI = "allreduce_opt_waits_multi";
    /** comm/mixed_comm.cuh:321 */
    public static final String ALLREDUCE_OPT_WAITS_SINGLE = "allreduce_opt_waits_single";
    /** comm/trtllm_allreduce_fusion.cuh:1589 */
    public static final String ALLREDUCE_SUM = "allreduce_sum";
    /** trtllm/fmha/fmhaKernels.cuh:168 */
    public static final String APPENDOVERSIZEDSMEMLAUNCHATTR = "appendOversizedSmemLaunchAttr";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:72 */
    public static final String APPLY = "apply";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:877 */
    public static final String APPLYFORLANE = "applyForLane";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:840 */
    public static final String APPLYFORLANEPREFILTERED = "applyForLanePrefiltered";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:616 */
    public static final String APPLYFORLANEWITHAUX = "applyForLaneWithAux";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:601 */
    public static final String APPLYFORLANEWITHSCORES = "applyForLaneWithScores";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:802 */
    public static final String APPLYPREFILTERED = "applyPrefiltered";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:81 */
    public static final String APPLYTOSMEM = "applyToSmem";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:311 */
    public static final String APPLYTYPED = "applyTyped";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:388 */
    public static final String APPLYWITHAUX = "applyWithAux";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:582 */
    public static final String APPLYWITHSCORES = "applyWithScores";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:224 */
    public static final String APPLY_BATCH = "apply_batch";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1341 */
    public static final String APPLY_DA_COEFF = "apply_dA_coeff";
    /** attention/hopper/attention_updater.cuh:107 */
    public static final String APPLY_EXP2 = "apply_exp2";
    /** attention/blackwell/collective/fmha_fusion.hpp:58 */
    public static final String APPLY_MASK = "apply_mask";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:83 */
    public static final String APPLY_MASKING = "apply_masking";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:644 */
    public static final String APPLY_RUNTIME_SCHEDULER_ARGS = "apply_runtime_scheduler_args";
    /** attention/prefill.cuh:1587 */
    public static final String APPLY_SCALE_PACKED2 = "apply_scale_packed2";
    /** attention/prefill.cuh:1608 */
    public static final String APPLY_V_TOKEN_HEAD_SCALE = "apply_v_token_head_scale";
    /** attention/blackwell/kernel/sm100_fmha_fwd_kernel_tma_warpspecialized.hpp:176 */
    public static final String APPLY_VARIABLE_LENGTH = "apply_variable_length";
    /** comm/trtllm_mnnvl_allreduce.cuh:1901 */
    public static final String ARGRID = "arGrid";
    /** arch_condition.h:31 */
    public static final String ARCH_INFO = "arch_info";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:89 */
    public static final String ARRIVE = "arrive";
    /** comm/trtllm_mnnvl_allreduce.cuh:362 */
    public static final String ARRIVECOUNTER = "arriveCounter";
    /** mamba/ssu_mtp_common.cuh:70 */
    public static final String ARRIVE_AND_WAIT_PARITY = "arrive_and_wait_parity";
    /** colonels/fused_moe_helpers.cuh:1147 */
    public static final String ARRIVE_MMA_LEADER = "arrive_mma_leader";
    /** megamoe/detail/fp4_decode.cuh:23 */
    public static final String ASSEMBLE_RS_WORD_PAIR = "assemble_rs_word_pair";
    /** norm/ln_silu_headers.cuh:356 */
    public static final String ASSIGN = "assign";
    /** comm/vllm_custom_all_reduce.cuh:103 */
    public static final String ASSIGN_ADD = "assign_add";
    /** fused_moe/bf16_moe_decode_sm103.cuh:226 */
    public static final String ATOM_ADD_F32 = "atom_add_f32";
    /** topk.cuh:123 */
    public static final String ATOM_ADD_RELEASE = "atom_add_release";
    /** fused_moe/bf16_moe_decode_sm103.cuh:231 */
    public static final String ATOM_ADD_V2_F32 = "atom_add_v2_f32";
    /** norm/ln_silu_headers.cuh:465 */
    public static final String ATOMICMAXFLOAT = "atomicMaxFloat";
    /** megamoe/detail/ptx.cuh:252 */
    public static final String ATOMIC_ADD = "atomic_add";
    /** megamoe/detail/ptx.cuh:321 */
    public static final String ATOMIC_ADD_ACQ_REL = "atomic_add_acq_rel";
    /** megamoe/detail/ptx.cuh:269 */
    public static final String ATOMIC_ADD_REL = "atomic_add_rel";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:73 */
    public static final String ATOMIC_ADD_RELEASE_GLOBAL = "atomic_add_release_global";
    /** megamoe/detail/ptx.cuh:263 */
    public static final String ATOMIC_ADD_SYS = "atomic_add_sys";
    /** attention/mla_swa_sm90/device/attention.cuh:32 */
    public static final String ATTENTION_BODY = "attention_body";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:47 */
    public static final String BAR_ARRIVE_ALT = "bar_arrive_alt";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:34 */
    public static final String BAR_ARRIVE_T = "bar_arrive_t";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:54 */
    public static final String BAR_SYNC_ALT = "bar_sync_alt";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:38 */
    public static final String BAR_SYNC_T = "bar_sync_t";
    /** comm/trtllm_allreduce_fusion.cuh:1753 */
    public static final String BARRIER_2 = "barrier";
    /** attention/mla_hopper.cuh:59 */
    public static final String BARRIER_ARRIVE = "barrier_arrive";
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:146 */
    public static final String BARRIER_O = "barrier_o";
    /** comm/pcie_ipc_all_gather.cuh:237 */
    public static final String BARRIER_RECORD = "barrier_record";
    /** attention/mla_hopper.cuh:63 */
    public static final String BARRIER_SYNC = "barrier_sync";
    /** attention/mla_swa_sm90/config.cuh:122 */
    public static final String BEGIN = "begin";
    /** comm/trtllm_moe_allreduce_fusion.cuh:166 */
    public static final String BF1622FLOAT2 = "bf1622float2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:187 */
    public static final String BF1622INT16 = "bf1622int16";
    /** comm/trtllm_moe_allreduce_fusion.cuh:231 */
    public static final String BF162BF162 = "bf162bf162";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:580 */
    public static final String BF16_FC2_BARRIER = "bf16_fc2_barrier";
    /** gemm/dsv3_router_gemm.cuh:32 */
    public static final String BF16_UINT4_TO_FLOAT8 = "bf16_uint4_to_float8";
    /** trtllm/common/cudaBf16Fallbacks.cuh:175 */
    public static final String BF16EXP2 = "bf16exp2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:100 */
    public static final String BF16HADD = "bf16hadd";
    /** trtllm/common/cudaBf16Fallbacks.cuh:87 */
    public static final String BF16HADD2 = "bf16hadd2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:166 */
    public static final String BF16HFMA = "bf16hfma";
    /** trtllm/common/cudaBf16Fallbacks.cuh:150 */
    public static final String BF16HFMA2 = "bf16hfma2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:142 */
    public static final String BF16HMUL = "bf16hmul";
    /** trtllm/common/cudaBf16Fallbacks.cuh:129 */
    public static final String BF16HMUL2 = "bf16hmul2";
    /** trtllm/common/cudaBf16Fallbacks.cuh:121 */
    public static final String BF16HSUB = "bf16hsub";
    /** trtllm/common/cudaBf16Fallbacks.cuh:108 */
    public static final String BF16HSUB2 = "bf16hsub2";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:190 */
    public static final String BF2F = "bf2f";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:750 */
    public static final String BF_AT = "bf_at";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:65 */
    public static final String BHI = "bhi";
    /** comm/pcie_ipc_all_gather.cuh:507 */
    public static final String BIT_REVERSE_3 = "bit_reverse_3";
    /** mamba/conversion.cuh:283 */
    public static final String BITREV16 = "bitrev16";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:99 */
    public static final String BLK_ESCAN = "blk_escan";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1629 */
    public static final String BLK_EXCL = "blk_excl";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:64 */
    public static final String BLO = "blo";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:97 */
    public static final String BLOCK = "block";
    /** trtllm/common/reduceKernelUtils.cuh:141 */
    public static final String BLOCKALLREDUCEMAX = "blockAllReduceMax";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1137 */
    public static final String BLOCKDIM = "blockDim";
    /** norm/ln_silu_headers.cuh:1590 */
    public static final String BLOCKQUANTIZESTORE = "blockQuantizeStore";
    /** comm/ulysses_lowp.cuh:116 */
    public static final String BLOCKREDUCEMAX = "blockReduceMax";
    /** comm/trtllm_mnnvl_allreduce.cuh:717 */
    public static final String BLOCKREDUCEMAXFULL = "blockReduceMaxFull";
    /** comm/trtllm_mnnvl_allreduce.cuh:686 */
    public static final String BLOCKREDUCEMAXPARTIAL = "blockReduceMaxPartial";
    /** comm/trtllm_allreduce_fusion.cuh:535 */
    public static final String BLOCKREDUCEMAXV2 = "blockReduceMaxV2";
    /** comm/trtllm_mnnvl_allreduce.cuh:801 */
    public static final String BLOCKREDUCESUM = "blockReduceSum";
    /** comm/trtllm_mnnvl_allreduce.cuh:782 */
    public static final String BLOCKREDUCESUMFULL = "blockReduceSumFull";
    /** comm/trtllm_mnnvl_allreduce.cuh:751 */
    public static final String BLOCKREDUCESUMPARTIAL = "blockReduceSumPartial";
    /** comm/trtllm_moe_allreduce_fusion.cuh:399 */
    public static final String BLOCKREDUCESUMV2 = "blockReduceSumV2";
    /** comm/pcie_ipc_all_gather.cuh:244 */
    public static final String BLOCK_ALL_RANK_BARRIER = "block_all_rank_barrier";
    /** comm/pcie_ipc_all_reduce.cuh:667 */
    public static final String BLOCK_BARRIER = "block_barrier";
    /** comm/pcie_ipc_all_reduce.cuh:692 */
    public static final String BLOCK_BARRIER_MASK = "block_barrier_mask";
    /** fused_qk_norm_rope.cuh:355 */
    public static final String BLOCK_DIM = "block_dim";
    /** attention/sm120/nvfp4_attention_sm120/api/launcher.h:117 */
    public static final String BLOCK_DIMS = "block_dims";
    /** comm/pcie_ipc_reduce_scatter.cuh:301 */
    public static final String BLOCK_MASK_BARRIER = "block_mask_barrier";
    /** comm/pcie_ipc_all_gather.cuh:274 */
    public static final String BLOCK_PEER_BARRIER = "block_peer_barrier";
    /** comm/trtllm_allreduce.cuh:347 */
    public static final String BLOCK_REDUCE_SUM = "block_reduce_sum";
    /** attention/sparse_mla_sm120/kernels/fp8_decode/resources.cuh:85 */
    public static final String BLOCK_THREADS = "block_threads";
    /** mamba/kernel_checkpointing_ssu_common.cuh:308 */
    public static final String BLOCKED_PRODUCT = "blocked_product";
    /** quantization.cuh:158 */
    public static final String BLOCKS = "blocks";
    /** gemm/bmm_fp8.cuh:429 */
    public static final String BMM_FP8_INTERNAL_CUBLASLT = "bmm_fp8_internal_cublaslt";
    /** gemm/bmm_fp8.cuh:397 */
    public static final String BMM_FP8_RUN_WITH_DESCRIPTOR = "bmm_fp8_run_with_descriptor";
    /** norm/ln_silu_headers.cuh:40 */
    public static final String BOOL = "bool";
    /** attention/mla_swa_sm90/device/attention.cuh:16 */
    public static final String BOOTSTRAP_Q = "bootstrap_q";
    /** attention/mla_swa_sm90/device/attention.cuh:2 */
    public static final String BOOTSTRAP_REGULAR_KV = "bootstrap_regular_kv";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:198 */
    public static final String BROADCAST = "broadcast";
    /** attention/qsa_sparse_paged.cuh:166 */
    public static final String BROADCAST16 = "broadcast16";
    /** attention/hopper/tile_scheduler.cuh:69 */
    public static final String BROADCAST_NEXT_WORK = "broadcast_next_work";
    /** comm/mixed_comm.cuh:296 */
    public static final String BUFFER_INFO = "buffer_info";
    /** trtllm/fmha/fmhaKernels.cuh:636 */
    public static final String BUILDLAUNCHCONFIG = "buildLaunchConfig";
    /** mamba/create_tensor_map.cuh:14 */
    public static final String BUILDNDDESCRIPTOR = "buildNdDescriptor";
    /** trtllm/fmha/kernelParams.h:568 */
    public static final String BUILDNDTMADESCRIPTOR = "buildNdTmaDescriptor";
    /** trtllm/fmha/decoder_impl_common.h:112 */
    public static final String BUILDXQALAUNCHPARAMS = "buildXQALaunchParams";
    /** colonels/fused_moe_helpers.cuh:1304 */
    public static final String BUILD_IDESC = "build_idesc";
    /** fused_moe/bf16_moe_decode_sm103.cuh:146 */
    public static final String BULK_G2S = "bulk_g2s";
    /** comm/allreduce_fusion_ws2_specialized.cuh:393 */
    public static final String BULK_LOAD = "bulk_load";
    /** megamoe/detail/fp4_decode.cuh:6 */
    public static final String BYTE_PERM_UNCHECKED = "byte_perm_unchecked";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:43 */
    public static final String BYTES_PER_TOKEN = "bytes_per_token";
    /** attention/sparse_mla_sm120/model/kv_cache_traits.cuh:279 */
    public static final String CACHE_FORMAT_INFO = "cache_format_info";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:58 */
    public static final String CACHE_ROW = "cache_row";
    /** cake_blackwell_softmax_pdl.cuh:32 */
    public static final String CAKE_SOFTMAX_LD_ORDERED = "cake_softmax_ld_ordered";
    /** air_top_p.cuh:103 */
    public static final String CALCBUCKET = "calcBucket";
    /** air_top_p.cuh:108 */
    public static final String CALCBUFLEN = "calcBufLen";
    /** air_top_p.cuh:146 */
    public static final String CALCEXPONENT = "calcExponent";
    /** air_top_p.cuh:156 */
    public static final String CALCFLOATVALUE = "calcFloatValue";
    /** air_top_p.cuh:136 */
    public static final String CALCMANTISSA = "calcMantissa";
    /** air_top_p.cuh:82 */
    public static final String CALCMASK = "calcMask";
    /** trtllm/fused_moe/RoutingKernel.cuh:268 */
    public static final String CALCSOFTMAX = "calcSoftmax";
    /** air_top_p.cuh:76 */
    public static final String CALCSTARTBIT = "calcStartBit";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:251 */
    public static final String CALCULATE_FP8_SCALES = "calculate_fp8_scales";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:96 */
    public static final String CALL = "call";
    /** megamoe/detail/mma_sm90.cuh:15 */
    public static final String CALL_FMA_IMPL = "call_fma_impl";
    /** trtllm/fmha/kernelParams.h:470 */
    public static final String CANUSETMAKVRESHAPE = "canUseTmaKvReshape";
    /** attention/blackwell/device/sm100_mla.hpp:134 */
    public static final String CAN_IMPLEMENT = "can_implement";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:685 */
    public static final String CAN_IMPLEMENT_TACTIC = "can_implement_tactic";
    /** top_p_renorm_specialized.cuh:201 */
    public static final String CAND_ADD = "cand_add";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:129 */
    public static final String CANONICAL_WARP_IDX = "canonical_warp_idx";
    /** comm/moe_alltoall_sentinel.cuh:331 */
    public static final String CANONICALIZE_BF16_LANES = "canonicalize_bf16_lanes";
    /** comm/moe_alltoall_sentinel.cuh:305 */
    public static final String CANONICALIZE_BF16X2 = "canonicalize_bf16x2";
    /** comm/moe_alltoall_sentinel.cuh:312 */
    public static final String CANONICALIZE_EXPERT_ID = "canonicalize_expert_id";
    /** comm/moe_alltoall_sentinel.cuh:318 */
    public static final String CANONICALIZE_FP4X8 = "canonicalize_fp4x8";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:479 */
    public static final String CANONICALIZE_LORA_TAIL_ZEROS = "canonicalize_lora_tail_zeros";
    /** comm/moe_alltoall_sentinel.cuh:336 */
    public static final String CANONICALIZE_PARTIAL = "canonicalize_partial";
    /** comm/moe_alltoall_sentinel.cuh:308 */
    public static final String CANONICALIZE_WORD = "canonicalize_word";
    /** vec_dtypes.cuh:117 */
    public static final String CAST = "cast";
    /** vec_dtypes.cuh:738 */
    public static final String CAST_FROM = "cast_from";
    /** vec_dtypes.cuh:747 */
    public static final String CAST_FROM_IMPL = "cast_from_impl";
    /** megamoe/detail/common.cuh:242 */
    public static final String CAST_INTO_BF16_AND_PACK = "cast_into_bf16_and_pack";
    /** vec_dtypes.cuh:740 */
    public static final String CAST_LOAD = "cast_load";
    /** vec_dtypes.cuh:754 */
    public static final String CAST_LOAD_IMPL = "cast_load_impl";
    /** vec_dtypes.cuh:742 */
    public static final String CAST_STORE = "cast_store";
    /** vec_dtypes.cuh:766 */
    public static final String CAST_STORE_IMPL = "cast_store_impl";
    /** comm/pcie_ipc_ce_ring.cuh:110 */
    public static final String CE_ADD_KERNEL = "ce_add_kernel";
    /** comm/pcie_ipc_ce_memop.cuh:17 */
    public static final String CE_BINARY_FLAG_BYTES = "ce_binary_flag_bytes";
    /** comm/pcie_ipc_ce_memop.cuh:26 */
    public static final String CE_BINARY_WAIT_CLEAR = "ce_binary_wait_clear";
    /** comm/pcie_ipc_ce_ring.cuh:474 */
    public static final String CE_BINARY_WRITE = "ce_binary_write";
    /** comm/pcie_ipc_ce_ring.cuh:121 */
    public static final String CE_COPY_KERNEL = "ce_copy_kernel";
    /** comm/pcie_ipc_all_reduce.cuh:88 */
    public static final String CE_FLAG_SLOTS = "ce_flag_slots";
    /** comm/pcie_ipc_all_reduce.cuh:89 */
    public static final String CE_HANDSHAKE_SLOT = "ce_handshake_slot";
    /** comm/pcie_ipc_all_reduce.cuh:90 */
    public static final String CE_PARTNER_HANDSHAKE_SLOT = "ce_partner_handshake_slot";
    /** comm/pcie_ipc_ce_ring.cuh:139 */
    public static final String CE_PICK_PIECES = "ce_pick_pieces";
    /** comm/pcie_ipc_ce_ring.cuh:313 */
    public static final String CE_PIPED_FLAG_BYTES = "ce_piped_flag_bytes";
    /** comm/pcie_ipc_ce_ring.cuh:348 */
    public static final String CE_PIPED_GEOMETRY = "ce_piped_geometry";
    /** comm/pcie_ipc_ce_ring.cuh:316 */
    public static final String CE_PIPED_REGION_BYTES = "ce_piped_region_bytes";
    /** comm/pcie_ipc_ce_ring.cuh:306 */
    public static final String CE_PIPED_SLOT_BYTES = "ce_piped_slot_bytes";
    /** comm/pcie_ipc_ce_ring.cuh:83 */
    public static final String CE_PUBLISH_FLAG_KERNEL = "ce_publish_flag_kernel";
    /** comm/pcie_ipc_ce_ring.cuh:168 */
    public static final String CE_RING_ALL_REDUCE_FLAT = "ce_ring_all_reduce_flat";
    /** comm/pcie_ipc_ce_ring.cuh:534 */
    public static final String CE_RING_ALL_REDUCE_ISLAND = "ce_ring_all_reduce_island";
    /** comm/pcie_ipc_ce_ring.cuh:416 */
    public static final String CE_RING_ALL_REDUCE_PIPED = "ce_ring_all_reduce_piped";
    /** comm/pcie_ipc_ce_ring.cuh:151 */
    public static final String CE_SLOT_STRIDE = "ce_slot_stride";
    /** comm/pcie_ipc_ce_ring.cuh:94 */
    public static final String CE_WAIT_FLAG_KERNEL = "ce_wait_flag_kernel";
    /** air_top_p.cuh:66 */
    public static final String CEILDIV = "ceilDiv";
    /** comm/rdma_moe_alltoall/config.hpp:14 */
    public static final String CEIL_DIV = "ceil_div";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:34 */
    public static final String CEIL_LOG2_POSITIVE = "ceil_log2_positive";
    /** trtllm/common/reduceKernelUtils.cuh:264 */
    public static final String CGBLOCKREDUCESUMELEMENTS = "cgBlockReduceSumElements";
    /** comm/allreduce_fusion_ws2_specialized.cuh:212 */
    public static final String CHECK_2 = "check";
    /** mamba/common.cuh:186 */
    public static final String CHECK_PTR_ALIGNMENT_INPUT_VARS = "check_ptr_alignment_input_vars";
    /** comm/vllm_custom_all_reduce.cuh:380 */
    public static final String CHECK_RANK_DATA_CAPACITY = "check_rank_data_capacity";
    /** comm/pcie_ipc_common.cuh:52 */
    public static final String CHECKED_ADD_SIZE = "checked_add_size";
    /** comm/pcie_ipc_common.cuh:67 */
    public static final String CHECKED_ALIGN_UP_SIZE = "checked_align_up_size";
    /** comm/pcie_ipc_common.cuh:59 */
    public static final String CHECKED_MUL_SIZE = "checked_mul_size";
    /** mamba/kernel_checkpointing_ssu.cuh:1297 */
    public static final String CHECKPOINTING_SSU_KERNEL = "checkpointing_ssu_kernel";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1351 */
    public static final String CHECKPOINTING_SSU_KERNEL_8BIT = "checkpointing_ssu_kernel_8bit";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:348 */
    public static final String CHECKPOINTING_SSU_PRECOMPUTE_KERNEL = "checkpointing_ssu_precompute_kernel";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:170 */
    public static final String CHUNK_FIRST = "chunk_first";
    /** attention/qsa_sparse_paged.cuh:154 */
    public static final String CHUNK_OFFSET = "chunk_offset";
    /** comm/ulysses_lowp.cuh:192 */
    public static final String CHUNK_SPEC = "chunk_spec";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:171 */
    public static final String CHUNKED = "chunked";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:673 */
    public static final String CHUNKED_SOFTMAX_FIXED = "chunked_softmax_fixed";
    /** attention/mla.cuh:332 */
    public static final String CKV_DST = "ckv_dst";
    /** attention/mla_hopper.cuh:291 */
    public static final String CKV_SMEM = "ckv_smem";
    /** attention/mla.cuh:331 */
    public static final String CKV_SRC = "ckv_src";
    /** top_p_renorm_specialized.cuh:143 */
    public static final String CL_ARRIVE = "cl_arrive";
    /** top_p_renorm_specialized.cuh:146 */
    public static final String CL_WAIT = "cl_wait";
    /** megamoe/scheduler.cuh:471 */
    public static final String CLAIM_NEXT_TASK = "claim_next_task";
    /** attention/sparse_mla_sm120/arch/common.cuh:49 */
    public static final String CLAMP_FP8_E4M3_RANGE = "clamp_fp8_e4m3_range";
    /** trtllm/common/reduceKernelUtils.cuh:370 */
    public static final String CLAMP_INF_FOR_HALF = "clamp_inf_for_half";
    /** colonels/fused_moe_helpers.cuh:1391 */
    public static final String CLC_QUERY_RESPONSE = "clc_query_response";
    /** colonels/fused_moe_helpers.cuh:1370 */
    public static final String CLC_TRY_CANCEL = "clc_try_cancel";
    /** comm/trtllm_mnnvl_allreduce.cuh:287 */
    public static final String CLEARDIRTYLAMPORTBUF = "clearDirtyLamportBuf";
    /** comm/trtllm_mnnvl_allreduce.cuh:376 */
    public static final String CLEARPACKEDBUF = "clearPackedBuf";
    /** gemm/fp4_gemm_gelu_quantize_sm120.h:41 */
    public static final String CLEAR_FP4_GELU_SCALE_PADDING = "clear_fp4_gelu_scale_padding";
    /** gemm/fp4_gemm_gelu_quantize_sm120.h:32 */
    public static final String CLEAR_FP4_SCALE_TAIL = "clear_fp4_scale_tail";
    /** attention/mla_swa_sm90/device/qk.cuh:54 */
    public static final String CLEAR_MASKED_KV_ROWS = "clear_masked_kv_rows";
    /** comm/pcie_ipc_all_reduce.cuh:411 */
    public static final String CLEAR_POS_ZERO = "clear_pos_zero";
    /** comm/pcie_ipc_all_reduce.cuh:457 */
    public static final String CLEAR_POS_ZERO_PACK = "clear_pos_zero_pack";
    /** comm/pcie_ipc_all_reduce.cuh:485 */
    public static final String CLEAR_POS_ZERO_U16X2 = "clear_pos_zero_u16x2";
    /** comm/pcie_ipc_all_reduce.cuh:501 */
    public static final String CLEAR_POS_ZERO_U4_16 = "clear_pos_zero_u4_16";
    /** attention/blackwell/device/sm100_mla.hpp:273 */
    public static final String CLUSTER = "cluster";
    /** mhc/mhc_pre_glm/compact_t256.cuh:112 */
    public static final String CLUSTER_ARRIVE_RELAXED = "cluster_arrive_relaxed";
    /** mhc/mhc_pre_glm/frontier_small_split.cuh:119 */
    public static final String CLUSTER_ARRIVE_RELEASE = "cluster_arrive_release";
    /** mhc/mhc_pre_glm/compact_t256.cuh:89 */
    public static final String CLUSTER_BAR = "cluster_bar";
    /** mhc/mhc_pre_glm/compact_t256.cuh:108 */
    public static final String CLUSTER_BAR_PUBLISH = "cluster_bar_publish";
    /** attention/scheduler.cuh:1357 */
    public static final String CLUSTER_COST_HEAP = "cluster_cost_heap";
    /** attention/sm120/nvfp4_attention_sm120/api/launcher.h:118 */
    public static final String CLUSTER_DIMS = "cluster_dims";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:529 */
    public static final String CLUSTER_ID_X = "cluster_id_x";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:397 */
    public static final String CLUSTER_RANK = "cluster_rank";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:402 */
    public static final String CLUSTER_SYNC = "cluster_sync";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:406 */
    public static final String CLUSTER_SYNC_DEALLOC = "cluster_sync_dealloc";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:84 */
    public static final String CLUSTER_SYNC_RAW = "cluster_sync_raw";
    /** megamoe/barrier.cuh:10 */
    public static final String CLUSTER_SYNC_WITH_RELAXED_ARRIVE = "cluster_sync_with_relaxed_arrive";
    /** mhc/mhc_pre_glm/compact_t256.cuh:115 */
    public static final String CLUSTER_WAIT = "cluster_wait";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:81 */
    public static final String CLUSTER_WAIT_ACQUIRE = "cluster_wait_acquire";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:79 */
    public static final String CLUSTER_WAIT_ACQUIRE_MERGE = "cluster_wait_acquire_merge";
    /** norm/ln_silu_headers.cuh:1285 */
    public static final String CLZ = "clz";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2209 */
    public static final String COLLECTIVE_EPILOGUE = "collective_epilogue";
    /** mhc/mhc_pre_glm/compact_t256.cuh:161 */
    public static final String COLNORM = "colnorm";
    /** comm/trtllm_moe_allreduce_fusion.cuh:989 */
    public static final String COMM = "comm";
    /** cp_async.cuh:47 */
    public static final String COMMIT_GROUP = "commit_group";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:81 */
    public static final String COMMIT_QK_ACC = "commit_qk_acc";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:513 */
    public static final String COMMIT_X_TILE_ASYNC = "commit_x_tile_async";
    /** attention/heap.h:57 */
    public static final String COMPARE = "compare";
    /** cutlass_utils.cuh:93 */
    public static final String COMPILETIMEDEBUG = "compileTimeDebug";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:175 */
    public static final String COMPOSITION = "composition";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1810 */
    public static final String COMPUTE = "compute";
    /** mamba/ssu_mtp_common.cuh:167 */
    public static final String COMPUTEBLOCKSCALEENCODE = "computeBlockScaleEncode";
    /** trtllm/fmha/fmhaKernels.cuh:710 */
    public static final String COMPUTECTAANDCLUSTERCONFIG = "computeCtaAndClusterConfig";
    /** experimental/resserve/kext_utils.cuh:11 */
    public static final String COMPUTEEFFECTIVEROWS = "computeEffectiveRows";
    /** trtllm/fmha/decoder_impl_common.h:214 */
    public static final String COMPUTEMULTIBLOCKCOUNT = "computeMultiBlockCount";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1172 */
    public static final String COMPUTE_CB_OLD_2WARP = "compute_CB_old_2warp";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1015 */
    public static final String COMPUTE_CB_SCALED_2WARP = "compute_CB_scaled_2warp";
    /** norm/fused_qk_rmsnorm_rope.cuh:609 */
    public static final String COMPUTE_ADJUSTED_FREQ_HOST = "compute_adjusted_freq_host";
    /** mamba/kernel_checkpointing_ssu.cuh:527 */
    public static final String COMPUTE_AND_STORE_OUTPUT = "compute_and_store_output";
    /** mamba/kernel_checkpointing_ssu.cuh:939 */
    public static final String COMPUTE_AND_STORE_OUTPUT_SWAPPED = "compute_and_store_output_swapped";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:180 */
    public static final String COMPUTE_CB_2WARP = "compute_cb_2warp";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:242 */
    public static final String COMPUTE_CB_OLD_2WARP_2 = "compute_cb_old_2warp";
    /** mamba/kernel_checkpointing_ssu_common.cuh:625 */
    public static final String COMPUTE_CUMADT = "compute_cumAdt";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:164 */
    public static final String COMPUTE_CUMADT_PW = "compute_cumAdt_pw";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1313 */
    public static final String COMPUTE_DB_SCALING = "compute_dB_scaling";
    /** experimental/resserve/kext_utils.cuh:21 */
    public static final String COMPUTE_GROUP_MASK = "compute_group_mask";
    /** norm.cuh:913 */
    public static final String COMPUTE_LAYERNORM = "compute_layernorm";
    /** attention/mla_hopper.cuh:510 */
    public static final String COMPUTE_MLA_PV = "compute_mla_pv";
    /** attention/mla_hopper.cuh:440 */
    public static final String COMPUTE_MLA_QK = "compute_mla_qk";
    /** mamba/kernel_checkpointing_ssu.cuh:734 */
    public static final String COMPUTE_NO_WRITE_OUTPUT = "compute_no_write_output";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1069 */
    public static final String COMPUTE_NO_WRITE_OUTPUT_8BIT = "compute_no_write_output_8bit";
    /** mamba/kernel_checkpointing_ssu.cuh:1073 */
    public static final String COMPUTE_NO_WRITE_OUTPUT_SWAPPED = "compute_no_write_output_swapped";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:767 */
    public static final String COMPUTE_OUTPUT_8BIT = "compute_output_8bit";
    /** mamba/kernel_checkpointing_ssu_main.cuh:815 */
    public static final String COMPUTE_OUTPUT_AND_STORE = "compute_output_and_store";
    /** experimental/resserve/quant_utils.cuh:154 */
    public static final String COMPUTE_OUTPUT_SCALE_PRECISE = "compute_output_scale_precise";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/pv_gemm.cuh:120 */
    public static final String COMPUTE_PV_GEMM = "compute_pv_gemm";
    /** attention/prefill.cuh:1629 */
    public static final String COMPUTE_QK = "compute_qk";
    /** attention/mla.cuh:391 */
    public static final String COMPUTE_QK_ = "compute_qk_";
    /** attention/decode.cuh:858 */
    public static final String COMPUTE_QK_AND_UPDATE_LOCAL_STAT_MLA = "compute_qk_and_update_local_stat_mla";
    /** attention/prefill.cuh:1805 */
    public static final String COMPUTE_QK_FP4_ROPE = "compute_qk_fp4_rope";
    /** attention/prefill.cuh:1543 */
    public static final String COMPUTE_QK_FP8 = "compute_qk_fp8";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:61 */
    public static final String COMPUTE_QK_GEMM = "compute_qk_gemm";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:81 */
    public static final String COMPUTE_QK_ROPE = "compute_qk_rope";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:104 */
    public static final String COMPUTE_QK_ROPE_SWAPAB = "compute_qk_rope_swapab";
    /** attention/prefill.cuh:1165 */
    public static final String COMPUTE_ROPE_FREQ = "compute_rope_freq";
    /** experimental/resserve/quant_utils.cuh:134 */
    public static final String COMPUTE_SF_FROM_MAX = "compute_sf_from_max";
    /** attention/prefill.cuh:2188 */
    public static final String COMPUTE_SFM_V = "compute_sfm_v";
    /** gemm/group_gemm_fp8_groupwise_sm100.cuh:31 */
    public static final String COMPUTE_SM100_CUTLASS_GROUP_GEMM_ARGS = "compute_sm100_cutlass_group_gemm_args";
    /** gemm/group_gemm_fp8_groupwise_sm120.cuh:40 */
    public static final String COMPUTE_SM120_CUTLASS_GROUP_GEMM_ARGS = "compute_sm120_cutlass_group_gemm_args";
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:44 */
    public static final String COMPUTE_SM120_CUTLASS_NVFP4_GROUP_GEMM_ARGS = "compute_sm120_cutlass_nvfp4_group_gemm_args";
    /** experimental/resserve/quant_utils.cuh:294 */
    public static final String COMPUTE_TILED_SF_OFFSET = "compute_tiled_sf_offset";
    /** comm/trtllm_allreduce_fusion.cuh:43 */
    public static final String COMPUTE_UE8M0_SCALE = "compute_ue8m0_scale";
    /** comm/pcie_ipc_all_reduce.cuh:2159 */
    public static final String COMPUTE_WORKSPACE_LAYOUT = "compute_workspace_layout";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1561 */
    public static final String COMPUTE_Z_GATING = "compute_z_gating";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1956 */
    public static final String COMPUTE_Z_GATING_SWAPPED = "compute_z_gating_swapped";
    /** gemm/bf16_gemm_cutlass_template.h:196 */
    public static final String CONFIG = "config";
    /** comm/trtllm_allreduce.cuh:1452 */
    public static final String CONFIGURATIONSUPPORTED = "configurationSupported";
    /** attention/sparse_mla_sm120/execution/kernel_launch.cuh:11 */
    public static final String CONFIGURE_DYNAMIC_SMEM_PER_DEVICE = "configure_dynamic_smem_per_device";
    /** mamba/kernel_selective_state_update_stp.cuh:54 */
    public static final String CONFLICT_FREE_COLUMN = "conflict_free_column";
    /** experimental/resserve/kext_pack8.cuh:10 */
    public static final String CPPCONST = "const";
    /** colonels/fused_moe_helpers.cuh:51 */
    public static final String CONST_CEIL = "const_ceil";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:25 */
    public static final String CONSTANTS = "constants";
    /** mhc/mhc_pre_glm/compact_t256.cuh:91 */
    public static final String CONSTEXPR = "constexpr";
    /** megamoe/detail/common.cuh:207 */
    public static final String CONSTEXPR_ALIGN = "constexpr_align";
    /** megamoe/detail/common.cuh:197 */
    public static final String CONSTEXPR_CEIL_DIV = "constexpr_ceil_div";
    /** megamoe/detail/common.cuh:212 */
    public static final String CONSTEXPR_MIN = "constexpr_min";
    /** mamba/kernel_selective_state_update_stp.cuh:901 */
    public static final String CONSUMER_FUNC_HORIZONTAL = "consumer_func_horizontal";
    /** mamba/kernel_selective_state_update_stp.cuh:464 */
    public static final String CONSUMER_FUNC_VERTICAL = "consumer_func_vertical";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:73 */
    public static final String CONSUMER_RELEASE = "consumer_release";
    /** fused_moe/bf16_moe_decode_sm103.cuh:204 */
    public static final String CONSUMER_SYNC = "consumer_sync";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:58 */
    public static final String CONSUMER_TRY_WAIT = "consumer_try_wait";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:62 */
    public static final String CONSUMER_WAIT = "consumer_wait";
    /** fused_moe/bf16_moe_decode_sm103.cuh:271 */
    public static final String CONSUMERS_DONE_WITH_DEVICE_STATE = "consumers_done_with_device_state";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_convert.cuh:40 */
    public static final String CONVERT = "convert";
    /** mamba/conversion.cuh:74 */
    public static final String CONVERTANDSTORE = "convertAndStore";
    /** mamba/ssu_mtp_common.cuh:127 */
    public static final String CONVERTANDSTORESRHORIZONTAL = "convertAndStoreSRHorizontal";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:145 */
    public static final String CONVERTANDSTORESRVERTICAL = "convertAndStoreSRVertical";
    /** trtllm/fmha/kernelUtils.h:80 */
    public static final String CONVERTANDSTORETOGMEM = "convertAndStoreToGmem";
    /** mamba/conversion.cuh:261 */
    public static final String CONVERTSRANDSTORE = "convertSRAndStore";
    /** trtllm/fmha/kernelUtils.h:121 */
    public static final String CONVERTTOFLOATANDACCUMULATE = "convertToFloatAndAccumulate";
    /** comm/mixed_comm.cuh:98 */
    public static final String CONVERT_DTYPE = "convert_dtype";
    /** trtllm/fmha/kernelUtils.h:37 */
    public static final String CONVERT_FLOAT2_TO_BFLOAT16 = "convert_float2_to_bfloat16";
    /** trtllm/fmha/kernelUtils.h:31 */
    public static final String CONVERT_FLOAT2_TO_HALF = "convert_float2_to_half";
    /** trtllm/fmha/kernelUtils.h:43 */
    public static final String CONVERT_FLOAT4_TO_E4M3 = "convert_float4_to_e4m3";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1388 */
    public static final String CONVERT_FRAG = "convert_frag";
    /** comm/ulysses_lowp.cuh:143 */
    public static final String CONVERT_FROM_FLOAT = "convert_from_float";
    /** attention/hopper/utils.cuh:102 */
    public static final String CONVERT_LAYOUT_ACC_AREGS = "convert_layout_acc_Aregs";
    /** attention/hopper/utils.cuh:116 */
    public static final String CONVERT_LAYOUT_ACC_AREGS_FP8 = "convert_layout_acc_Aregs_fp8";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:170 */
    public static final String CONVERT_LAYOUT_ACC_AREGS_SM80 = "convert_layout_acc_Aregs_sm80";
    /** attention/hopper/utils.cuh:90 */
    public static final String CONVERT_LAYOUT_ACC_ROWCOL = "convert_layout_acc_rowcol";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:88 */
    public static final String CONVERT_RAW = "convert_raw";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:59 */
    public static final String CONVERT_REGISTERS = "convert_registers";
    /** attention/mla_hopper.cuh:772 */
    public static final String CONVERT_S_TO_P = "convert_s_to_p";
    /** attention/sm120/nvfp4_attention_sm120/utils/layout.cuh:33 */
    public static final String CONVERT_TO_CONVERSION_LAYOUT = "convert_to_conversion_layout";
    /** comm/ulysses_lowp.cuh:131 */
    public static final String CONVERT_TO_FLOAT = "convert_to_float";
    /** attention/sm120/nvfp4_attention_sm120/utils/layout.cuh:24 */
    public static final String CONVERT_TO_REDUCTION_LAYOUT = "convert_to_reduction_layout";
    /** attention/hopper/utils.cuh:143 */
    public static final String CONVERT_TYPE = "convert_type";
    /** norm/fused_dit_layernorm.cuh:786 */
    public static final String CONVERTER_2 = "converter";
    /** attention/sm120/nvfp4_attention_sm120/utils/copy.cuh:26 */
    public static final String COPY = "copy";
    /** comm/trtllm_mnnvl_allreduce.cuh:625 */
    public static final String COPYF4 = "copyF4";
    /** comm/mixed_comm.cuh:23 */
    public static final String COPY_DATA = "copy_data";
    /** comm/pcie_ipc_all_gather.cuh:305 */
    public static final String COPY_ENGINE_FLAG_WORD = "copy_engine_flag_word";
    /** comm/pcie_ipc_all_gather.cuh:310 */
    public static final String COPY_ENGINE_PAIR_BARRIER_KERNEL = "copy_engine_pair_barrier_kernel";
    /** comm/pcie_ipc_all_gather.cuh:331 */
    public static final String COPY_ENGINE_RETIRE_KERNEL = "copy_engine_retire_kernel";
    /** comm/pcie_ipc_all_gather.cuh:300 */
    public static final String COPY_ENGINE_SIGNAL_BASE = "copy_engine_signal_base";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/qk_gemm.cuh:48 */
    public static final String COPY_K_BLOCK = "copy_k_block";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:20 */
    public static final String COPY_MMA_OPERAND = "copy_mma_operand";
    /** attention/qsa_sparse_paged.cuh:259 */
    public static final String COPY_NVFP4 = "copy_nvfp4";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:602 */
    public static final String COPY_PRE_QUANT_SCALE_TILE_ASYNC_DYN = "copy_pre_quant_scale_tile_async_dyn";
    /** attention/qsa_sparse_paged.cuh:197 */
    public static final String COPY_ROWS = "copy_rows";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/pv_gemm.cuh:57 */
    public static final String COPY_V_BLOCK = "copy_v_block";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:32 */
    public static final String COPY_WITH_BOUNDS_CHECK = "copy_with_bounds_check";
    /** attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:87 */
    public static final String COPY_WITH_LIMIT = "copy_with_limit";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:156 */
    public static final String COPY_WITH_PREDICATE = "copy_with_predicate";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:528 */
    public static final String COPY_X_TILE_ASYNC_DYN = "copy_x_tile_async_dyn";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:906 */
    public static final String CORRECTION = "correction";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:1099 */
    public static final String CORRECTION_EMPTY = "correction_empty";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:737 */
    public static final String CORRECTION_EPILOGUE = "correction_epilogue";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:827 */
    public static final String CORRECTION_RESCALE = "correction_rescale";
    /** attention/scheduler.cuh:992 */
    public static final String COST_FUNCTION = "cost_function";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:39 */
    public static final String COUNT = "count";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:62 */
    public static final String CP16 = "cp16";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:69 */
    public static final String CP16Z = "cp16z";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2237 */
    public static final String CP_ASYNC16 = "cp_async16";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:458 */
    public static final String CP_ASYNC8 = "cp_async8";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:44 */
    public static final String CP_ASYNC_16B = "cp_async_16B";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:49 */
    public static final String CP_ASYNC_16B_L2 = "cp_async_16B_l2";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:34 */
    public static final String CP_ASYNC_4B = "cp_async_4B";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:39 */
    public static final String CP_ASYNC_8B = "cp_async_8B";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:519 */
    public static final String CP_ASYNC_ACTIVATION16 = "cp_async_activation16";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:489 */
    public static final String CP_ASYNC_ARRIVE = "cp_async_arrive";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:64 */
    public static final String CP_ASYNC_BULK_G2S = "cp_async_bulk_g2s";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:75 */
    public static final String CP_ASYNC_BULK_G2S_L2HINT = "cp_async_bulk_g2s_l2hint";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:88 */
    public static final String CP_ASYNC_BULK_PREFETCH_L2 = "cp_async_bulk_prefetch_l2";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:91 */
    public static final String CP_ASYNC_BULK_PREFETCH_L2_HINT = "cp_async_bulk_prefetch_l2_hint";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:54 */
    public static final String CP_ASYNC_COMMIT = "cp_async_commit";
    /** colonels/fused_moe_helpers.cuh:1116 */
    public static final String CP_ASYNC_MBARRIER_ARRIVE = "cp_async_mbarrier_arrive";
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:100 */
    public static final String CP_ASYNC_STATE_COOPERATIVE = "cp_async_state_cooperative";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:2246 */
    public static final String CP_ASYNC_WAIT = "cp_async_wait";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:56 */
    public static final String CP_ASYNC_WAIT_ALL = "cp_async_wait_all";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:57 */
    public static final String CP_ASYNC_WAIT_GROUP = "cp_async_wait_group";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:509 */
    public static final String CP_ASYNC_WEIGHT16 = "cp_async_weight16";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:100 */
    public static final String CP_COMMIT = "cp_commit";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:101 */
    public static final String CP_WAIT = "cp_wait";
    /** mhc/mhc_pre_glm/compact_t256.cuh:52 */
    public static final String CPA16 = "cpa16";
    /** mhc/mhc_pre_glm/compact_t256.cuh:57 */
    public static final String CPA_COMMIT = "cpa_commit";
    /** mhc/mhc_pre_glm/compact_t256.cuh:58 */
    public static final String CPA_WAIT0 = "cpa_wait0";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:96 */
    public static final String CPASYNC16 = "cpasync16";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:73 */
    public static final String CPCOMMIT = "cpcommit";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:74 */
    public static final String CPWAIT = "cpwait";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:104 */
    public static final String CREATE_L2_EVICT_FIRST_POLICY = "create_l2_evict_first_policy";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:111 */
    public static final String CREATE_L2_EVICT_LAST_POLICY = "create_l2_evict_last_policy";
    /** megamoe/scheduler.cuh:431 */
    public static final String CREATE_TASK = "create_task";
    /** comm/pcie_ipc_all_reduce.cuh:2306 */
    public static final String CTA = "cta";
    /** comm/trtllm_mnnvl_allreduce.cuh:304 */
    public static final String CTAARRIVE = "ctaArrive";
    /** attention/scheduler.cuh:1108 */
    public static final String CTA_COST_HEAP = "cta_cost_heap";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:61 */
    public static final String CTA_RANK = "cta_rank";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1260 */
    public static final String CTAS_PER_SM = "ctas_per_sm";
    /** comm/allreduce_fusion_ws2_specialized.cuh:663 */
    public static final String CTL_OFFSET = "ctl_offset";
    /** trtllm/common.h:43 */
    public static final String CUERRCHECK_ = "cuErrCheck_";
    /** attention/qsa_sparse_paged.cuh:851 */
    public static final String CUDAFUNCSETATTRIBUTE = "cudaFuncSetAttribute";
    /** mla_kv_pack_fp8.cuh:161 */
    public static final String CUDAGETLASTERROR = "cudaGetLastError";
    /** fused_moe/da_moe.cuh:144 */
    public static final String CUDAGRAPHADDKERNELNODE = "cudaGraphAddKernelNode";
    /** fused_moe/da_moe.cuh:107 */
    public static final String CUDAGRAPHADDNODE = "cudaGraphAddNode";
    /** fused_moe/da_moe.cuh:109 */
    public static final String CUDAGRAPHADDNODE_V2 = "cudaGraphAddNode_v2";
    /** fused_moe/da_moe.cuh:195 */
    public static final String CUDAGRAPHGETEDGES = "cudaGraphGetEdges";
    /** fused_moe/da_moe.cuh:205 */
    public static final String CUDAGRAPHNODEGETDEPENDENCIES = "cudaGraphNodeGetDependencies";
    /** topk.cuh:2078 */
    public static final String CUDALAUNCHKERNEL = "cudaLaunchKernel";
    /** comm/pcie_ipc_all_reduce.cuh:2260 */
    public static final String CUDALAUNCHKERNELEX = "cudaLaunchKernelEx";
    /** comm/allreduce_fusion_ws2_specialized.cuh:673 */
    public static final String CUDAMEMSETASYNC = "cudaMemsetAsync";
    /** attention/qsa_sparse_paged.cuh:860 */
    public static final String CUDAOCCUPANCYMAXACTIVEBLOCKSPERMULTIPROCESSOR = "cudaOccupancyMaxActiveBlocksPerMultiprocessor";
    /** fused_moe/da_moe.cuh:94 */
    public static final String CUDASTREAMGETCAPTUREINFO = "cudaStreamGetCaptureInfo";
    /** fused_moe/da_moe.cuh:97 */
    public static final String CUDASTREAMGETCAPTUREINFO_V3 = "cudaStreamGetCaptureInfo_v3";
    /** fused_moe/da_moe.cuh:184 */
    public static final String CUDASTREAMUPDATECAPTUREDEPENDENCIES = "cudaStreamUpdateCaptureDependencies";
    /** fused_moe/da_moe.cuh:187 */
    public static final String CUDASTREAMUPDATECAPTUREDEPENDENCIES_V2 = "cudaStreamUpdateCaptureDependencies_v2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:286 */
    public static final String CUDA_ABS = "cuda_abs";
    /** comm/trtllm_moe_allreduce_fusion.cuh:38 */
    public static final String CUDA_CAST = "cuda_cast";
    /** trtllm/common/cudaTypeUtils.cuh:578 */
    public static final String CUDA_CLAMP = "cuda_clamp";
    /** comm/vllm_custom_all_reduce.cuh:17 */
    public static final String CUDA_ERROR = "cuda_error";
    /** comm/rdma_moe_alltoall/kernels/launch.cuh:38 */
    public static final String CUDA_EXCEPTION = "cuda_exception";
    /** comm/trtllm_moe_allreduce_fusion.cuh:325 */
    public static final String CUDA_MAX = "cuda_max";
    /** trtllm/common/cudaTypeUtils.cuh:552 */
    public static final String CUDA_MIN = "cuda_min";
    /** trtllm/common/cudaTypeUtils.cuh:485 */
    public static final String CUDA_SUM = "cuda_sum";
    /** fast_topk_clusters_exact.cuh:32 */
    public static final String CUM_SUM = "cum_sum";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:19 */
    public static final String CURRENT = "current";
    /** comm/trtllm_allreduce.cuh:1702 */
    public static final String CUSTOMALLREDUCE_2 = "customAllReduce";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_gather.cuh:33 */
    public static final String CUTE_GATHER_TILE = "cute_gather_tile";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:41 */
    public static final String CUTE_MMA_NVFP4 = "cute_mma_nvfp4";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_gather.cuh:13 */
    public static final String CUTE_PAGE_LOCATION = "cute_page_location";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:83 */
    public static final String CUTE_PV_NVFP4 = "cute_pv_nvfp4";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:52 */
    public static final String CUTE_QK_NVFP4 = "cute_qk_nvfp4";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:54 */
    public static final String CUTE_QUANTIZE_PREFILL_GROUP16 = "cute_quantize_prefill_group16";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:70 */
    public static final String CUTE_QUANTIZE_PREFILL_Q_NVFP4_TO_SMEM = "cute_quantize_prefill_q_nvfp4_to_smem";
    /** cutlass_utils.cuh:51 */
    public static final String CUTLASS_DTYPE = "cutlass_dtype";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:241 */
    public static final String CVT2 = "cvt2";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:264 */
    public static final String CVT4 = "cvt4";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:136 */
    public static final String CVT8 = "cvt8";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:167 */
    public static final String CVT8BF = "cvt8bf";
    /** mhc/mhc_pre_glm/compact_t256.cuh:79 */
    public static final String CVT_BF2 = "cvt_bf2";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1036 */
    public static final String CVT_E2M1X8 = "cvt_e2m1x8";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:41 */
    public static final String CVT_E4M3X2_TO_F16X2 = "cvt_e4m3x2_to_f16x2";
    /** attention/sparse_mla_sm120/arch/common.cuh:99 */
    public static final String CVT_E4M3X4 = "cvt_e4m3x4";
    /** attention/sparse_mla_sm120/arch/common.cuh:108 */
    public static final String CVT_E4M3X4_RESIDUAL = "cvt_e4m3x4_residual";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:198 */
    public static final String CVT_H2_F8X2 = "cvt_h2_f8x2";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:58 */
    public static final String CVT_HI = "cvt_hi";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:55 */
    public static final String CVT_LO = "cvt_lo";
    /** mla_kv_pack_fp8.cuh:57 */
    public static final String CVT_OCTET_SATFINITE = "cvt_octet_satfinite";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:303 */
    public static final String CVT_QUANT_GET_SF_OUT_OFFSET = "cvt_quant_get_sf_out_offset";
    /** comm/trtllm_moe_allreduce_fusion.cuh:466 */
    public static final String CVT_QUANT_TO_FP4_GET_SF_OUT_OFFSET = "cvt_quant_to_fp4_get_sf_out_offset";
    /** experimental/resserve/kext_utils.cuh:37 */
    public static final String CVT_RESIDUE_DATA_GET_OFFSET = "cvt_residue_data_get_offset";
    /** experimental/resserve/kext_utils.cuh:74 */
    public static final String CVT_RESIDUE_SF_GET_OFFSET = "cvt_residue_sf_get_offset";
    /** mamba/conversion.cuh:454 */
    public static final String CVT_RNI_SAT_S8 = "cvt_rni_sat_s8";
    /** mamba/conversion.cuh:304 */
    public static final String CVT_RS_E4M3_COLD_GENERIC = "cvt_rs_e4m3_cold_generic";
    /** mamba/conversion.cuh:380 */
    public static final String CVT_RS_E4M3_SW = "cvt_rs_e4m3_sw";
    /** mamba/conversion.cuh:425 */
    public static final String CVT_RS_E4M3X4_F32 = "cvt_rs_e4m3x4_f32";
    /** mamba/conversion.cuh:217 */
    public static final String CVT_RS_F16_F32 = "cvt_rs_f16_f32";
    /** mamba/conversion.cuh:188 */
    public static final String CVT_RS_F16_SW = "cvt_rs_f16_sw";
    /** mamba/conversion.cuh:212 */
    public static final String CVT_RS_F16X2_F32 = "cvt_rs_f16x2_f32";
    /** mamba/conversion.cuh:472 */
    public static final String CVT_RS_SAT_S8 = "cvt_rs_sat_s8";
    /** mamba/conversion.cuh:494 */
    public static final String CVT_RS_SAT_S8X4_F32 = "cvt_rs_sat_s8x4_f32";
    /** comm/trtllm_moe_allreduce_fusion.cuh:583 */
    public static final String CVT_WARP_FP16_TO_FP4 = "cvt_warp_fp16_to_fp4";
    /** experimental/resserve/quant_utils.cuh:207 */
    public static final String CVT_WARP_FP16_TO_FP4_MEXT_R1_FAST16 = "cvt_warp_fp16_to_fp4_mext_r1_fast16";
    /** experimental/resserve/kext_pack8.cuh:81 */
    public static final String CVT_WARP_FP16_TO_FP4_PACK8_R0125 = "cvt_warp_fp16_to_fp4_pack8_r0125";
    /** experimental/resserve/kext_pack8.cuh:142 */
    public static final String CVT_WARP_FP16_TO_FP4_PACK8_R025 = "cvt_warp_fp16_to_fp4_pack8_r025";
    /** experimental/resserve/kext_pack8.cuh:206 */
    public static final String CVT_WARP_FP16_TO_FP4_PACK8_R050 = "cvt_warp_fp16_to_fp4_pack8_r050";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:142 */
    public static final String CVTBF2 = "cvtbf2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:162 */
    public static final String CVTF8BF2 = "cvtf8bf2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:167 */
    public static final String CVTF8BF4 = "cvtf8bf4";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:117 */
    public static final String CVTH2E5 = "cvth2e5";
    /** attention/sparse_mla_sm120/common/d2_load_b.cuh:47 */
    public static final String D2_LOAD_B_FP8 = "d2_load_b_fp8";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:59 */
    public static final String DATA_OFFSET = "data_offset";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:48 */
    public static final String DATA_PREFIX_BYTES = "data_prefix_bytes";
    /** comm/pcie_ipc_all_reduce.cuh:623 */
    public static final String DEBUG_COMMIT_PER_BLOCK_EPOCH = "debug_commit_per_block_epoch";
    /** comm/pcie_ipc_all_reduce.cuh:860 */
    public static final String DEBUG_CROSS_READ_STALL = "debug_cross_read_stall";
    /** comm/allreduce_fusion_ws2_specialized.cuh:322 */
    public static final String DECODE2 = "decode2";
    /** attention/sparse_mla_sm120/compute/packed_to_bf16.cuh:8 */
    public static final String DECODE_E2M1_OR_E4M3_PAIR_BF16 = "decode_e2m1_or_e4m3_pair_bf16";
    /** attention/sparse_mla_sm120/compute/packed_to_bf16.cuh:22 */
    public static final String DECODE_E4M3_OR_UE8M0_SCALE_BF16 = "decode_e4m3_or_ue8m0_scale_bf16";
    /** megamoe/detail/fp4_decode.cuh:12 */
    public static final String DECODE_FP4_WORD = "decode_fp4_word";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:583 */
    public static final String DECODE_RUNTIME_TACTIC = "decode_runtime_tactic";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:98 */
    public static final String DECODE_SCRATCH_HEADS = "decode_scratch_heads";
    /** megamoe/mxfp4_dequant.cuh:132 */
    public static final String DECODE_TILE_ROW = "decode_tile_row";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:96 */
    public static final String DEDUCE_SMEM_LAYOUTSFKV = "deduce_smem_layoutSFKV";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:74 */
    public static final String DEDUCE_SMEM_LAYOUTSFQ = "deduce_smem_layoutSFQ";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:118 */
    public static final String DEDUCE_SMEM_LAYOUTSFVT = "deduce_smem_layoutSFVt";
    /** attention/mla_swa_sm90/device/combine.cuh:1 */
    public static final String DENSE_SWA_ROLES_SPLIT_COMBINE_KERNEL = "dense_swa_roles_split_combine_kernel";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:126 */
    public static final String DEQUANT_BRAIDED_QUAD = "dequant_braided_quad";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:163 */
    public static final String DEQUANT_BRAIDED_QUAD_ILP = "dequant_braided_quad_ilp";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:202 */
    public static final String DEQUANT_BRAIDED_QUAD_LUT_WINDOW = "dequant_braided_quad_lut_window";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:137 */
    public static final String DEQUANT_BRAIDED_SELECTOR_WORD = "dequant_braided_selector_word";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:293 */
    public static final String DEQUANT_F32 = "dequant_f32";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:296 */
    public static final String DEQUANT_MODE2_LOP3_RS_WORD_PAIR = "dequant_mode2_lop3_rs_word_pair";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:307 */
    public static final String DEQUANT_MODE2_LOP3_RS_WORD_PAIR_NOSHFL = "dequant_mode2_lop3_rs_word_pair_noshfl";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:56 */
    public static final String DEQUANT_MODE2_LOP3_TWO_ROWS_LUT_WINDOW = "dequant_mode2_lop3_two_rows_lut_window";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:52 */
    public static final String DEQUANT_MODE2_LOP3_WORD = "dequant_mode2_lop3_word";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:42 */
    public static final String DEQUANT_MODE2_NIBBLE_ROW_REGS = "dequant_mode2_nibble_row_regs";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:35 */
    public static final String DEQUANT_MODE2_NIBBLE_WORD = "dequant_mode2_nibble_word";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:45 */
    public static final String DEQUANT_MODE2_RS_WORD_PAIR = "dequant_mode2_rs_word_pair";
    /** megamoe/nvfp4_dequant.cuh:89 */
    public static final String DEQUANT_NVFP4_TO_FP8_PAIR_WITH_LUT = "dequant_nvfp4_to_fp8_pair_with_lut";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:121 */
    public static final String DEQUANT_RS_WORD_PAIR = "dequant_rs_word_pair";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:232 */
    public static final String DEQUANT_SMEM_B_FROM_PACKED_BRAIDED_LUT_WINDOW = "dequant_smem_b_from_packed_braided_lut_window";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:68 */
    public static final String DEQUANT_SMEM_B_FROM_PACKED_MODE2_NIBBLE = "dequant_smem_b_from_packed_mode2_nibble";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:86 */
    public static final String DEQUANT_SMEM_B_FROM_PACKED_MODE2_NIBBLE_SPLIT_M = "dequant_smem_b_from_packed_mode2_nibble_split_m";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:222 */
    public static final String DEQUANT_SMEM_B_INPLACE_TWO_ROWS_MODE2_LOP3 = "dequant_smem_b_inplace_two_rows_mode2_lop3";
    /** megamoe/mxfp4_dequant.cuh:158 */
    public static final String DEQUANT_WORD = "dequant_word";
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:203 */
    public static final String DEQUANTIZE = "dequantize";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:30 */
    public static final String DEQUANTIZE_DISPATCH_RECV = "dequantize_dispatch_recv";
    /** attention/sparse_mla_sm120/arch/common.cuh:58 */
    public static final String DEQUANTIZE_E4M3_BYTE = "dequantize_e4m3_byte";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:28 */
    public static final String DEQUANTIZE_FP8_TO_BF16 = "dequantize_fp8_to_bf16";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:23 */
    public static final String DEQUANTIZE_NVFP4_TO_BF16 = "dequantize_nvfp4_to_bf16";
    /** mamba/kernel_checkpointing_ssu_main.cuh:727 */
    public static final String DERIVE_HEAD = "derive_head";
    /** gemm/bmm_fp8.cuh:366 */
    public static final String DESC = "desc";
    /** gemm/bmm_fp8.cuh:79 */
    public static final String DESCRIPTOR = "descriptor";
    /** comm/trtllm_allreduce.cuh:132 */
    public static final String DESERIALIZE = "deserialize";
    /** utils.cuh:597 */
    public static final String DIM2_OFFSET = "dim2_offset";
    /** attention/blackwell/kernel/sm100_fmha_mla_reduction.hpp:80 */
    public static final String DIM3 = "dim3";
    /** utils.cuh:602 */
    public static final String DIM3_OFFSET = "dim3_offset";
    /** utils.cuh:608 */
    public static final String DIM4_OFFSET = "dim4_offset";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:672 */
    public static final String DIMBLOCK = "dimBlock";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:676 */
    public static final String DIMGRID = "dimGrid";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:39 */
    public static final String DISPATCH = "dispatch";
    /** mamba/invoke_selective_state_update_mtp.cuh:30 */
    public static final String DISPATCHCTASPERHEAD = "dispatchCtasPerHead";
    /** mamba/common.cuh:106 */
    public static final String DISPATCHDIMDSTATE = "dispatchDimDstate";
    /** mamba/common.cuh:156 */
    public static final String DISPATCHDIMDSTATETOKENS = "dispatchDimDstateTokens";
    /** gemm/bf16_gemm_cutlass_template.h:53 */
    public static final String DISPATCHGEMMCLUSTERSHAPESM100 = "dispatchGemmClusterShapeSm100";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:80 */
    public static final String DISPATCHGENERICFP4GEMMKERNELLAUNCHER = "dispatchGenericFp4GemmKernelLauncher";
    /** gemm/mxfp8_gemm_cutlass_template.h:106 */
    public static final String DISPATCHMXFP8XMXFP8GEMMCTASHAPESM100 = "dispatchMXFP8xMXFP8GemmCTAShapeSm100";
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:45 */
    public static final String DISPATCHMXFP8XMXFP8GEMMCTASHAPESM120 = "dispatchMXFP8xMXFP8GemmCTAShapeSm120";
    /** gemm/mxfp8_gemm_cutlass_template.h:43 */
    public static final String DISPATCHMXFP8XMXFP8GEMMCLUSTERSHAPESM100 = "dispatchMXFP8xMXFP8GemmClusterShapeSm100";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:245 */
    public static final String DISPATCHNVFP4XNVFP4GEMMCTASHAPESM100 = "dispatchNVFP4xNVFP4GemmCTAShapeSm100";
    /** gemm/fp4_gemm_cutlass_template_sm120.h:112 */
    public static final String DISPATCHNVFP4XNVFP4GEMMCTASHAPESM120 = "dispatchNVFP4xNVFP4GemmCTAShapeSm120";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:107 */
    public static final String DISPATCHNVFP4XNVFP4GEMMCLUSTERSHAPESM100 = "dispatchNVFP4xNVFP4GemmClusterShapeSm100";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:176 */
    public static final String DISPATCHNVFP4XNVFP4GEMMCLUSTERSHAPESM103 = "dispatchNVFP4xNVFP4GemmClusterShapeSm103";
    /** gemm/fp4_gemm_cutlass_template_sm120.h:48 */
    public static final String DISPATCHNVFP4XNVFP4GEMMCLUSTERSHAPESM120 = "dispatchNVFP4xNVFP4GemmClusterShapeSm120";
    /** mamba/common.cuh:137 */
    public static final String DISPATCHRATIO = "dispatchRatio";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1259 */
    public static final String DISPATCHROUTINGPOLICY = "dispatchRoutingPolicy";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1001 */
    public static final String DISPATCHTIERPAIRS = "dispatchTierPairs";
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:143 */
    public static final String DISPATCHTOARCH = "dispatchToArch";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:1000 */
    public static final String DISPATCH_BARRIERS = "dispatch_barriers";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:287 */
    public static final String DISPATCH_DOTS3_SWA_SG = "dispatch_dots3_swa_sg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:309 */
    public static final String DISPATCH_DSV41_SG = "dispatch_dsv41_sg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:338 */
    public static final String DISPATCH_DSV4_DUAL = "dispatch_dsv4_dual";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:322 */
    public static final String DISPATCH_DSV4_SINGLE = "dispatch_dsv4_single";
    /** mamba/launch_checkpointing_ssu.cuh:33 */
    public static final String DISPATCH_HEADS_PER_CTA = "dispatch_heads_per_cta";
    /** norm.cuh:1114 */
    public static final String DISPATCH_LAYERNORM_TYPE = "dispatch_layernorm_type";
    /** norm.cuh:1079 */
    public static final String DISPATCH_LAYERNORM_TYPE_SQUARE_METHOD = "dispatch_layernorm_type_square_method";
    /** mamba/launch_checkpointing_ssu.cuh:46 */
    public static final String DISPATCH_PRECOMPUTE_NUM_WARPS = "dispatch_precompute_num_warps";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:552 */
    public static final String DISPATCH_STAGES = "dispatch_stages";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem_persistent.cuh:677 */
    public static final String DISPATCH_STAGES_IMPL = "dispatch_stages_impl";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:265 */
    public static final String DISPATCH_V32_MG = "dispatch_v32_mg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:253 */
    public static final String DISPATCH_V32_SG = "dispatch_v32_sg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:242 */
    public static final String DISPATCH_V32_SWAPAB = "dispatch_v32_swapab";
    /** norm/ln_silu_headers.cuh:1351 */
    public static final String DIV = "div";
    /** trtllm/common.h:204 */
    public static final String DIVUP = "divUp";
    /** trtllm/fused_moe/RoutingKernel.cuh:162 */
    public static final String DIVUPLOG2 = "divUpLog2";
    /** trtllm/fused_moe/RoutingKernel.cuh:169 */
    public static final String DIVUPMULLOG2 = "divUpMulLog2";
    /** trtllm/fused_moe/RoutingKernel.cuh:188 */
    public static final String DIVUPMULTILEN = "divUpMulTileN";
    /** trtllm/fused_moe/RoutingKernel.cuh:182 */
    public static final String DIVUPTILEN = "divUpTileN";
    /** fastdiv.cuh:32 */
    public static final String DIVMOD = "divmod";
    /** trtllm/common/cudaUtils.h:125 */
    public static final String DOCHECKERROR = "doCheckError";
    /** attention/hopper/quantization/kernel_traits.cuh:150 */
    public static final String DO_TRANSPOSE = "do_transpose";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:64 */
    public static final String DOT16 = "dot16";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:117 */
    public static final String DOT16_MODE = "dot16_mode";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:99 */
    public static final String DOT16_NATIVE_GENERIC = "dot16_native_generic";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_smem.cuh:98 */
    public static final String DOWN_X_OFFSET = "down_x_offset";
    /** comm/vllm_custom_all_reduce.cuh:143 */
    public static final String DOWNCAST = "downcast";
    /** comm/vllm_custom_all_reduce.cuh:92 */
    public static final String DOWNCAST_S = "downcast_s";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:435 */
    public static final String DQ32 = "dq32";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:100 */
    public static final String DQ8 = "dq8";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:539 */
    public static final String DSM_ADDR = "dsm_addr";
    /** attention/mla_swa_sm90/device/mailbox.cuh:437 */
    public static final String DSM_DIRECT_ACCUM_M32_PV_S2 = "dsm_direct_accum_m32_pv_s2";
    /** attention/mla_swa_sm90/device/mailbox.cuh:142 */
    public static final String DSM_DIRECT_ACCUM_M32_QK_S2 = "dsm_direct_accum_m32_qk_s2";
    /** attention/mla_swa_sm90/device/mailbox.cuh:130 */
    public static final String DSM_DIRECT_ACCUM_M8_S3_SLICES = "dsm_direct_accum_m8_s3_slices";
    /** attention/mla_swa_sm90/device/mailbox.cuh:296 */
    public static final String DSM_DIRECT_ACCUM_PV_S2 = "dsm_direct_accum_pv_s2";
    /** attention/mla_swa_sm90/device/mailbox.cuh:546 */
    public static final String DSM_DIRECT_ACCUM_QK_S2 = "dsm_direct_accum_qk_s2";
    /** attention/mla_swa_sm90/device/mailbox.cuh:2 */
    public static final String DSM_ROW_DIRECT_M8_S3_SLICES = "dsm_row_direct_m8_s3_slices";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:614 */
    public static final String DSM_ST_ASYNC_F32X2 = "dsm_st_async_f32x2";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:606 */
    public static final String DSM_ST_ASYNC_U32 = "dsm_st_async_u32";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:549 */
    public static final String DSM_ST_F32 = "dsm_st_f32";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:556 */
    public static final String DSM_ST_F32X2 = "dsm_st_f32x2";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:545 */
    public static final String DSM_ST_U32 = "dsm_st_u32";
    /** comm/trtllm_allreduce_fusion.cuh:1467 */
    public static final String DYNAMIC_TOKEN_FP8_SCALE = "dynamic_token_fp8_scale";
    /** vec_dtypes.cuh:442 */
    public static final String E2M1_SIGN_BYTES = "e2m1_sign_bytes";
    /** comm/rdma_moe_alltoall/kernels/precision.cuh:50 */
    public static final String E2M1_TO_FP32_VEC = "e2m1_to_fp32_vec";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:45 */
    public static final String E2M1X2_CODE_TO_FLOAT2 = "e2m1x2_code_to_float2";
    /** attention/qsa_sparse_paged.cuh:302 */
    public static final String E2M1X8_PAIRS_TO_BF16X8_X2P120 = "e2m1x8_pairs_to_bf16x8_x2p120";
    /** vec_dtypes.cuh:485 */
    public static final String E2M1X8_TO_16BX8 = "e2m1x8_to_16bx8";
    /** vec_dtypes.cuh:466 */
    public static final String E2M1X8_TO_BF16X8 = "e2m1x8_to_bf16x8";
    /** attention/qsa_sparse_paged.cuh:282 */
    public static final String E2M1X8_TO_BF16X8_X2P120 = "e2m1x8_to_bf16x8_x2p120";
    /** vec_dtypes.cuh:453 */
    public static final String E2M1X8_TO_F16X8 = "e2m1x8_to_f16x8";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:32 */
    public static final String E4M3_BYTE_TO_FLOAT = "e4m3_byte_to_float";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:49 */
    public static final String E4M3X2_F16X2 = "e4m3x2_f16x2";
    /** attention/qsa_sparse_paged.cuh:318 */
    public static final String E4M3X4_TO_BF16X4_X2M120 = "e4m3x4_to_bf16x4_x2m120";
    /** norm/ln_silu_headers.cuh:322 */
    public static final String E8M0_TO_FLOAT = "e8m0_to_float";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:414 */
    public static final String ELECT_ONE = "elect_one";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:92 */
    public static final String ELECT_ONE_IN_GROUP = "elect_one_in_group";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:91 */
    public static final String ELECT_ONE_IN_WARP = "elect_one_in_warp";
    /** colonels/fused_moe_helpers.cuh:1316 */
    public static final String ELECT_SYNC = "elect_sync";
    /** attention/hopper/quantization/epilogue.cuh:200 */
    public static final String ELEM_LESS = "elem_less";
    /** exception.h:100 */
    public static final String EMIT = "emit";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1327 */
    public static final String EMIT_TRIVIAL_GENERAL = "emit_trivial_general";
    /** norm/ln_silu_headers.cuh:27 */
    public static final String ENABLE_IF = "enable_if";
    /** comm/allreduce_fusion_ws2_specialized.cuh:291 */
    public static final String ENCODE2 = "encode2";
    /** colonels/fused_moe_helpers.cuh:1412 */
    public static final String ENCODE_BF16_WEIGHT_MAP = "encode_bf16_weight_map";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:126 */
    public static final String ENCODE_RN_8BIT = "encode_rn_8bit";
    /** experimental/resserve/quant_utils.cuh:138 */
    public static final String ENCODE_SF_TO_FP8 = "encode_sf_to_fp8";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:567 */
    public static final String ENCODE_STATE_REPLAY_8BIT = "encode_state_replay_8bit";
    /** profiler.cuh:49 */
    public static final String ENCODE_TAG = "encode_tag";
    /** attention/mla_swa_sm90/config.cuh:125 */
    public static final String END = "end";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2323 */
    public static final String EPI_LOAD_PIPELINE = "epi_load_pipeline";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2329 */
    public static final String EPI_STORE_PIPELINE = "epi_store_pipeline";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:400 */
    public static final String EPILOGUE = "epilogue";
    /** comm/allreduce_fusion_ws2_specialized.cuh:664 */
    public static final String EPOCH_WORDS = "epoch_words";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:82 */
    public static final String EX2 = "ex2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:147 */
    public static final String EX2BF2 = "ex2bf2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:122 */
    public static final String EX2H2 = "ex2h2";
    /** megamoe/detail/ptx.cuh:26 */
    public static final String EXCHANGE = "exchange";
    /** mamba/kernel_checkpointing_ssu.cuh:217 */
    public static final String EXCHANGE_NTILE_STATE_STORE_GLOBAL = "exchange_ntile_state_store_global";
    /** attention/mla_swa_sm90/device/qk_sequence.cuh:14 */
    public static final String EXECUTE = "execute";
    /** attention/mla_swa_sm90/device/qk.cuh:13 */
    public static final String EXECUTE_QK_PROGRAM = "execute_qk_program";
    /** math.cuh:90 */
    public static final String EXP2_FMA_POLY = "exp2_fma_poly";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:755 */
    public static final String EXP2_SUM_AND_QUANTIZE = "exp2_sum_and_quantize";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:624 */
    public static final String EXP2_SUM_CHUNK = "exp2_sum_chunk";
    /** top_p_renorm_specialized.cuh:109 */
    public static final String EXP2I = "exp2i";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:59 */
    public static final String EXPECT = "expect";
    /** colonels/fused_moe_helpers.cuh:1157 */
    public static final String EXPECT_BYTES = "expect_bytes";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:265 */
    public static final String EXTRACT_REQUIRED_SCALE_FORMAT = "extract_required_scale_format";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:355 */
    public static final String F00 = "f00";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:356 */
    public static final String F01 = "f01";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:357 */
    public static final String F10 = "f10";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:358 */
    public static final String F11 = "f11";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:156 */
    public static final String F2BF2 = "f2bf2";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:151 */
    public static final String F2H2 = "f2h2";
    /** fused_moe/bf16_moe_decode_sm103.cuh:214 */
    public static final String F2KEY = "f2key";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:30 */
    public static final String F8_2 = "f8";
    /** comm/trtllm_moe_allreduce_fusion.cuh:294 */
    public static final String FABS = "fabs";
    /** norm/fused_dit_layernorm.cuh:51 */
    public static final String FADD = "fadd";
    /** norm/fused_dit_layernorm.cuh:30 */
    public static final String FADD2 = "fadd2";
    /** norm/ln_silu_headers.cuh:42 */
    public static final String FALSE_TYPE = "false_type";
    /** vec_dtypes.cuh:222 */
    public static final String FAST_DEQUANT_F8F16X4 = "fast_dequant_f8f16x4";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:244 */
    public static final String FAST_LOG2_CEIL = "fast_log2_ceil";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:238 */
    public static final String FAST_POW2 = "fast_pow2";
    /** megamoe/detail/common.cuh:234 */
    public static final String FAST_RCP = "fast_rcp";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:75 */
    public static final String FAST_RCP_APPROX = "fast_rcp_approx";
    /** fast_topk_clusters_exact.cuh:79 */
    public static final String FAST_TOPK_CUDA_V4 = "fast_topk_cuda_v4";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1583 */
    public static final String FDIV = "fdiv";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1673 */
    public static final String FENCE_ACQ_REL_GPU = "fence_acq_rel_gpu";
    /** comm/pcie_ipc_common.cuh:127 */
    public static final String FENCE_SYSTEM = "fence_system";
    /** megamoe/scheduler.cuh:192 */
    public static final String FETCH_EXPERT_RECV_COUNT = "fetch_expert_recv_count";
    /** megamoe/scheduler.cuh:126 */
    public static final String FETCH_NEXT_L1_BLOCK = "fetch_next_l1_block";
    /** megamoe/scheduler.cuh:140 */
    public static final String FETCH_NEXT_L2_BLOCK = "fetch_next_l2_block";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:253 */
    public static final String FETCH_NEXT_WORK = "fetch_next_work";
    /** norm/fused_dit_layernorm.cuh:44 */
    public static final String FFMA2 = "ffma2";
    /** vec_dtypes.cuh:731 */
    public static final String FILL = "fill";
    /** comm/mixed_comm_decl.cuh:200 */
    public static final String FILL_NEG_ZERO = "fill_neg_zero";
    /** comm/allreduce_fusion_ws2_specialized.cuh:640 */
    public static final String FILL_SENTINEL_KERNEL = "fill_sentinel_kernel";
    /** air_top_p.cuh:246 */
    public static final String FILTERANDHISTOGRAM = "filterAndHistogram";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:567 */
    public static final String FINALWEIGHT = "finalWeight";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:548 */
    public static final String FINALIZE = "finalize";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:1177 */
    public static final String FINALIZE_K = "finalize_k";
    /** attention/prefill.cuh:2309 */
    public static final String FINALIZE_M = "finalize_m";
    /** attention/mla.cuh:754 */
    public static final String FINALIZE_M_ = "finalize_m_";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:36 */
    public static final String FINALIZE_PLANNED_DISPATCH = "finalize_planned_dispatch";
    /** comm/rdma_moe_alltoall/gin_planned.cuh:56 */
    public static final String FINALIZE_PLANNED_DISPATCH_KERNEL = "finalize_planned_dispatch_kernel";
    /** norm/ln_silu_headers.cuh:1300 */
    public static final String FIND_DIVISOR = "find_divisor";
    /** norm/ln_silu_headers.cuh:537 */
    public static final String FIND_LARGEST_DIVISOR = "find_largest_divisor";
    /** norm/ln_silu_headers.cuh:1292 */
    public static final String FIND_LOG_2 = "find_log_2";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:603 */
    public static final String FIND_MAX_CHUNK = "find_max_chunk";
    /** attention/blackwell/kernel/fmha_options.hpp:37 */
    public static final String FIND_OPTION = "find_option";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1649 */
    public static final String FIND_PIVOT = "find_pivot";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1727 */
    public static final String FIND_PIVOT_ALLWARPS = "find_pivot_allwarps";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1769 */
    public static final String FIND_PIVOT_HIER_3_4 = "find_pivot_hier_3_4";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1685 */
    public static final String FIND_PIVOT_WARP0 = "find_pivot_warp0";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:217 */
    public static final String FIND_REQ = "find_req";
    /** attention/mla_swa_sm90/device/pv.cuh:167 */
    public static final String FINISH = "finish";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1173 */
    public static final String FIRST_ITEM = "first_item";
    /** trtllm/fmha/fmhaKernels.cuh:577 */
    public static final String FITSMULTICTASKVSCRATCH = "fitsMultiCtasKvScratch";
    /** comm/trtllm_mnnvl_allreduce.cuh:1070 */
    public static final String FLAG = "flag";
    /** comm/pcie_ipc_all_reduce.cuh:536 */
    public static final String FLAG_OFFSET = "flag_offset";
    /** attention/hopper/utils.cuh:48 */
    public static final String FLATTEN_1 = "flatten_1";
    /** comm/trtllm_moe_allreduce_fusion.cuh:252 */
    public static final String FLOAT22BF162 = "float22bf162";
    /** norm/fused_qk_rmsnorm_rope.cuh:187 */
    public static final String FLOAT2_TO_FP8_E4M3_PACKED = "float2_to_fp8_e4m3_packed";
    /** comm/pcie_ipc_all_reduce.cuh:343 */
    public static final String FLOAT2_TO_LANE = "float2_to_lane";
    /** norm/fused_qk_rmsnorm_rope.cuh:193 */
    public static final String FLOAT4_TO_FP8_E4M3_PACKED = "float4_to_fp8_e4m3_packed";
    /** norm/fused_qk_rmsnorm_rope.cuh:225 */
    public static final String FLOAT8_TO_FP8_E4M3_PACKED = "float8_to_fp8_e4m3_packed";
    /** attention/scheduler.cuh:1557 */
    public static final String FLOAT_ALLOCATOR = "float_allocator";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:43 */
    public static final String FLOAT_AS_UINT = "float_as_uint";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:38 */
    public static final String FLOAT_TO_E4M3_BYTE = "float_to_e4m3_byte";
    /** norm/ln_silu_headers.cuh:290 */
    public static final String FLOAT_TO_E8M0 = "float_to_e8m0";
    /** comm/ulysses_lowp.cuh:101 */
    public static final String FLOAT_TO_INT8_RN = "float_to_int8_rn";
    /** comm/trtllm_allreduce_fusion.cuh:859 */
    public static final String FLOAT_TO_UE8M0_CEIL = "float_to_ue8m0_ceil";
    /** comm/ulysses_lowp.cuh:84 */
    public static final String FLOATX4_TO_E4M3X4 = "floatx4_to_e4m3x4";
    /** comm/mixed_comm_decl.cuh:130 */
    public static final String FLOOR_DIV = "floor_div";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:99 */
    public static final String FMA = "fma";
    /** mhc/mhc_pre_glm/compact_t256.cuh:84 */
    public static final String FMA_BF2 = "fma_bf2";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:314 */
    public static final String FMA_F32 = "fma_f32";
    /** mamba/ssu_mtp_common.cuh:107 */
    public static final String FMA_F32X2 = "fma_f32x2";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:30 */
    public static final String FMA_WITH_INTERLEAVE = "fma_with_interleave";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:157 */
    public static final String FMABF2 = "fmabf2";
    /** norm/fused_dit_layernorm.cuh:62 */
    public static final String FMAF = "fmaf";
    /** norm/fused_dit_layernorm.cuh:58 */
    public static final String FMAF_RN = "fmaf_rn";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:127 */
    public static final String FMAH2 = "fmah2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:332 */
    public static final String FMAXF = "fmaxf";
    /** norm/fused_dit_layernorm.cuh:37 */
    public static final String FMUL2 = "fmul2";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1278 */
    public static final String FN = "fn";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:98 */
    public static final String FOLD4 = "fold4";
    /** megamoe/scheduler.cuh:208 */
    public static final String FOR_EACH_BLOCK = "for_each_block";
    /** megamoe/scheduler.cuh:229 */
    public static final String FOR_EACH_LINEAR1_BLOCK = "for_each_linear1_block";
    /** megamoe/scheduler.cuh:246 */
    public static final String FOR_EACH_LINEAR2_BLOCK = "for_each_linear2_block";
    /** fp16.h:25 */
    public static final String FP16_IEEE_FROM_FP32_VALUE = "fp16_ieee_from_fp32_value";
    /** fp16.h:47 */
    public static final String FP16_IEEE_TO_FP32_VALUE = "fp16_ieee_to_fp32_value";
    /** norm/ln_silu_headers.cuh:1503 */
    public static final String FP32TOE4M3 = "fp32ToE4M3";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:62 */
    public static final String FP32_EXPONENT_BYTE = "fp32_exponent_byte";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:73 */
    public static final String FP32_EXPONENT_BYTE_PAIR = "fp32_exponent_byte_pair";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:66 */
    public static final String FP32_FROM_EXPONENT_BYTE = "fp32_from_exponent_byte";
    /** comm/trtllm_allreduce_fusion.cuh:688 */
    public static final String FP32_PAIR_TO_E2M1 = "fp32_pair_to_e2m1";
    /** comm/trtllm_moe_allreduce_fusion.cuh:519 */
    public static final String FP32_VEC_TO_E2M1 = "fp32_vec_to_e2m1";
    /** math.cuh:102 */
    public static final String FP32_VEC_TO_E4M3 = "fp32_vec_to_e4m3";
    /** experimental/resserve/quant_utils.cuh:172 */
    public static final String FP32X16_TO_E2M1 = "fp32x16_to_e2m1";
    /** experimental/resserve/quant_utils.cuh:79 */
    public static final String FP32X8_TO_E2M1_WITH_DEQUANT = "fp32x8_to_e2m1_with_dequant";
    /** page.cuh:733 */
    public static final String FP8_PTH_BLOCK_MAX = "fp8_pth_block_max";
    /** page.cuh:763 */
    public static final String FP8_PTH_MAX_VALUE = "fp8_pth_max_value";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:181 */
    public static final String FP8X2 = "fp8x2";
    /** trtllm/common/cudaFp8Utils.h:234 */
    public static final String FP8X2_E4M3_TO_BFLOAT2 = "fp8x2_e4m3_to_bfloat2";
    /** trtllm/common/cudaFp8Utils.h:250 */
    public static final String FP8X2_E4M3_TO_HALF2 = "fp8x2_e4m3_to_half2";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:62 */
    public static final String FP8X2_TO_BF16X2 = "fp8x2_to_bf16x2";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:187 */
    public static final String FP8X4 = "fp8x4";
    /** trtllm/common/cudaFp8Utils.h:225 */
    public static final String FP8X4_E4M3_TO_BFLOAT2 = "fp8x4_e4m3_to_bfloat2";
    /** trtllm/common/cudaFp8Utils.h:241 */
    public static final String FP8X4_E4M3_TO_HALF2 = "fp8x4_e4m3_to_half2";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:54 */
    public static final String FP8X4_TO_BF16X4 = "fp8x4_to_bf16x4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:64 */
    public static final String FP8X4_TO_BF16X4_NATIVE = "fp8x4_to_bf16x4_native";
    /** frag_layout_swizzle.cuh:42 */
    public static final String FRAG_LAYOUT_SWIZZLE_16B_TO_4B = "frag_layout_swizzle_16b_to_4b";
    /** frag_layout_swizzle.cuh:55 */
    public static final String FRAG_LAYOUT_SWIZZLE_16B_TO_4B_TRANS = "frag_layout_swizzle_16b_to_4b_trans";
    /** frag_layout_swizzle.cuh:22 */
    public static final String FRAG_LAYOUT_SWIZZLE_16B_TO_8B = "frag_layout_swizzle_16b_to_8b";
    /** frag_layout_swizzle.cuh:30 */
    public static final String FRAG_LAYOUT_SWIZZLE_16B_TO_8B_TRANS = "frag_layout_swizzle_16b_to_8b_trans";
    /** attention/mla_swa_sm90/device/memory.cuh:23 */
    public static final String FRAGMENT_LOAD4 = "fragment_load4";
    /** attention/mla_swa_sm90/device/memory.cuh:31 */
    public static final String FRAGMENT_M0 = "fragment_m0";
    /** attention/mla_swa_sm90/device/memory.cuh:16 */
    public static final String FRAGMENT_STORE4 = "fragment_store4";
    /** comm/trtllm_mnnvl_allreduce.cuh:162 */
    public static final String FROMFLOAT = "fromFloat";
    /** mamba/conversion.cuh:64 */
    public static final String FROMFLOAT2 = "fromFloat2";
    /** comm/dcp_lse_reduce.cuh:114 */
    public static final String FROM_F32 = "from_f32";
    /** comm/pcie_ipc_all_reduce.cuh:279 */
    public static final String FROM_FLOAT = "from_float";
    /** norm/fused_dit_layernorm.cuh:65 */
    public static final String FRSQRT = "frsqrt";
    /** norm/fused_qk_rmsnorm_rope.cuh:320 */
    public static final String FUSEDQKNORMROPEKERNEL_2 = "fusedQKNormRopeKernel";
    /** comm/mixed_comm_decl.cuh:438 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_KERNEL = "fused_allreduce_allgather_kernel";
    /** comm/mixed_comm.cuh:2846 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_BYTES1_MULTI = "fused_allreduce_allgather_opt_bytes1_multi";
    /** comm/mixed_comm.cuh:2603 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_BYTES1_MULTICAST_SINGLE = "fused_allreduce_allgather_opt_bytes1_multicast_single";
    /** comm/mixed_comm.cuh:2736 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_BYTES1_UNICAST_SINGLE = "fused_allreduce_allgather_opt_bytes1_unicast_single";
    /** comm/mixed_comm.cuh:3092 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_BYTES2 = "fused_allreduce_allgather_opt_bytes2";
    /** comm/mixed_comm.cuh:2372 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_WAITS_MULTI = "fused_allreduce_allgather_opt_waits_multi";
    /** comm/mixed_comm.cuh:2298 */
    public static final String FUSED_ALLREDUCE_ALLGATHER_OPT_WAITS_SINGLE = "fused_allreduce_allgather_opt_waits_single";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:178 */
    public static final String FUSED_MOE_BF16_WGMMA_UP_DOWN_ACC_BODY = "fused_moe_bf16_wgmma_up_down_acc_body";
    /** comm/trtllm_moe_allreduce_fusion.cuh:817 */
    public static final String FUSED_OP = "fused_op";
    /** comm/mixed_comm_decl.cuh:443 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_KERNEL = "fused_reducescatter_allreduce_kernel";
    /** comm/mixed_comm.cuh:4060 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_BYTES1_MULTI = "fused_reducescatter_allreduce_opt_bytes1_multi";
    /** comm/mixed_comm.cuh:3814 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_BYTES1_MULTICAST_SINGLE = "fused_reducescatter_allreduce_opt_bytes1_multicast_single";
    /** comm/mixed_comm.cuh:3946 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_BYTES1_UNICAST_SINGLE = "fused_reducescatter_allreduce_opt_bytes1_unicast_single";
    /** comm/mixed_comm.cuh:4341 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_BYTES2 = "fused_reducescatter_allreduce_opt_bytes2";
    /** comm/mixed_comm.cuh:3518 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_WAITS_MULTI = "fused_reducescatter_allreduce_opt_waits_multi";
    /** comm/mixed_comm.cuh:3450 */
    public static final String FUSED_REDUCESCATTER_ALLREDUCE_OPT_WAITS_SINGLE = "fused_reducescatter_allreduce_opt_waits_single";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:329 */
    public static final String G = "g";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_nvfp4.cuh:144 */
    public static final String GEXTRA = "gExtra";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1237 */
    public static final String GATE_ITEM = "gate_item";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:114 */
    public static final String GATHER_2 = "gather";
    /** attention/qsa_sparse_paged.cuh:227 */
    public static final String GATHER_NVFP4 = "gather_nvfp4";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:58 */
    public static final String GATHER_REGISTERS = "gather_registers";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/gather.cuh:31 */
    public static final String GATHER_TILE = "gather_tile";
    /** topk.cuh:2994 */
    public static final String GCD = "gcd";
    /** mamba/kernel_checkpointing_ssu_common.cuh:60 */
    public static final String GDC_LAUNCH_DEPENDENTS = "gdc_launch_dependents";
    /** mamba/kernel_checkpointing_ssu_common.cuh:55 */
    public static final String GDC_WAIT = "gdc_wait";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:123 */
    public static final String GEMM = "gemm";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1740 */
    public static final String GEMM1 = "gemm1";
    /** fused_moe/bf16_moe_decode_sm103.cuh:428 */
    public static final String GEMM2 = "gemm2";
    /** fused_moe/bf16_moe_decode_sm103.cuh:524 */
    public static final String GEMM2_T1 = "gemm2_t1";
    /** attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:60 */
    public static final String GEMM_INTERLEAVED = "gemm_interleaved";
    /** attention/blackwell/collective/fmha_common.hpp:66 */
    public static final String GEMM_RESET_ZERO_ACC = "gemm_reset_zero_acc";
    /** attention/blackwell/collective/fmha_common.hpp:80 */
    public static final String GEMM_ZERO_ACC = "gemm_zero_acc";
    /** norm.cuh:923 */
    public static final String GENERALLAYERNORM = "generalLayerNorm";
    /** comm/pcie_ipc_common.cuh:120 */
    public static final String GENERATION_PENDING = "generation_pending";
    /** comm/pcie_ipc_all_reduce.cuh:200 */
    public static final String GENERATION_REACHED = "generation_reached";
    /** gemm/bf16_gemm_cutlass_template.h:46 */
    public static final String GENERICBF16GEMMKERNELLAUNCHERSM100 = "genericBf16GemmKernelLauncherSm100";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:51 */
    public static final String GENERICFP4GEMMKERNELLAUNCHER = "genericFp4GemmKernelLauncher";
    /** gemm/fp4_gemm_template_sm120.h:85 */
    public static final String GENERICFP4GEMMKERNELLAUNCHERSTREAMK = "genericFp4GemmKernelLauncherStreamK";
    /** gemm/fp4_gemm_template_sm103.h:75 */
    public static final String GENERICFP4ULTRAGEMMKERNELLAUNCHER = "genericFp4UltraGemmKernelLauncher";
    /** gemm/fp8_gemm_template_sm100.h:163 */
    public static final String GENERICFP8GEMMKERNELLAUNCHERSM100 = "genericFp8GemmKernelLauncherSm100";
    /** gemm/mxfp8_gemm_template_sm100.h:72 */
    public static final String GENERICMXFP8GEMMKERNELLAUNCHER = "genericMxfp8GemmKernelLauncher";
    /** gemm/mxfp8_gemm_template_sm120.h:46 */
    public static final String GENERICMXFP8GEMMKERNELLAUNCHERSM120 = "genericMxfp8GemmKernelLauncherSm120";
    /** norm/ln_silu_headers.cuh:281 */
    public static final String GET_2 = "get";
    /** trtllm/fmha/fmhaKernels.cuh:238 */
    public static final String GETBF16QFP8KVTRANSFORMMODE = "getBf16QFp8KvTransformMode";
    /** trtllm/fused_moe/RoutingKernel.cuh:240 */
    public static final String GETBITS = "getBits";
    /** trtllm/common.h:195 */
    public static final String GETBOOLENV = "getBoolEnv";
    /** attention/hopper/prefill_sm90.cuh:505 */
    public static final String GETCTATILESIZE = "getCTATileSize";
    /** trtllm/fused_moe/RoutingKernel.cuh:89 */
    public static final String GETCOOPLAUNCHSMCOUNTS = "getCoopLaunchSMCounts";
    /** trtllm/common.h:163 */
    public static final String GETCURRENTLOGLEVEL = "getCurrentLogLevel";
    /** trtllm/common.h:76 */
    public static final String GETDEVICE = "getDevice";
    /** trtllm/common.h:199 */
    public static final String GETENVUSETILESIZEKV64FORTRTLLMGEN = "getEnvUseTileSizeKv64ForTrtllmGen";
    /** trtllm/fused_moe/RoutingKernel.cuh:1370 */
    public static final String GETEXPERTIDXFROMINPUT = "getExpertIdxFromInput";
    /** trtllm/fused_moe/RoutingKernel.cuh:1381 */
    public static final String GETEXPERTIDXFROMINPUTWITHWEIGHTS = "getExpertIdxFromInputWithWeights";
    /** trtllm/fmha/fmhaKernels.cuh:1636 */
    public static final String GETKERNELS = "getKernels";
    /** fast_topk_clusters_exact.cuh:14 */
    public static final String GETLANEID = "getLaneId";
    /** trtllm/common.h:150 */
    public static final String GETLOGLEVELFROMENV = "getLogLevelFromEnv";
    /** trtllm/fused_moe/runner.h:112 */
    public static final String GETMAXNUMCTASINBATCHDIM = "getMaxNumCtasInBatchDim";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:949 */
    public static final String GETMAXNUMEXPERTS = "getMaxNumExperts";
    /** trtllm/fused_moe/runner.h:141 */
    public static final String GETMAXPERMUTEDPADDEDCOUNT = "getMaxPermutedPaddedCount";
    /** trtllm/fmha/fmhaRunner.cuh:77 */
    public static final String GETMLAINITIALHEADDIVISOR = "getMlaInitialHeadDivisor";
    /** trtllm/fmha/decoder_impl_common.h:30 */
    public static final String GETMULTIPROCESSORCOUNT = "getMultiProcessorCount";
    /** attention/prefill.cuh:498 */
    public static final String GETNEGINF = "getNegInf";
    /** trtllm/fmha/fmhaKernels.cuh:236 */
    public static final String GETNUMLOADEDKERNELS = "getNumLoadedKernels";
    /** comm/trtllm_mnnvl_allreduce.cuh:209 */
    public static final String GETPACKEDLAMPORTINIT = "getPackedLamportInit";
    /** trtllm/fmha/fmhaKernels.cuh:1049 */
    public static final String GETPADDEDMLATILESIZEQ = "getPaddedMlaTileSizeQ";
    /** trtllm/fused_moe/RoutingKernel.cuh:71 */
    public static final String GETRESERVEDSMSFOROVERLAPPINGCONFIG = "getReservedSMsForOverlappingConfig";
    /** trtllm/fmha/decoder_impl_common.h:110 */
    public static final String GETRUNTIMEHASHKEYFROMXQAPARAMS = "getRuntimeHashKeyFromXQAParams";
    /** comm/trtllm_allreduce_fusion.cuh:585 */
    public static final String GETSMREGISTERS = "getSMRegisters";
    /** comm/trtllm_allreduce_fusion.cuh:573 */
    public static final String GETSMVERSION = "getSMVersion";
    /** trtllm/fmha/decoder_impl_common.h:156 */
    public static final String GETSERIALIZATIONSIZE = "getSerializationSize";
    /** gemm/cutlass_gemm_configs.h:406 */
    public static final String GETTILECONFIGASINT = "getTileConfigAsInt";
    /** gemm/tgv_gemm_configs.h:70 */
    public static final String GETTILEPARAMS = "getTileParams";
    /** trtllm/fmha/fmhaKernels.cuh:1713 */
    public static final String GETTLLMFMHAKERNELS = "getTllmFmhaKernels";
    /** mamba/common.cuh:63 */
    public static final String GETVECTORLOADSIZEFORFULLUTILIZATION = "getVectorLoadSizeForFullUtilization";
    /** gemm/mxfp8_gemm_cutlass_template_sm120.h:97 */
    public static final String GETWORKSPACESIZE = "getWorkspaceSize";
    /** gemm/bf16_gemm_cutlass.h:56 */
    public static final String GETWORKSPACESIZEIMPL = "getWorkspaceSizeImpl";
    /** trtllm/fused_moe/runner.h:250 */
    public static final String GETWORKSPACESIZEINBYTES = "getWorkspaceSizeInBytes";
    /** gemm/bmm_fp8.cuh:166 */
    public static final String GET_ALGO_IDENTITY = "get_algo_identity";
    /** gemm/mm_bf16_cublaslt.cuh:87 */
    public static final String GET_ALGORITHMS = "get_algorithms";
    /** pos_enc.cuh:91 */
    public static final String GET_ALIBI_SLOPE = "get_alibi_slope";
    /** attention/sm120/nvfp4_attention_sm120/primitives/barrier.cuh:97 */
    public static final String GET_BARRIER_FOR_CURRENT_STAGE = "get_barrier_for_current_stage";
    /** megamoe/sym_buffer.cuh:27 */
    public static final String GET_BASE_PTR = "get_base_ptr";
    /** attention/persistent.cuh:31 */
    public static final String GET_BLOCK_COORD = "get_block_coord";
    /** profiler.cuh:22 */
    public static final String GET_BLOCK_IDX = "get_block_idx";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:180 */
    public static final String GET_BLOCK_SHAPE = "get_block_shape";
    /** page.cuh:1054 */
    public static final String GET_CKV_PTR = "get_ckv_ptr";
    /** gemm/cutlass_gemm_configs.h:311 */
    public static final String GET_CLUSTER_SHAPE = "get_cluster_shape";
    /** gemm/cutlass_gemm_configs.h:292 */
    public static final String GET_CLUSTER_SHAPE_NAME = "get_cluster_shape_name";
    /** gemm/fp8_gemm_template_sm100.h:141 */
    public static final String GET_CONSUMER_STORE_CALLBACKS = "get_consumer_store_callbacks";
    /** colonels/fused_moe_helpers.cuh:38 */
    public static final String GET_CUTENSORMAPENCODETILED = "get_cuTensorMapEncodeTiled";
    /** gemm/bmm_fp8.cuh:132 */
    public static final String GET_CUDA_DATA_TYPE = "get_cuda_data_type";
    /** megamoe/scheduler.cuh:116 */
    public static final String GET_CURRENT_BLOCK_POOL_TOKEN_IDX = "get_current_block_pool_token_idx";
    /** megamoe/scheduler.cuh:104 */
    public static final String GET_CURRENT_NUM_M_BLOCKS = "get_current_num_m_blocks";
    /** megamoe/scheduler.cuh:108 */
    public static final String GET_CURRENT_NUM_POOL_BLOCKS = "get_current_num_pool_blocks";
    /** megamoe/scheduler.cuh:100 */
    public static final String GET_CURRENT_POOL_BLOCK_OFFSET = "get_current_pool_block_offset";
    /** megamoe/scheduler.cuh:112 */
    public static final String GET_CURRENT_POOL_TOKEN_OFFSET = "get_current_pool_token_offset";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:233 */
    public static final String GET_CURRENT_WORK = "get_current_work";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:236 */
    public static final String GET_CURRENT_WORK_FOR_LINEAR_IDX = "get_current_work_for_linear_idx";
    /** megamoe/layout.cuh:331 */
    public static final String GET_DATA_BUFFER = "get_data_buffer";
    /** megamoe/detail/common.cuh:260 */
    public static final String GET_E4M3_SF_AND_SF_INV = "get_e4m3_sf_and_sf_inv";
    /** page.cuh:199 */
    public static final String GET_ELEM_OFFSET = "get_elem_offset";
    /** page.cuh:1024 */
    public static final String GET_ELEM_OFFSET_CKV = "get_elem_offset_ckv";
    /** layout.cuh:34 */
    public static final String GET_ELEM_OFFSET_IMPL = "get_elem_offset_impl";
    /** page.cuh:217 */
    public static final String GET_ELEM_OFFSET_IN_PAGE = "get_elem_offset_in_page";
    /** page.cuh:1039 */
    public static final String GET_ELEM_OFFSET_KPE = "get_elem_offset_kpe";
    /** megamoe/layout.cuh:150 */
    public static final String GET_END_PTR = "get_end_ptr";
    /** megamoe/layout.cuh:211 */
    public static final String GET_EXPERT_RECV_COUNT_PTR = "get_expert_recv_count_ptr";
    /** megamoe/layout.cuh:224 */
    public static final String GET_EXPERT_RECV_COUNT_SUM_PTR = "get_expert_recv_count_sum_ptr";
    /** megamoe/layout.cuh:206 */
    public static final String GET_EXPERT_SEND_COUNT_PTR = "get_expert_send_count_ptr";
    /** vec_dtypes.cuh:187 */
    public static final String GET_EXPONENT_BITS = "get_exponent_bits";
    /** gemm/bmm_fp8.cuh:361 */
    public static final String GET_FP8_ALGORITHMS = "get_fp8_algorithms";
    /** attention/hopper/utils.cuh:54 */
    public static final String GET_GMEM_LAYOUT = "get_gmem_layout";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:40 */
    public static final String GET_GRID_DIM = "get_grid_dim";
    /** attention/blackwell/device/fmha.hpp:98 */
    public static final String GET_GRID_SHAPE = "get_grid_shape";
    /** megamoe/layout.cuh:159 */
    public static final String GET_GRID_SYNC_COUNT_PTR = "get_grid_sync_count_ptr";
    /** layout.cuh:106 */
    public static final String GET_GROUP_SIZE = "get_group_size";
    /** attention/decode.cuh:640 */
    public static final String GET_HEURISTIC_NUM_THREADS = "get_heuristic_num_threads";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:62 */
    public static final String GET_INITIAL_WORK = "get_initial_work";
    /** megamoe/detail/tma_copy.cuh:10 */
    public static final String GET_INNER_BLOCK_ATOM_SIZE = "get_inner_block_atom_size";
    /** topk.cuh:1024 */
    public static final String GET_INPUT_STRIDE = "get_input_stride";
    /** page.cuh:222 */
    public static final String GET_K_PTR = "get_k_ptr";
    /** attention/hopper/variants.cuh:64 */
    public static final String GET_K_SCALE = "get_k_scale";
    /** page.cuh:1059 */
    public static final String GET_KPE_PTR = "get_kpe_ptr";
    /** layout.cuh:100 */
    public static final String GET_KV_ELEM_OFFSET = "get_kv_elem_offset";
    /** attention/default_decode_params.cuh:102 */
    public static final String GET_KV_LEN = "get_kv_len";
    /** megamoe/layout.cuh:237 */
    public static final String GET_L1_ARRIVAL_COUNT_PTR = "get_l1_arrival_count_ptr";
    /** megamoe/layout.cuh:177 */
    public static final String GET_L1_TASK_COUNT_PTR = "get_l1_task_count_ptr";
    /** megamoe/layout.cuh:243 */
    public static final String GET_L2_ARRIVAL_MASK_PTR = "get_l2_arrival_mask_ptr";
    /** megamoe/layout.cuh:180 */
    public static final String GET_L2_TASK_COUNT_PTR = "get_l2_task_count_ptr";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:228 */
    public static final String GET_LANE_ID = "get_lane_id";
    /** megamoe/detail/ptx.cuh:13 */
    public static final String GET_LANE_IDX = "get_lane_idx";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:338 */
    public static final String GET_LAYOUTSFA_TV = "get_layoutSFA_TV";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:354 */
    public static final String GET_LAYOUTSFB_TV = "get_layoutSFB_TV";
    /** page.cuh:184 */
    public static final String GET_LENGTH = "get_length";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:405 */
    public static final String GET_LOAD_PIPE_INCREMENT = "get_load_pipe_increment";
    /** attention/blackwell/collective/fmha_common.hpp:53 */
    public static final String GET_LOCAL_TILE_T_TENSOR = "get_local_tile_t_tensor";
    /** attention/hopper/utils.cuh:64 */
    public static final String GET_LOCAL_TILE_TENSOR = "get_local_tile_tensor";
    /** comm/rdma_moe_alltoall/config.hpp:117 */
    public static final String GET_LOW_LATENCY_RDMA_SIZE_HINT = "get_low_latency_rdma_size_hint";
    /** attention/state.cuh:44 */
    public static final String GET_LSE = "get_lse";
    /** attention/hopper/utils.cuh:60 */
    public static final String GET_LSE_GMEM_LAYOUT = "get_lse_gmem_layout";
    /** attention/hopper/utils.cuh:76 */
    public static final String GET_LSE_LOCAL_TILE_TENSOR = "get_lse_local_tile_tensor";
    /** gemm/cutlass_gemm_configs.h:174 */
    public static final String GET_MAINLOOP_SCHEDULE_NAME = "get_mainloop_schedule_name";
    /** vec_dtypes.cuh:200 */
    public static final String GET_MANTISSA_BITS = "get_mantissa_bits";
    /** attention/blackwell/collective/fmha_fusion.hpp:46 */
    public static final String GET_MASKED_TRIP_COUNT = "get_masked_trip_count";
    /** attention/blackwell/plan.cuh:33 */
    public static final String GET_MIN_COST_INDEX = "get_min_cost_index";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:247 */
    public static final String GET_N_BLOCK_MAX = "get_n_block_max";
    /** attention/hopper/named_barrier.cuh:32 */
    public static final String GET_NEXT_CONSUMER_WARP_GROUP_IDX = "get_next_consumer_warp_group_idx";
    /** megamoe/scheduler.cuh:465 */
    public static final String GET_NEXT_TASK_IDX = "get_next_task_idx";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:58 */
    public static final String GET_NEXT_WORK = "get_next_work";
    /** profiler.cuh:26 */
    public static final String GET_NUM_BLOCKS = "get_num_blocks";
    /** megamoe/layout.cuh:119 */
    public static final String GET_NUM_BYTES = "get_num_bytes";
    /** megamoe/layout.cuh:309 */
    public static final String GET_NUM_BYTES_PER_RANK = "get_num_bytes_per_rank";
    /** attention/hopper/sparse_mainloop.cuh:157 */
    public static final String GET_NUM_KV_TILES = "get_num_kv_tiles";
    /** megamoe/scheduler.cuh:268 */
    public static final String GET_NUM_L1_WARMUP_WAVES = "get_num_l1_warmup_waves";
    /** megamoe/layout.cuh:67 */
    public static final String GET_NUM_MAX_POOL_TOKENS = "get_num_max_pool_tokens";
    /** attention/prefill.cuh:130 */
    public static final String GET_NUM_MMA_Q = "get_num_mma_q";
    /** megamoe/layout.cuh:78 */
    public static final String GET_NUM_PADDED_SF_POOL_TOKENS = "get_num_padded_sf_pool_tokens";
    /** megamoe/scheduler.cuh:67 */
    public static final String GET_NUM_TOKENS = "get_num_tokens";
    /** attention/prefill.cuh:126 */
    public static final String GET_NUM_WARPS_KV = "get_num_warps_kv";
    /** attention/prefill.cuh:115 */
    public static final String GET_NUM_WARPS_Q = "get_num_warps_q";
    /** megamoe/layout.cuh:165 */
    public static final String GET_NVL_BARRIER_COUNTER_PTR = "get_nvl_barrier_counter_ptr";
    /** megamoe/layout.cuh:170 */
    public static final String GET_NVL_BARRIER_SIGNAL_PTR = "get_nvl_barrier_signal_ptr";
    /** layout.cuh:94 */
    public static final String GET_O_ELEM_OFFSET = "get_o_elem_offset";
    /** attention/prefill.cuh:759 */
    public static final String GET_PAGED_KV_OFFSET_FOR_LOGICAL_ROW = "get_paged_kv_offset_for_logical_row";
    /** permuted_smem.cuh:46 */
    public static final String GET_PERMUTED_OFFSET = "get_permuted_offset";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:94 */
    public static final String GET_PIPELINE = "get_pipeline";
    /** megamoe/scheduler.cuh:79 */
    public static final String GET_POOL_BLOCK_OFFSET = "get_pool_block_offset";
    /** attention/hopper/named_barrier.cuh:46 */
    public static final String GET_PREV_CONSUMER_WARP_GROUP_IDX = "get_prev_consumer_warp_group_idx";
    /** gemm/fp8_gemm_template_sm100.h:121 */
    public static final String GET_PRODUCER_LOAD_CALLBACKS = "get_producer_load_callbacks";
    /** megamoe/scheduler.cuh:512 */
    public static final String GET_PUBLISHED_TASK = "get_published_task";
    /** megamoe/layout.cuh:197 */
    public static final String GET_PUSH_CTA_ARRIVAL_PTR = "get_push_cta_arrival_ptr";
    /** megamoe/layout.cuh:192 */
    public static final String GET_PUSH_DONE_COUNT_PTR = "get_push_done_count_ptr";
    /** megamoe/layout.cuh:194 */
    public static final String GET_PUSH_EPOCH_PTR = "get_push_epoch_ptr";
    /** layout.cuh:88 */
    public static final String GET_Q_ELEM_OFFSET = "get_q_elem_offset";
    /** attention/hopper/variants.cuh:54 */
    public static final String GET_Q_SCALE = "get_q_scale";
    /** layout.cuh:40 */
    public static final String GET_QKV_STRIDES = "get_qkv_strides";
    /** attention/default_decode_params.cuh:100 */
    public static final String GET_QO_LEN = "get_qo_len";
    /** megamoe/layout.cuh:325 */
    public static final String GET_RANK_BUFFER = "get_rank_buffer";
    /** megamoe/layout.cuh:217 */
    public static final String GET_RECV_COUNT_SUM_SET_STRIDE = "get_recv_count_sum_set_stride";
    /** comm/trtllm_allreduce_fusion.cuh:1812 */
    public static final String GET_REGISTERS_PER_THREAD_ONESHOT = "get_registers_per_thread_oneshot";
    /** comm/trtllm_allreduce_fusion.cuh:1832 */
    public static final String GET_REGISTERS_PER_THREAD_TWOSHOT = "get_registers_per_thread_twoshot";
    /** experimental/resserve/kext_utils.cuh:16 */
    public static final String GET_RESIDUE_PER_THREAD = "get_residue_per_thread";
    /** topk.cuh:1032 */
    public static final String GET_ROW_RAW_OUTPUT = "get_row_raw_output";
    /** attention/hopper/variants.cuh:38 */
    public static final String GET_SCALE = "get_scale";
    /** comm/trtllm_moe_allreduce_fusion.cuh:425 */
    public static final String GET_SF_OUT_OFFSET_128X4 = "get_sf_out_offset_128x4";
    /** fast_topk_clusters_exact.cuh:582 */
    public static final String GET_SHARED_MEM_BYTES = "get_shared_mem_bytes";
    /** trtllm/common.h:295 */
    public static final String GET_SIZE_IN_BITS = "get_size_in_bits";
    /** trtllm/common.h:271 */
    public static final String GET_SIZE_IN_BYTES = "get_size_in_bytes";
    /** comm/trtllm_moe_allreduce_fusion.cuh:929 */
    public static final String GET_SM_COUNT = "get_sm_count";
    /** megamoe/layout.cuh:204 */
    public static final String GET_SPIN_DEBUG_PTR = "get_spin_debug_ptr";
    /** megamoe/layout.cuh:252 */
    public static final String GET_SRC_TOKEN_TOPK_IDX_PTR = "get_src_token_topk_idx_ptr";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:411 */
    public static final String GET_STORE_PIPE_INCREMENT = "get_store_pipe_increment";
    /** attention/hopper/utils.cuh:36 */
    public static final String GET_SWA_BEGIN_KV_TILE_IDX = "get_swa_begin_kv_tile_idx";
    /** attention/hopper/utils.cuh:42 */
    public static final String GET_SWA_END_KV_TILE_IDX = "get_swa_end_kv_tile_idx";
    /** attention/hopper.cuh:225 */
    public static final String GET_SWIZZLE_OFFSET = "get_swizzle_offset";
    /** profiler.cuh:28 */
    public static final String GET_THREAD_IDX = "get_thread_idx";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:102 */
    public static final String GET_THREAD_SLICE = "get_thread_slice";
    /** gemm/cutlass_gemm_configs.h:211 */
    public static final String GET_TILE_SHAPE = "get_tile_shape";
    /** gemm/cutlass_gemm_configs.h:245 */
    public static final String GET_TILE_SHAPE_NAME = "get_tile_shape_name";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:117 */
    public static final String GET_TILED_MMA = "get_tiled_mma";
    /** profiler.cuh:55 */
    public static final String GET_TIMESTAMP = "get_timestamp";
    /** comm/vllm_custom_all_reduce.cuh:239 */
    public static final String GET_TMP_BUF = "get_tmp_buf";
    /** megamoe/layout.cuh:262 */
    public static final String GET_TOKEN_SRC_METADATA_PTR = "get_token_src_metadata_ptr";
    /** attention/blackwell/collective/fmha_fusion.hpp:41 */
    public static final String GET_TRIP_COUNT = "get_trip_count";
    /** attention/blackwell/collective/fmha_fusion.hpp:52 */
    public static final String GET_UNMASKED_TRIP_COUNT = "get_unmasked_trip_count";
    /** page.cuh:204 */
    public static final String GET_V_ELEM_OFFSET = "get_v_elem_offset";
    /** page.cuh:243 */
    public static final String GET_V_PTR = "get_v_ptr";
    /** attention/variant_helper.cuh:92 */
    public static final String GET_V_SCALE = "get_v_scale";
    /** megamoe/scheduler.cuh:120 */
    public static final String GET_VALID_M = "get_valid_m";
    /** attention/hopper/variants.cuh:74 */
    public static final String GET_VARIANT_SCALE_PV = "get_variant_scale_pv";
    /** vec_dtypes.cuh:2393 */
    public static final String GET_VEC2_ELEMENT = "get_vec2_element";
    /** attention/hopper/named_barrier.cuh:28 */
    public static final String GET_WARP_GROUP_BARRIER_IDX = "get_warp_group_barrier_idx";
    /** attention/prefill.cuh:537 */
    public static final String GET_WARP_IDX = "get_warp_idx";
    /** attention/prefill.cuh:528 */
    public static final String GET_WARP_IDX_KV = "get_warp_idx_kv";
    /** attention/prefill.cuh:519 */
    public static final String GET_WARP_IDX_Q = "get_warp_idx_q";
    /** mamba/ssu_mtp_common.cuh:44 */
    public static final String GET_WARP_ROLE = "get_warp_role";
    /** megamoe/scheduler.cuh:63 */
    public static final String GET_WAVE_EXPERT_END_IDX = "get_wave_expert_end_idx";
    /** attention/blackwell/device/sm100_mla.hpp:145 */
    public static final String GET_WORKSPACE_SIZE = "get_workspace_size";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1205 */
    public static final String GIN_2 = "gin";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:142 */
    public static final String GIN_BLOCK = "gin_block";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:13 */
    public static final String GIN_CHANNELS_PUBLISH = "gin_channels_publish";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:61 */
    public static final String GIN_CHANNELS_WAIT = "gin_channels_wait";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:1030 */
    public static final String GIN_COMBINE_SEND_ROW = "gin_combine_send_row";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:313 */
    public static final String GIN_COMM = "gin_comm";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:72 */
    public static final String GIN_CONTEXT = "gin_context";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:176 */
    public static final String GIN_COPY_BYTES = "gin_copy_bytes";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:322 */
    public static final String GIN_CTX = "gin_ctx";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:306 */
    public static final String GIN_CUM = "gin_cum";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:104 */
    public static final String GIN_FINISH_PEER = "gin_finish_peer";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:69 */
    public static final String GIN_OFFSET = "gin_offset";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:220 */
    public static final String GIN_PACKET_FANOUT_BYTES = "gin_packet_fanout_bytes";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:195 */
    public static final String GIN_PACKET_FANOUT_STORE = "gin_packet_fanout_store";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:163 */
    public static final String GIN_PLANNED_ACQUIRE_SOURCE_READY = "gin_planned_acquire_source_ready";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:84 */
    public static final String GIN_PLANNED_FANOUT_WAIT_AND_RESERVE = "gin_planned_fanout_wait_and_reserve";
    /** comm/rdma_moe_alltoall/kernels/gin_channels.cuh:127 */
    public static final String GIN_PLANNED_PUBLISH_SOURCE_READY = "gin_planned_publish_source_ready";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:325 */
    public static final String GIN_PUT = "gin_put";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:79 */
    public static final String GIN_PUT_WARP = "gin_put_warp";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:332 */
    public static final String GIN_SIGNAL = "gin_signal";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:139 */
    public static final String GIN_SLOT_BYTES = "gin_slot_bytes";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:16 */
    public static final String GIN_SOURCE_READY_CTAS = "gin_source_ready_ctas";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:200 */
    public static final String GIN_STAGE_BLOCK = "gin_stage_block";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:340 */
    public static final String GIN_WAIT = "gin_wait";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:96 */
    public static final String GIN_WAIT_EPOCH = "gin_wait_epoch";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:316 */
    public static final String GIN_WIN = "gin_win";
    /** comm/allreduce_fusion_ws2_specialized.cuh:202 */
    public static final String GLOBAL_NS = "global_ns";
    /** colonels/fused_moe_helpers.cuh:26 */
    public static final String GPUASSERT = "gpuAssert";
    /** gemm/tgv_gemm.cuh:47 */
    public static final String GPUASSERT2 = "gpuAssert2";
    /** comm/pcie_ipc_all_reduce.cuh:2305 */
    public static final String GRID = "grid";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1141 */
    public static final String GRIDDIM = "gridDim";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:306 */
    public static final String GRID_BARRIER = "grid_barrier";
    /** fused_qk_norm_rope.cuh:354 */
    public static final String GRID_DIM = "grid_dim";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:410 */
    public static final String GRID_LAUNCH_DEPENDENTS = "grid_launch_dependents";
    /** megamoe/barrier.cuh:17 */
    public static final String GRID_SYNC = "grid_sync";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:413 */
    public static final String GRID_WAIT_PREREQUISITE = "grid_wait_prerequisite";
    /** comm/trtllm_mnnvl_allreduce.cuh:129 */
    public static final String GROUPQUANTSMEMSIZE = "groupQuantSmemSize";
    /** comm/ulysses_lowp.cuh:174 */
    public static final String GROUP_FIRST = "group_first";
    /** comm/ulysses_lowp.cuh:178 */
    public static final String GROUP_LAST = "group_last";
    /** attention/batch_pod.cuh:202 */
    public static final String GROUP_SIZE_FASTDIV = "group_size_fastdiv";
    /** comm/ulysses_lowp.cuh:444 */
    public static final String GROUPED_BLOCK_THREADS = "grouped_block_threads";
    /** comm/ulysses_lowp.cuh:455 */
    public static final String GROUPED_ITERS = "grouped_iters";
    /** comm/ulysses_lowp.cuh:434 */
    public static final String GROUPED_TOKENS_PER_ITER = "grouped_tokens_per_iter";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:273 */
    public static final String GTIME = "gtime";
    /** trtllm/common/cudaBf16Fallbacks.cuh:184 */
    public static final String H2EXP = "h2exp";
    /** trtllm/common/cudaTypeUtils.cuh:88 */
    public static final String HADD2 = "hadd2";
    /** math.cuh:46 */
    public static final String HALF2_AS_UINT32 = "half2_as_uint32";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:134 */
    public static final String HALF_WARP_MASK = "half_warp_mask";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:218 */
    public static final String HALF_WARP_REDUCE_MAX = "half_warp_reduce_max";
    /** trtllm/fmha/fmhaKernels.cuh:700 */
    public static final String HASCGASMEMREDUCTIONKERNEL = "hasCgaSmemReductionKernel";
    /** utils.cuh:618 */
    public static final String HAS_ = "has_";
    /** comm/moe_alltoall_sentinel.cuh:229 */
    public static final String HAS_ARRIVED = "has_arrived";
    /** mamba/kernel_checkpointing_ssu_common.cuh:546 */
    public static final String HAS_DECAY = "has_decay";
    /** comm/allreduce_fusion_ws2_specialized.cuh:226 */
    public static final String HAS_NEG0_U = "has_neg0_u";
    /** comm/trtllm_moe_allreduce_fusion.cuh:903 */
    public static final String HAS_NEG_ZERO = "has_neg_zero";
    /** comm/pcie_ipc_all_reduce.cuh:465 */
    public static final String HAS_POS_ZERO_PACK = "has_pos_zero_pack";
    /** comm/pcie_ipc_all_reduce.cuh:497 */
    public static final String HAS_POS_ZERO_U16X2 = "has_pos_zero_u16x2";
    /** comm/pcie_ipc_all_reduce.cuh:509 */
    public static final String HAS_POS_ZERO_U4_16 = "has_pos_zero_u4_16";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:52 */
    public static final String HAS_PREFILL_HEADS = "has_prefill_heads";
    /** trtllm/fmha/fmhaKernels.cuh:265 */
    public static final String HASHID = "hashID";
    /** fused_moe/hash_topk.cuh:59 */
    public static final String HASH_TOPK_WARP_REDUCE_SUM = "hash_topk_warp_reduce_sum";
    /** comm/allreduce_fusion_ws2_specialized.cuh:655 */
    public static final String HDR_BYTES = "hdr_bytes";
    /** top_p_renorm_specialized.cuh:104 */
    public static final String HEAD_FIX = "head_fix";
    /** comm/trtllm_allreduce.cuh:787 */
    public static final String HEURISTIC_MIN_WARP_NUMBER = "heuristic_min_warp_number";
    /** trtllm/common/cudaTypeUtils.cuh:240 */
    public static final String HEXP2 = "hexp2";
    /** comm/allreduce_fusion_ws2_specialized.cuh:237 */
    public static final String HI = "hi";
    /** air_top_p.cuh:193 */
    public static final String HISTATOMICADD = "histAtomicAdd";
    /** top_p_renorm_specialized.cuh:152 */
    public static final String HIST_ADD = "hist_add";
    /** trtllm/common/cudaTypeUtils.cuh:171 */
    public static final String HMUL2 = "hmul2";
    /** megamoe/detail/common.cuh:38 */
    public static final String HOST_DEVICE_PRINTF = "host_device_printf";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:139 */
    public static final String HPERM = "hperm";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:749 */
    public static final String HPOS = "hpos";
    /** trtllm/common/cudaTypeUtils.cuh:159 */
    public static final String HSUB2 = "hsub2";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:331 */
    public static final String HUGE_SCALE_WORD = "huge_scale_word";
    /** sampling.cuh:60 */
    public static final String IEEE_ADD = "ieee_add";
    /** sampling.cuh:65 */
    public static final String IEEE_DIV = "ieee_div";
    /** sampling.cuh:55 */
    public static final String IEEE_MUL = "ieee_mul";
    /** megamoe/detail/common.cuh:75 */
    public static final String IGNORE_T = "ignore_t";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:46 */
    public static final String INDEX = "index";
    /** comm/trtllm_allreduce_fusion.cuh:1651 */
    public static final String INDEX_HELPER = "index_helper";
    /** comm/allreduce_fusion_ws2_specialized.cuh:666 */
    public static final String INIT = "init";
    /** trtllm/fused_moe/RoutingKernel.cuh:258 */
    public static final String INITARR = "initArr";
    /** trtllm/fused_moe/RoutingKernel.cuh:214 */
    public static final String INITROUTINGEXPANDEDIDXPADDING = "initRoutingExpandedIdxPadding";
    /** trtllm/fused_moe/RoutingKernel.cuh:196 */
    public static final String INITROUTINGTILEPADDING = "initRoutingTilePadding";
    /** norm/ln_silu_headers.cuh:1675 */
    public static final String INITTILE = "initTile";
    /** colonels/fused_moe_helpers.cuh:1109 */
    public static final String INIT_BARRIER = "init_barrier";
    /** attention/hopper/tile_scheduler.cuh:63 */
    public static final String INIT_CONSUMER = "init_consumer";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:65 */
    public static final String INIT_QK_ACC = "init_qk_acc";
    /** attention/prefill.cuh:1177 */
    public static final String INIT_ROPE_FREQ = "init_rope_freq";
    /** megamoe/mxfp4_dequant.cuh:144 */
    public static final String INIT_SCALED_LUT = "init_scaled_lut";
    /** attention/prefill.cuh:1195 */
    public static final String INIT_SHARED_ROPE_FREQ = "init_shared_rope_freq";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:50 */
    public static final String INIT_SLOTS = "init_slots";
    /** attention/prefill.cuh:1214 */
    public static final String INIT_STATES = "init_states";
    /** attention/mla_hopper.cuh:176 */
    public static final String INIT_STATES_ = "init_states_";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:801 */
    public static final String INIT_TMEM_TENSORS = "init_tmem_tensors";
    /** attention/blackwell/device/sm100_mla.hpp:188 */
    public static final String INITIALIZE = "initialize";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:437 */
    public static final String INITIALIZE_WORKSPACE = "initialize_workspace";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:890 */
    public static final String INLINE_LORA_DOWN_M537_K5120 = "inline_lora_down_m537_k5120";
    /** gemm/fp4_gemm_cutlass.h:32 */
    public static final String INPUTS = "inputs";
    /** attention/heap.h:40 */
    public static final String INSERT = "insert";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:36 */
    public static final String CPPINT = "int";
    /** experimental/resserve/quant_utils.cuh:299 */
    public static final String INT64_T = "int64_t";
    /** attention/scheduler.cuh:1156 */
    public static final String INT_ALLOCATOR = "int_allocator";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:195 */
    public static final String INTER_ROWS = "inter_rows";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:217 */
    public static final String INVALID_WORK_TILE = "invalid_work_tile";
    /** trtllm/common/cudaFp8Utils.h:270 */
    public static final String INVOKECOMPUTEFP8QUANTIZESCALE = "invokeComputeFP8QuantizeScale";
    /** trtllm/common/cudaFp8Utils.h:275 */
    public static final String INVOKECOMPUTESCALESANDQUANTIZEMATRIX = "invokeComputeScalesAndQuantizeMatrix";
    /** trtllm/common/cudaFp8Utils.h:262 */
    public static final String INVOKEDEQUANTIZEMATRIX = "invokeDequantizeMatrix";
    /** trtllm/common/cudaFp8Utils.h:267 */
    public static final String INVOKEFAKEQUANTIZE = "invokeFakeQuantize";
    /** trtllm/fused_moe/noAuxTcKernels.h:29 */
    public static final String INVOKENOAUXTC = "invokeNoAuxTc";
    /** trtllm/common/cudaFp8Utils.h:257 */
    public static final String INVOKEQUANTIZEMATRIX = "invokeQuantizeMatrix";
    /** trtllm/common/sageQuant.h:55 */
    public static final String INVOKESAGEQUANT = "invokeSageQuant";
    /** mamba/kernel_selective_state_update_stp.cuh:1193 */
    public static final String INVOKESELECTIVESTATEUPDATE = "invokeSelectiveStateUpdate";
    /** mamba/invoke_selective_state_update_mtp.cuh:47 */
    public static final String INVOKESELECTIVESTATEUPDATEMTP = "invokeSelectiveStateUpdateMTP";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:104 */
    public static final String IO_BULK_GATHER_TILE = "io_bulk_gather_tile";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:65 */
    public static final String IO_BULK_GATHER_TILE_SWAPAB = "io_bulk_gather_tile_swapab";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:147 */
    public static final String IO_BULK_PREFETCH_L2 = "io_bulk_prefetch_l2";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_swapab.cuh:86 */
    public static final String IO_BULK_PREFETCH_L2_SWAPAB = "io_bulk_prefetch_l2_swapab";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:181 */
    public static final String IO_GATHER_SCALES = "io_gather_scales";
    /** trtllm/fmha/fmhaKernels.cuh:356 */
    public static final String IS2QSLIDINGWINDOWKERNEL = "is2QSlidingWindowKernel";
    /** trtllm/fmha/fmhaKernels.cuh:251 */
    public static final String ISBF16QFP8KVGENERATION = "isBf16QFp8KvGeneration";
    /** trtllm/fmha/fmhaKernels.cuh:361 */
    public static final String ISDYNAMICNUMTOKENSPERPAGEKERNEL = "isDynamicNumTokensPerPageKernel";
    /** trtllm/fmha/fmhaRunnerParams.h:170 */
    public static final String ISDYNAMICTOKENSPARSEMLA = "isDynamicTokenSparseMla";
    /** trtllm/fmha/fmhaKernels.cuh:60 */
    public static final String ISFAMILYSPECIFICSMPAIR = "isFamilySpecificSMPair";
    /** trtllm/fused_moe/runner.h:229 */
    public static final String ISGATEDACTIVATION = "isGatedActivation";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:530 */
    public static final String ISINHIGHEXPERTLANEOWNEDTOPKRANGE = "isInHighExpertLaneOwnedTopKRange";
    /** comm/trtllm_mnnvl_allreduce.cuh:465 */
    public static final String ISLAMPORTDIRTY = "isLamportDirty";
    /** trtllm/fmha/fmhaRunnerParams.h:399 */
    public static final String ISMLA = "isMla";
    /** trtllm/fmha/fmhaKernels.cuh:673 */
    public static final String ISMLAGENKERNEL = "isMlaGenKernel";
    /** trtllm/fmha/fmhaRunnerParams.h:176 */
    public static final String ISMULTICTASKVENABLED = "isMultiCtasKvEnabled";
    /** comm/trtllm_mnnvl_allreduce.cuh:198 */
    public static final String ISNEGZERO = "isNegZero";
    /** trtllm/fmha/fmhaKernels.cuh:256 */
    public static final String ISNVFP4KV = "isNvFp4Kv";
    /** trtllm/fmha/fmhaKernels.cuh:676 */
    public static final String ISPAGEDKV = "isPagedKv";
    /** trtllm/fmha/fmhaKernels.cuh:148 */
    public static final String ISRUBINOVERSIZED = "isRubinOversized";
    /** trtllm/fmha/fmhaKernels.cuh:67 */
    public static final String ISSMCOMPATIBLE = "isSMCompatible";
    /** trtllm/fmha/fmhaRunnerParams.h:166 */
    public static final String ISSPARSEMLA = "isSparseMla";
    /** trtllm/fmha/fmhaRunnerParams.h:405 */
    public static final String ISSPARSEMQA = "isSparseMqa";
    /** gemm/fp4_gemm_cutlass_template_sm103.h:73 */
    public static final String ISSTORE256OUTPUTALIGNED = "isStore256OutputAligned";
    /** trtllm/fmha/fmhaRunner.cuh:66 */
    public static final String ISSUPPORTED = "isSupported";
    /** gemm/fp8_gemm_template_sm100.h:119 */
    public static final String IS_C_LOAD_NEEDED = "is_C_load_needed";
    /** arch_condition.h:66 */
    public static final String IS_ARCH_SPECIFIC = "is_arch_specific";
    /** arch_condition.h:74 */
    public static final String IS_COMPATIBLE = "is_compatible";
    /** arch_condition.h:64 */
    public static final String IS_DEVICE = "is_device";
    /** attention/sparse_mla_sm120/model/model_type.h:63 */
    public static final String IS_DSV41 = "is_dsv41";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:52 */
    public static final String IS_FIRST_LANE = "is_first_lane";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:54 */
    public static final String IS_FIRST_THREAD_IN_GROUP = "is_first_thread_in_group";
    /** norm/ln_silu_headers.cuh:46 */
    public static final String IS_FLOATING_POINT = "is_floating_point";
    /** attention/prefill.cuh:55 */
    public static final String IS_FP4_TYPE = "is_fp4_type";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:57 */
    public static final String IS_GATHER = "is_gather";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:312 */
    public static final String IS_GIN = "is_gin";
    /** attention/blackwell/device/sm100_mla.hpp:88 */
    public static final String IS_INITIALIZED = "is_initialized";
    /** attention/blackwell/common/pow_2.hpp:85 */
    public static final String IS_INTEGRAL = "is_integral";
    /** comm/trtllm_allreduce.cuh:79 */
    public static final String IS_LAMPORT_SUPPORTED = "is_lamport_supported";
    /** arch_condition.h:71 */
    public static final String IS_MAJOR = "is_major";
    /** arch_condition.h:68 */
    public static final String IS_MATCH = "is_match";
    /** comm/mixed_comm_decl.cuh:69 */
    public static final String IS_MC_MODE = "is_mc_mode";
    /** comm/trtllm_moe_allreduce_fusion.cuh:874 */
    public static final String IS_NEGATIVE_ZERO = "is_negative_zero";
    /** comm/mixed_comm_decl.cuh:61 */
    public static final String IS_OPT_BYTES1_MODE = "is_opt_bytes1_mode";
    /** comm/mixed_comm_decl.cuh:65 */
    public static final String IS_OPT_BYTES2_MODE = "is_opt_bytes2_mode";
    /** comm/mixed_comm_decl.cuh:57 */
    public static final String IS_OPT_WAITS_MODE = "is_opt_waits_mode";
    /** comm/pcie_ipc_all_reduce.cuh:421 */
    public static final String IS_POS_ZERO = "is_pos_zero";
    /** comm/mixed_comm_decl.cuh:119 */
    public static final String IS_POWER_OF_2 = "is_power_of_2";
    /** gemm/fp8_gemm_template_sm100.h:117 */
    public static final String IS_PRODUCER_LOAD_NEEDED = "is_producer_load_needed";
    /** comm/moe_alltoall_sentinel.cuh:276 */
    public static final String IS_RANK_ALIVE = "is_rank_alive";
    /** norm/ln_silu_headers.cuh:78 */
    public static final String IS_SAME = "is_same";
    /** comm/mixed_comm_decl.cuh:74 */
    public static final String IS_UC_MODE = "is_uc_mode";
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:50 */
    public static final String IS_VALID = "is_valid";
    /** comm/mixed_comm_decl.cuh:108 */
    public static final String IS_VALID_BLOCK_Y = "is_valid_block_y";
    /** comm/mixed_comm_decl.cuh:94 */
    public static final String IS_VALID_MODE = "is_valid_mode";
    /** comm/mixed_comm_decl.cuh:79 */
    public static final String IS_VALID_OP = "is_valid_op";
    /** attention/blackwell/collective/fmha_fusion.hpp:161 */
    public static final String IS_VARIABLE_LENGTH = "is_variable_length";
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:83 */
    public static final String ISFINITE = "isfinite";
    /** comm/pcie_ipc_all_reduce.cuh:779 */
    public static final String ISLAND_OWNER_ACK = "island_owner_ack";
    /** comm/pcie_ipc_all_reduce.cuh:720 */
    public static final String ISLAND_OWNER_GATHER = "island_owner_gather";
    /** comm/pcie_ipc_all_reduce.cuh:759 */
    public static final String ISLAND_OWNER_READY = "island_owner_ready";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_gather.cuh:24 */
    public static final String ISSUE = "issue";
    /** attention/mla_swa_sm90/device/tma.cuh:138 */
    public static final String ISSUE_AUX_KV_TMA_ASYNC = "issue_aux_kv_tma_async";
    /** attention/mla_swa_sm90/device/tma.cuh:77 */
    public static final String ISSUE_AUX_KV_TMA_DYNAMIC = "issue_aux_kv_tma_dynamic";
    /** attention/mla_swa_sm90/device/gemm.cuh:44 */
    public static final String ISSUE_AUX_PV_DYNAMIC = "issue_aux_pv_dynamic";
    /** attention/mla_swa_sm90/device/tma.cuh:116 */
    public static final String ISSUE_BASE_KV_RANGE_ASYNC = "issue_base_kv_range_async";
    /** attention/mla_swa_sm90/device/tma.cuh:59 */
    public static final String ISSUE_BASE_KV_TMA_DYNAMIC = "issue_base_kv_tma_dynamic";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:241 */
    public static final String ISSUE_KU_WGMMA_GROUP = "issue_ku_wgmma_group";
    /** attention/mla_swa_sm90/device/tma.cuh:26 */
    public static final String ISSUE_KV_TMA_ASYNC = "issue_kv_tma_async";
    /** attention/mla_swa_sm90/device/tma.cuh:48 */
    public static final String ISSUE_KV_TMA_STREAM = "issue_kv_tma_stream";
    /** attention/mla_swa_sm90/device/tma.cuh:172 */
    public static final String ISSUE_LOOKAHEAD_PROLOGUE = "issue_lookahead_prologue";
    /** attention/mla_swa_sm90/device/qk.cuh:2 */
    public static final String ISSUE_M32_NONSELECTED_K2 = "issue_m32_nonselected_k2";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:202 */
    public static final String ISSUE_MWG_WGMMA = "issue_mwg_wgmma";
    /** attention/mla_swa_sm90/device/tma.cuh:98 */
    public static final String ISSUE_OWNER_TMA_FOR_SLICE = "issue_owner_tma_for_slice";
    /** attention/mla_swa_sm90/device/tma.cuh:162 */
    public static final String ISSUE_PROLOGUE_SELECTED_AUX_DESCENDING = "issue_prologue_selected_aux_descending";
    /** attention/mla_swa_sm90/device/tma.cuh:127 */
    public static final String ISSUE_PROLOGUE_SELECTED_BASE_DESCENDING = "issue_prologue_selected_base_descending";
    /** attention/mla_swa_sm90/device/accumulator.cuh:13 */
    public static final String ISSUE_PV_GEMM = "issue_pv_gemm";
    /** attention/mla_swa_sm90/device/gemm.cuh:85 */
    public static final String ISSUE_QK_LOOKAHEAD_DESCENDING = "issue_qk_lookahead_descending";
    /** attention/mla_swa_sm90/device/gemm.cuh:102 */
    public static final String ISSUE_QK_NONLOOKAHEAD_ASCENDING = "issue_qk_nonlookahead_ascending";
    /** attention/mla_swa_sm90/device/gemm.cuh:58 */
    public static final String ISSUE_QK_READY_LOOKAHEAD_SINGLE = "issue_qk_ready_lookahead_single";
    /** attention/mla_swa_sm90/device/gemm.cuh:116 */
    public static final String ISSUE_QK_READY_ORDER_LOOKAHEAD = "issue_qk_ready_order_lookahead";
    /** attention/mla_swa_sm90/device/gemm.cuh:16 */
    public static final String ISSUE_QK_READY_PAIR = "issue_qk_ready_pair";
    /** attention/mla_swa_sm90/device/gemm.cuh:31 */
    public static final String ISSUE_QK_READY_SINGLE = "issue_qk_ready_single";
    /** attention/mla_swa_sm90/device/gemm.cuh:2 */
    public static final String ISSUE_QK_TILE_OPS = "issue_qk_tile_ops";
    /** attention/mla_swa_sm90/device/wgmma.cuh:2 */
    public static final String ISSUE_WGMMA = "issue_wgmma";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1155 */
    public static final String ITEM_DECODE = "item_decode";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:542 */
    public static final String ITEM_GEMM = "item_gemm";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:837 */
    public static final String ITEM_GEMM4 = "item_gemm4";
    /** comm/moe_alltoall_sentinel.cuh:841 */
    public static final String JOIN_GROUPS = "join_groups";
    /** gemm/svdquant_sm120_prefix_route.h:40 */
    public static final String K3_ROW_OF = "k3_row_of";
    /** attention/prefill.cuh:554 */
    public static final String K_FRAG_APPLY_LLAMA_ROPE = "k_frag_apply_llama_rope";
    /** attention/sm120/nvfp4_attention_sm120/common/block_info.h:52 */
    public static final String K_OFFSET = "k_offset";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:77 */
    public static final String K_PIPELINE = "k_pipeline";
    /** attention/prefill.cuh:295 */
    public static final String K_SCALE_SMEM_PTR = "k_scale_smem_ptr";
    /** attention/prefill.cuh:270 */
    public static final String K_SF_SMEM_PTR = "k_sf_smem_ptr";
    /** attention/persistent.cuh:307 */
    public static final String K_SMEM = "k_smem";
    /** attention/prefill.cuh:2845 */
    public static final String K_SMEM_BF16 = "k_smem_bf16";
    /** attention/prefill.cuh:1350 */
    public static final String K_SMEM_INPLACE_APPLY_ROTARY = "k_smem_inplace_apply_rotary";
    /** top_p_renorm_specialized.cuh:188 */
    public static final String KEPT_F64 = "kept_f64";
    /** cake_blackwell_softmax.cuh:31 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_BOOTSTRAP_SEED = "kernel_flashinfer_blackwell_softmax_bootstrap_seed";
    /** cake_blackwell_softmax.cuh:138 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T10 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t10";
    /** cake_blackwell_softmax.cuh:141 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T10_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t10_pdl";
    /** cake_blackwell_softmax.cuh:144 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T13 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t13";
    /** cake_blackwell_softmax.cuh:147 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T13_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t13_pdl";
    /** cake_blackwell_softmax.cuh:132 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t8";
    /** cake_blackwell_softmax.cuh:135 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C10_T8_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c10_t8_pdl";
    /** cake_blackwell_softmax.cuh:156 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T10 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t10";
    /** cake_blackwell_softmax.cuh:159 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T10_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t10_pdl";
    /** cake_blackwell_softmax.cuh:162 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T11 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t11";
    /** cake_blackwell_softmax.cuh:165 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T11_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t11_pdl";
    /** cake_blackwell_softmax.cuh:150 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t8";
    /** cake_blackwell_softmax.cuh:153 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C12_T8_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c12_t8_pdl";
    /** cake_blackwell_softmax.cuh:85 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4";
    /** cake_blackwell_softmax.cuh:88 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4_pdl";
    /** cake_blackwell_softmax.cuh:107 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4_S4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4_s4";
    /** cake_blackwell_softmax.cuh:121 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4_S4_LAT = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4_s4_lat";
    /** cake_blackwell_softmax.cuh:124 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4_S4_LAT_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4_s4_lat_pdl";
    /** cake_blackwell_softmax.cuh:110 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T4_S4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t4_s4_pdl";
    /** cake_blackwell_softmax.cuh:91 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t8";
    /** cake_blackwell_softmax.cuh:94 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C16_T8_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c16_t8_pdl";
    /** cake_blackwell_softmax.cuh:55 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C1_T4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c1_t4";
    /** cake_blackwell_softmax.cuh:58 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C1_T4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c1_t4_pdl";
    /** cake_blackwell_softmax.cuh:61 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C2_T4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c2_t4";
    /** cake_blackwell_softmax.cuh:64 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C2_T4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c2_t4_pdl";
    /** cake_blackwell_softmax.cuh:67 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C4_T4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c4_t4";
    /** cake_blackwell_softmax.cuh:70 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C4_T4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c4_t4_pdl";
    /** cake_blackwell_softmax.cuh:73 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4";
    /** cake_blackwell_softmax.cuh:76 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4_pdl";
    /** cake_blackwell_softmax.cuh:101 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4_S4 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4_s4";
    /** cake_blackwell_softmax.cuh:115 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4_S4_LAT = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4_s4_lat";
    /** cake_blackwell_softmax.cuh:118 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4_S4_LAT_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4_s4_lat_pdl";
    /** cake_blackwell_softmax.cuh:104 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T4_S4_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t4_s4_pdl";
    /** cake_blackwell_softmax.cuh:79 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t8";
    /** cake_blackwell_softmax.cuh:82 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_C8_T8_PDL = "kernel_flashinfer_blackwell_softmax_cached_cluster_c8_t8_pdl";
    /** cake_blackwell_softmax.cuh:178 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_PERSISTENT_C16_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_persistent_c16_t8";
    /** cake_blackwell_softmax.cuh:175 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_CACHED_CLUSTER_PERSISTENT_C8_T8 = "kernel_flashinfer_blackwell_softmax_cached_cluster_persistent_c8_t8";
    /** cake_blackwell_softmax.cuh:35 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_FOLLOWUP_ROWWISE = "kernel_flashinfer_blackwell_softmax_followup_rowwise";
    /** cake_blackwell_softmax.cuh:39 */
    public static final String KERNEL_FLASHINFER_BLACKWELL_SOFTMAX_FOLLOWUP_WARP = "kernel_flashinfer_blackwell_softmax_followup_warp";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:431 */
    public static final String KERNEL_IS_STREAMK_SM120 = "kernel_is_streamk_sm120";
    /** comm/pcie_ipc_ce_sm120.cuh:30 */
    public static final String KERNEL_PCIE_IPC_CE_SM120_BINARY_WAIT_CLEAR = "kernel_pcie_ipc_ce_sm120_binary_wait_clear";
    /** attention/mla.cuh:371 */
    public static final String KPE_DST = "kpe_dst";
    /** attention/mla_hopper.cuh:297 */
    public static final String KPE_SMEM = "kpe_smem";
    /** attention/mla.cuh:370 */
    public static final String KPE_SRC = "kpe_src";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:205 */
    public static final String KV_BUF = "kv_buf";
    /** attention/mla_swa_sm90/device/tma.cuh:2 */
    public static final String KV_CACHE_HINT = "kv_cache_hint";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:103 */
    public static final String KV_FP4 = "kv_fp4";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:65 */
    public static final String KV_FP8 = "kv_fp8";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:68 */
    public static final String KV_ROPE = "kv_rope";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:106 */
    public static final String KV_SC = "kv_sc";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:208 */
    public static final String KV_SCALE_BUF = "kv_scale_buf";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:56 */
    public static final String KV_SCALE_FP32 = "kv_scale_fp32";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:22 */
    public static final String KV_SCALES = "kv_scales";
    /** attention/prefill.cuh:286 */
    public static final String KV_SMEM_REPACK_PTR = "kv_smem_repack_ptr";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:61 */
    public static final String KVSW = "kvsw";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:221 */
    public static final String L_SMEM = "l_smem";
    /** comm/trtllm_allreduce.cuh:1712 */
    public static final String LAMPORTINITIALIZE = "lamportInitialize";
    /** comm/trtllm_allreduce.cuh:1723 */
    public static final String LAMPORTINITIALIZEALL = "lamportInitializeAll";
    /** comm/trtllm_allreduce.cuh:1140 */
    public static final String LAMPORT_INITIALIZE_KERNEL = "lamport_initialize_kernel";
    /** comm/trtllm_allreduce.cuh:1149 */
    public static final String LAMPORT_INITIALIZE_KERNEL_LAUNCHER = "lamport_initialize_kernel_launcher";
    /** comm/trtllm_allreduce.cuh:704 */
    public static final String LAMPORT_STYLE_ONE_SHOT_ALL_REDUCE_NORM_KERNEL = "lamport_style_one_shot_all_reduce_norm_kernel";
    /** comm/trtllm_allreduce.cuh:798 */
    public static final String LAMPORT_STYLE_ONE_SHOT_ALL_REDUCE_NORM_KERNEL_LAUNCHER = "lamport_style_one_shot_all_reduce_norm_kernel_launcher";
    /** comm/moe_alltoall_sentinel.cuh:235 */
    public static final String LANDING_ROW = "landing_row";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:33 */
    public static final String LANE_ID = "lane_id";
    /** comm/pcie_ipc_all_reduce.cuh:328 */
    public static final String LANE_TO_FLOAT2 = "lane_to_float2";
    /** mamba/common.cuh:36 */
    public static final String LARGESTPOW2DIVISOR = "largestPow2Divisor";
    /** comm/pcie_ipc_all_reduce.cuh:2244 */
    public static final String LAUNCH_2 = "launch";
    /** mamba/launch_checkpointing_ssu.cuh:400 */
    public static final String LAUNCHCHECKPOINTINGSSU = "launchCheckpointingSsu";
    /** mamba/launch_checkpointing_ssu.cuh:62 */
    public static final String LAUNCHCHECKPOINTINGSSUIMPL = "launchCheckpointingSsuImpl";
    /** norm/fused_dit_layernorm.cuh:855 */
    public static final String LAUNCHFUSEDLAYERNORM = "launchFusedLayerNorm";
    /** norm/fused_qk_rmsnorm_rope.cuh:652 */
    public static final String LAUNCHFUSEDQKNORMROPE = "launchFusedQKNormRope";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:516 */
    public static final String LAUNCHSMOOTHQUANTIZEFAST = "launchSmoothQuantizeFast";
    /** top_p_renorm_specialized.cuh:767 */
    public static final String LAUNCH_CONFIG = "launch_config";
    /** comm/pcie_ipc_all_gather.cuh:509 */
    public static final String LAUNCH_COPY_ENGINE = "launch_copy_engine";
    /** attention/sparse_mla_sm120/execution/dsv4_nvfp4_launch.cuh:13 */
    public static final String LAUNCH_DECODE = "launch_decode";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:68 */
    public static final String LAUNCH_DSV41_BF16_PREFILL = "launch_dsv41_bf16_prefill";
    /** fast_topk_clusters_exact.cuh:587 */
    public static final String LAUNCH_FAST_TOPK_CLUSTERS_EXACT = "launch_fast_topk_clusters_exact";
    /** fast_topk_clusters_exact.cuh:625 */
    public static final String LAUNCH_FAST_TOPK_CLUSTERS_EXACT_PAGE_TABLE_TRANSFORM = "launch_fast_topk_clusters_exact_page_table_transform";
    /** fast_topk_clusters_exact.cuh:662 */
    public static final String LAUNCH_FAST_TOPK_CLUSTERS_EXACT_RAGGED_TRANSFORM = "launch_fast_topk_clusters_exact_ragged_transform";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:655 */
    public static final String LAUNCH_FUSED_MOE_KERNEL_UP_DOWN_ACC = "launch_fused_moe_kernel_up_down_acc";
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:318 */
    public static final String LAUNCH_FUSED_MOE_KERNEL_UP_DOWN_ACC_GEMV = "launch_fused_moe_kernel_up_down_acc_gemv";
    /** colonels/fused_moe_w8a8_up_down_acc.cuh:566 */
    public static final String LAUNCH_FUSED_MOE_KERNEL_UP_DOWN_ACC_IMPL = "launch_fused_moe_kernel_up_down_acc_impl";
    /** attention/mla_swa_sm90/device/tma.cuh:9 */
    public static final String LAUNCH_KV_TMA = "launch_kv_tma";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:906 */
    public static final String LAUNCH_LARGE_M_DYN_KERNEL = "launch_large_m_dyn_kernel";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:247 */
    public static final String LAUNCH_M537_MIXED_KERNEL = "launch_m537_mixed_kernel";
    /** comm/trtllm_allreduce_fusion.cuh:1801 */
    public static final String LAUNCH_ONESHOT_LAMPORT = "launch_oneshot_lamport";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1432 */
    public static final String LAUNCH_ONESHOT_MOEFINALIZE_LAMPORT = "launch_oneshot_moefinalize_lamport";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1101 */
    public static final String LAUNCH_ONESHOT_MOEREDUCE_LAMPORT = "launch_oneshot_moereduce_lamport";
    /** attention/sparse_mla_sm120/execution/dsv4_nvfp4_launch.cuh:77 */
    public static final String LAUNCH_PREFILL = "launch_prefill";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:143 */
    public static final String LAUNCH_PREFILL_MG = "launch_prefill_mg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:203 */
    public static final String LAUNCH_PREFILL_MG_DUAL = "launch_prefill_mg_dual";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:170 */
    public static final String LAUNCH_PREFILL_MG_DUAL_FULLTILE = "launch_prefill_mg_dual_fulltile";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:87 */
    public static final String LAUNCH_PREFILL_SG = "launch_prefill_sg";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:116 */
    public static final String LAUNCH_PREFILL_SWAPAB = "launch_prefill_swapab";
    /** comm/pcie_ipc_all_gather.cuh:583 */
    public static final String LAUNCH_SM = "launch_sm";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:453 */
    public static final String LAUNCH_SMALL_M_DYN_KERNEL = "launch_small_m_dyn_kernel";
    /** comm/pcie_ipc_all_gather.cuh:560 */
    public static final String LAUNCH_STATIC_RANK = "launch_static_rank";
    /** top_p_renorm_specialized.cuh:711 */
    public static final String LAUNCH_T = "launch_t";
    /** fast_topk_clusters_exact.cuh:558 */
    public static final String LAUNCH_TOPK_CLUSTER_KERNEL = "launch_topk_cluster_kernel";
    /** comm/trtllm_allreduce_fusion.cuh:1822 */
    public static final String LAUNCH_TWOSHOT_SYNC = "launch_twoshot_sync";
    /** mamba/conversion.cuh:102 */
    public static final String LAYER_PHILOX_SEED = "layer_philox_seed";
    /** norm/fused_dit_layernorm.cuh:821 */
    public static final String LAYERNORM_MODE = "layernorm_mode";
    /** norm/fused_dit_layernorm.cuh:796 */
    public static final String LAYERNORM_MODE_IMPL = "layernorm_mode_impl";
    /** colonels/fused_moe_w8a8_up_down_acc.cuh:134 */
    public static final String LAYOUT_2 = "layout";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:50 */
    public static final String LDA = "ldA";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:32 */
    public static final String LDB = "ldB";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:42 */
    public static final String LDB_GLOBAL = "ldB_global";
    /** megamoe/detail/ptx.cuh:238 */
    public static final String LD_ACQ = "ld_acq";
    /** megamoe/detail/ptx.cuh:307 */
    public static final String LD_ACQ_GPU = "ld_acq_gpu";
    /** megamoe/detail/ptx.cuh:244 */
    public static final String LD_ACQ_SYS = "ld_acq_sys";
    /** topk.cuh:82 */
    public static final String LD_ACQUIRE = "ld_acquire";
    /** fused_moe/bf16_moe_decode_sm103.cuh:218 */
    public static final String LD_ACQUIRE64 = "ld_acquire64";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1652 */
    public static final String LD_ACQUIRE_CTA_S = "ld_acquire_cta_s";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:67 */
    public static final String LD_ACQUIRE_GLOBAL = "ld_acquire_global";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:284 */
    public static final String LD_ACQUIRE_GPU = "ld_acquire_gpu";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:279 */
    public static final String LD_ACQUIRE_SYS = "ld_acquire_sys";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:55 */
    public static final String LD_ACQUIRE_SYS_GLOBAL = "ld_acquire_sys_global";
    /** mhc/mhc_pre_glm/compact_t256.cuh:126 */
    public static final String LD_CLUSTER = "ld_cluster";
    /** mhc/mhc_pre_glm/compact_t256.cuh:131 */
    public static final String LD_CLUSTER_V4 = "ld_cluster_v4";
    /** mhc/mhc_pre_glm/compact_t256.cuh:139 */
    public static final String LD_CLUSTER_V4_B32 = "ld_cluster_v4_b32";
    /** comm/trtllm_allreduce_fusion.cuh:1221 */
    public static final String LD_FLAG = "ld_flag";
    /** comm/vllm_custom_all_reduce.cuh:165 */
    public static final String LD_FLAG_ACQUIRE = "ld_flag_acquire";
    /** comm/vllm_custom_all_reduce.cuh:179 */
    public static final String LD_FLAG_VOLATILE = "ld_flag_volatile";
    /** vec_dtypes.cuh:46 */
    public static final String LD_GLOBAL_ACQUIRE = "ld_global_acquire";
    /** vec_dtypes.cuh:59 */
    public static final String LD_GLOBAL_VOLATILE = "ld_global_volatile";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:50 */
    public static final String LD_KEEP = "ld_keep";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:58 */
    public static final String LD_KEEPF = "ld_keepf";
    /** colonels/fused_moe_helpers.cuh:1190 */
    public static final String LD_MATRIX_X2 = "ld_matrix_x2";
    /** colonels/fused_moe_helpers.cuh:1196 */
    public static final String LD_MATRIX_X4 = "ld_matrix_x4";
    /** utils.cuh:539 */
    public static final String LD_NA_GLOBAL_S16 = "ld_na_global_s16";
    /** utils.cuh:555 */
    public static final String LD_NA_GLOBAL_V1 = "ld_na_global_v1";
    /** utils.cuh:564 */
    public static final String LD_NA_GLOBAL_V2 = "ld_na_global_v2";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:87 */
    public static final String LD_NC_GLOBAL = "ld_nc_global";
    /** fused_moe/bf16_moe_decode_sm103.cuh:245 */
    public static final String LD_RELAXED64 = "ld_relaxed64";
    /** megamoe/detail/ptx.cuh:135 */
    public static final String LD_SHARED = "ld_shared";
    /** comm/allreduce_fusion_ws2_specialized.cuh:170 */
    public static final String LD_STREAM = "ld_stream";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:55 */
    public static final String LD_STREAM_L2 = "ld_stream_l2";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/a003_kernel.cuh:77 */
    public static final String LD_UNIFORMF = "ld_uniformf";
    /** comm/allreduce_fusion_ws2_specialized.cuh:145 */
    public static final String LD_VOLATILE = "ld_volatile";
    /** comm/allreduce_fusion_ws2_specialized.cuh:164 */
    public static final String LD_VOLATILE16 = "ld_volatile16";
    /** comm/allreduce_fusion_ws2_specialized.cuh:160 */
    public static final String LD_VOLATILE2 = "ld_volatile2";
    /** comm/allreduce_fusion_ws2_specialized.cuh:154 */
    public static final String LD_VOLATILE32 = "ld_volatile32";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1657 */
    public static final String LD_VOLATILE_S = "ld_volatile_s";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:38 */
    public static final String LDA_2 = "lda";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:29 */
    public static final String LDB_2 = "ldb";
    /** fused_moe/bf16_moe_decode_sm103.cuh:237 */
    public static final String LDCG2 = "ldcg2";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:123 */
    public static final String LDCG4 = "ldcg4";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:58 */
    public static final String LDF = "ldf";
    /** trtllm/common/cudaTypeUtils.cuh:33 */
    public static final String LDG = "ldg";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:233 */
    public static final String LDG128 = "ldg128";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:170 */
    public static final String LDG128B = "ldg128b";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:180 */
    public static final String LDG128P = "ldg128p";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:240 */
    public static final String LDG256 = "ldg256";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:195 */
    public static final String LDG256B = "ldg256b";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:201 */
    public static final String LDG256P = "ldg256p";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:212 */
    public static final String LDG32 = "ldg32";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:207 */
    public static final String LDG64 = "ldg64";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:217 */
    public static final String LDG8 = "ldg8";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:127 */
    public static final String LDM2 = "ldm2";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:129 */
    public static final String LDM2T_B8 = "ldm2t_b8";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:123 */
    public static final String LDM4 = "ldm4";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:132 */
    public static final String LDM4T = "ldm4t";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:614 */
    public static final String LDM_A4 = "ldm_a4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:628 */
    public static final String LDM_B4 = "ldm_b4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:77 */
    public static final String LDM_BF16_A4 = "ldm_bf16_a4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:663 */
    public static final String LDM_BF16_B2 = "ldm_bf16_b2";
    /** mhc/mhc_pre_glm/compact_t256.cuh:65 */
    public static final String LDMAT2 = "ldmat2";
    /** mhc/mhc_pre_glm/compact_t256.cuh:59 */
    public static final String LDMAT4 = "ldmat4";
    /** fused_moe/bf16_moe_decode_sm103.cuh:331 */
    public static final String LDMATRIX2 = "ldmatrix2";
    /** fused_moe/bf16_moe_decode_sm103.cuh:321 */
    public static final String LDMATRIX4 = "ldmatrix4";
    /** fused_moe/bf16_moe_decode_sm103.cuh:326 */
    public static final String LDMATRIX4_SMEM = "ldmatrix4_smem";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:99 */
    public static final String LDMATRIX_LOAD_A_BF16 = "ldmatrix_load_A_bf16";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:68 */
    public static final String LDMATRIX_LOAD_A_PACKED_16X32_BYTES = "ldmatrix_load_a_packed_16x32_bytes";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:78 */
    public static final String LDMATRIX_LOAD_A_PACKED_16X32_BYTES_LAYOUT = "ldmatrix_load_a_packed_16x32_bytes_layout";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:117 */
    public static final String LDMATRIX_LOAD_A_PACKED_16X32_BYTES_TRANS = "ldmatrix_load_a_packed_16x32_bytes_trans";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:90 */
    public static final String LDMATRIX_LOAD_B_PACKED_8X32_BYTES = "ldmatrix_load_b_packed_8x32_bytes";
    /** mma.cuh:69 */
    public static final String LDMATRIX_M8N8X4 = "ldmatrix_m8n8x4";
    /** mma.cuh:88 */
    public static final String LDMATRIX_M8N8X4_LEFT_HALF = "ldmatrix_m8n8x4_left_half";
    /** mma.cuh:107 */
    public static final String LDMATRIX_M8N8X4_RIGHT_HALF = "ldmatrix_m8n8x4_right_half";
    /** mma.cuh:126 */
    public static final String LDMATRIX_M8N8X4_TRANS = "ldmatrix_m8n8x4_trans";
    /** mma.cuh:145 */
    public static final String LDMATRIX_M8N8X4_TRANS_LEFT_HALF = "ldmatrix_m8n8x4_trans_left_half";
    /** mma.cuh:164 */
    public static final String LDMATRIX_M8N8X4_TRANS_RIGHT_HALF = "ldmatrix_m8n8x4_trans_right_half";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:51 */
    public static final String LDMATRIX_X2 = "ldmatrix_x2";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:108 */
    public static final String LDMATRIX_X2_TRANS_B8 = "ldmatrix_x2_trans_b8";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:43 */
    public static final String LDMATRIX_X4 = "ldmatrix_x4";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1582 */
    public static final String LDMATRIX_X4_ADDR = "ldmatrix_x4_addr";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:58 */
    public static final String LDMATRIX_X4_TRANS = "ldmatrix_x4_trans";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:47 */
    public static final String LDS = "lds";
    /** fused_moe/bf16_moe_decode_sm103.cuh:207 */
    public static final String LDS128 = "lds128";
    /** fused_moe/bf16_moe_decode_sm103.cuh:318 */
    public static final String LDS128_SWZ = "lds128_swz";
    /** comm/rdma_moe_alltoall/gin_layout.cuh:55 */
    public static final String LEGACY = "legacy";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2163 */
    public static final String LEGACY_SCORE_BUCKET4_DISPATCH = "legacy_score_bucket4_dispatch";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2131 */
    public static final String LEGACY_SCORE_BUCKET4_PACKED = "legacy_score_bucket4_packed";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:80 */
    public static final String LEGACY_ST_SCORE_V4 = "legacy_st_score_v4";
    /** comm/moe_alltoall_sentinel.cuh:570 */
    public static final String LIST_SOURCES = "list_sources";
    /** comm/moe_alltoall_sentinel.cuh:739 */
    public static final String LIST_TARGET_RANKS = "list_target_ranks";
    /** comm/allreduce_fusion_ws2_specialized.cuh:235 */
    public static final String LO = "lo";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:62 */
    public static final String LOAD = "load";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:350 */
    public static final String LOADBF16X8 = "loadBf16x8";
    /** trtllm/fmha/fmhaKernels.cuh:200 */
    public static final String LOADKERNELS = "loadKernels";
    /** comm/trtllm_mnnvl_allreduce.cuh:422 */
    public static final String LOADPACKED = "loadPacked";
    /** comm/trtllm_mnnvl_allreduce.cuh:438 */
    public static final String LOADPACKEDVOLATILE = "loadPackedVolatile";
    /** trtllm/fused_moe/RoutingKernel.cuh:132 */
    public static final String LOADSCALAR = "loadScalar";
    /** cp_async.cuh:72 */
    public static final String LOAD_128B = "load_128b";
    /** permuted_smem.cuh:161 */
    public static final String LOAD_128B_ASYNC = "load_128b_async";
    /** permuted_smem.cuh:175 */
    public static final String LOAD_64B_ASYNC = "load_64b_async";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:62 */
    public static final String LOAD_B = "load_B";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:52 */
    public static final String LOAD_C = "load_C";
    /** comm/pcie_ipc_all_reduce.cuh:171 */
    public static final String LOAD_ACQUIRE_I32 = "load_acquire_i32";
    /** comm/dcp_lse_reduce.cuh:96 */
    public static final String LOAD_ACQUIRE_SYS = "load_acquire_sys";
    /** comm/pcie_ipc_common.cuh:99 */
    public static final String LOAD_ACQUIRE_SYSTEM_U32 = "load_acquire_system_u32";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:268 */
    public static final String LOAD_ACTIVATION_ROW = "load_activation_row";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:347 */
    public static final String LOAD_ACTIVATION_ROW_CONTIGUOUS16 = "load_activation_row_contiguous16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:364 */
    public static final String LOAD_ACTIVATION_ROW_CONTIGUOUS16_L1_LAST = "load_activation_row_contiguous16_l1_last";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:46 */
    public static final String LOAD_AND_STAGE = "load_and_stage";
    /** colonels/fused_moe_helpers.cuh:957 */
    public static final String LOAD_ASYNC = "load_async";
    /** colonels/fused_moe_helpers.cuh:1262 */
    public static final String LOAD_ASYNC_2D_GATHER4 = "load_async_2d_gather4";
    /** colonels/fused_moe_helpers.cuh:991 */
    public static final String LOAD_ASYNC_3D = "load_async_3d";
    /** colonels/fused_moe_helpers.cuh:1083 */
    public static final String LOAD_ASYNC_3D_EVICT_FIRST = "load_async_3d_evict_first";
    /** colonels/fused_moe_helpers.cuh:1037 */
    public static final String LOAD_ASYNC_4D = "load_async_4d";
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:81 */
    public static final String LOAD_ASYNC_HORIZONTAL = "load_async_horizontal";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:144 */
    public static final String LOAD_B_2 = "load_b";
    /** mamba/kernel_checkpointing_ssu_main.cuh:238 */
    public static final String LOAD_CB_ASYNC = "load_cb_async";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1474 */
    public static final String LOAD_CB_FRAGA = "load_cb_fragA";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:815 */
    public static final String LOAD_CPASYNC = "load_cpasync";
    /** mamba/kernel_checkpointing_ssu_main.cuh:212 */
    public static final String LOAD_CUMADT = "load_cumAdt";
    /** mamba/kernel_checkpointing_ssu_main.cuh:224 */
    public static final String LOAD_CUMADT_ASYNC = "load_cumAdt_async";
    /** mamba/kernel_checkpointing_ssu_common.cuh:909 */
    public static final String LOAD_DATA = "load_data";
    /** attention/mla_swa_sm90/device/memory.cuh:130 */
    public static final String LOAD_DSM_FLOAT = "load_dsm_float";
    /** attention/mla_swa_sm90/device/memory.cuh:121 */
    public static final String LOAD_DSM_FLOAT2 = "load_dsm_float2";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:148 */
    public static final String LOAD_DT = "load_dt";
    /** megamoe/nvfp4_dequant.cuh:68 */
    public static final String LOAD_E2M1_UE4M3_LUT = "load_e2m1_ue4m3_lut";
    /** mhc/mhc_pre_glm/compact_small_split.cuh:152 */
    public static final String LOAD_FN_EVICT_LAST = "load_fn_evict_last";
    /** attention/prefill.cuh:1770 */
    public static final String LOAD_FP4_K_FRAG_SCALED = "load_fp4_k_frag_scaled";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:678 */
    public static final String LOAD_FP8_B_AS_BF16 = "load_fp8_b_as_bf16";
    /** norm/ln_silu_headers.cuh:364 */
    public static final String LOAD_FROM = "load_from";
    /** vec_dtypes.cuh:734 */
    public static final String LOAD_GLOBAL_ACQUIRE = "load_global_acquire";
    /** comm/pcie_ipc_common.cuh:135 */
    public static final String LOAD_GLOBAL_NC_U4 = "load_global_nc_u4";
    /** comm/pcie_ipc_common.cuh:79 */
    public static final String LOAD_GLOBAL_U32 = "load_global_u32";
    /** vec_dtypes.cuh:736 */
    public static final String LOAD_GLOBAL_VOLATILE = "load_global_volatile";
    /** comm/pcie_ipc_common.cuh:143 */
    public static final String LOAD_GLOBAL_VOLATILE_U4 = "load_global_volatile_u4";
    /** mamba/kernel_checkpointing_ssu_main.cuh:89 */
    public static final String LOAD_HEAD = "load_head";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1131 */
    public static final String LOAD_INIT = "load_init";
    /** attention/mla_hopper.cuh:275 */
    public static final String LOAD_KV = "load_kv";
    /** concat_mla.cuh:50 */
    public static final String LOAD_NOPE = "load_nope";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:26 */
    public static final String LOAD_NVFP4_LUT = "load_nvfp4_lut";
    /** attention/mla_hopper.cuh:797 */
    public static final String LOAD_O_SCALE_SMEM = "load_o_scale_smem";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:72 */
    public static final String LOAD_OLD_B = "load_old_B";
    /** mamba/kernel_checkpointing_ssu_common.cuh:655 */
    public static final String LOAD_OLD_DT_CUMADT = "load_old_dt_cumAdt";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2334 */
    public static final String LOAD_ORDER_BARRIER = "load_order_barrier";
    /** experimental/resserve/quant_utils.cuh:185 */
    public static final String LOAD_PACKED_VEC16 = "load_packed_vec16";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:753 */
    public static final String LOAD_PAGE_TABLE = "load_page_table";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:86 */
    public static final String LOAD_PHASE1_COEFFS = "load_phase1_coeffs";
    /** mamba/kernel_checkpointing_ssu_common.cuh:843 */
    public static final String LOAD_POST_PDL_WAIT_DATA = "load_post_pdl_wait_data";
    /** mamba/kernel_checkpointing_ssu_common.cuh:718 */
    public static final String LOAD_PRE_PDL_WAIT_DATA = "load_pre_pdl_wait_data";
    /** attention/mla_hopper.cuh:191 */
    public static final String LOAD_Q = "load_q";
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:59 */
    public static final String LOAD_Q_BF16_TO_SMEM = "load_q_bf16_to_smem";
    /** attention/prefill.cuh:1241 */
    public static final String LOAD_Q_GLOBAL_SMEM = "load_q_global_smem";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_q_stage.cuh:40 */
    public static final String LOAD_Q_VALUES = "load_q_values";
    /** comm/pcie_ipc_common.cuh:89 */
    public static final String LOAD_RELAXED_GPU_U32 = "load_relaxed_gpu_u32";
    /** mamba/kernel_checkpointing_ssu_common.cuh:423 */
    public static final String LOAD_RING_TILE_ASYNC = "load_ring_tile_async";
    /** concat_mla.cuh:54 */
    public static final String LOAD_ROPE = "load_rope";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1132 */
    public static final String LOAD_ROUTES = "load_routes";
    /** megamoe/mxfp4_dequant.cuh:150 */
    public static final String LOAD_SCALED_LUT = "load_scaled_lut";
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:125 */
    public static final String LOAD_SIMPLE = "load_simple";
    /** mamba/kernel_checkpointing_ssu_common.cuh:509 */
    public static final String LOAD_STATE_CTA = "load_state_cta";
    /** mamba/kernel_checkpointing_ssu_common.cuh:474 */
    public static final String LOAD_STATE_PER_WARP = "load_state_per_warp";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:509 */
    public static final String LOAD_TAIL = "load_tail";
    /** mamba/kernel_checkpointing_ssu_common.cuh:358 */
    public static final String LOAD_TILE_ASYNC = "load_tile_async";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1071 */
    public static final String LOAD_TMA = "load_tma";
    /** mamba/kernel_checkpointing_ssu_common.cuh:559 */
    public static final String LOAD_TREE_MASK_ROW = "load_tree_mask_row";
    /** comm/pcie_ipc_all_reduce.cuh:514 */
    public static final String LOAD_U4_VOLATILE = "load_u4_volatile";
    /** comm/moe_alltoall_sentinel.cuh:197 */
    public static final String LOAD_VOLATILE = "load_volatile";
    /** comm/pcie_ipc_all_reduce.cuh:269 */
    public static final String LOAD_VOLATILE_I32 = "load_volatile_i32";
    /** comm/moe_alltoall_sentinel.cuh:205 */
    public static final String LOAD_VOLATILE_INT = "load_volatile_int";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:496 */
    public static final String LOAD_WEIGHT_VECTOR = "load_weight_vector";
    /** comm/moe_alltoall_sentinel.cuh:409 */
    public static final String LOAD_WIRE_VECTOR = "load_wire_vector";
    /** mamba/kernel_checkpointing_ssu_main.cuh:187 */
    public static final String LOAD_X = "load_x";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2518 */
    public static final String LOCAL_COLLECTIVE_EPILOGUE = "local_collective_epilogue";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_k.cuh:97 */
    public static final String LOCAL_TILE = "local_tile";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/resources.cuh:47 */
    public static final String LOCATE = "locate";
    /** comm/moe_alltoall_sentinel.cuh:401 */
    public static final String LOCATE_WIRE_VECTOR = "locate_wire_vector";
    /** mamba/kernel_checkpointing_ssu_common.cuh:225 */
    public static final String LOG2_POW2 = "log2_pow2";
    /** trtllm/fused_moe/RoutingKernel.cuh:116 */
    public static final String LOGCOOPLAUNCHSMCOUNTS = "logCoopLaunchSMCounts";
    /** attention/prefill.cuh:1972 */
    public static final String LOGITS_MASK = "logits_mask";
    /** attention/mla_hopper.cuh:550 */
    public static final String LOGITS_MASK_ = "logits_mask_";
    /** attention/prefill.cuh:2016 */
    public static final String LOGITS_MASK_MULTI_ITEM_SCORING = "logits_mask_multi_item_scoring";
    /** attention/prefill.cuh:1904 */
    public static final String LOGITS_TRANSFORM = "logits_transform";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:83 */
    public static final String LOP3EA = "lop3ea";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:277 */
    public static final String LOSES_BITS = "loses_bits";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:288 */
    public static final String LOSES_CHUNK = "loses_chunk";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:47 */
    public static final String LOW_PRECISION_COMBINE = "low_precision_combine";
    /** mamba/seq_chunk_cumsum.cuh:37 */
    public static final String LOWER_BOUND_SEQ_ID = "lower_bound_seq_id";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:93 */
    public static final String LSE2 = "lse2";
    /** attention/mla_swa_sm90/device/sync.cuh:39 */
    public static final String M16_DSM_WG_SYNC = "m16_dsm_wg_sync";
    /** attention/mla_swa_sm90/device/mailbox.cuh:184 */
    public static final String M16_READY_ACK_PV = "m16_ready_ack_pv";
    /** attention/mla_swa_sm90/device/mailbox.cuh:262 */
    public static final String M16_READY_ACK_QK = "m16_ready_ack_qk";
    /** attention/mla_swa_sm90/device/sync.cuh:2 */
    public static final String M16_TERMINAL_PAGE_IS_MASKED = "m16_terminal_page_is_masked";
    /** mma.cuh:521 */
    public static final String M16K16_ROWSUM_F16F16F32 = "m16k16_rowsum_f16f16f32";
    /** mma.cuh:482 */
    public static final String M16K32_ROWSUM_F8F8F32 = "m16k32_rowsum_f8f8f32";
    /** attention/mla_swa_sm90/device/softmax.cuh:2 */
    public static final String M32_DEAD_ROPE_SCORE = "m32_dead_rope_score";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:12 */
    public static final String M32_LOOKAHEAD_OWNER_SLICES = "m32_lookahead_owner_slices";
    /** attention/mla_swa_sm90/device/sync.cuh:33 */
    public static final String M32_P0_P_FREE = "m32_p0_p_free";
    /** attention/mla_swa_sm90/device/sync.cuh:31 */
    public static final String M32_P0_P_READY = "m32_p0_p_ready";
    /** attention/mla_swa_sm90/device/sync.cuh:23 */
    public static final String M32_P0_QK_WARPGROUP_BARRIER = "m32_p0_qk_warpgroup_barrier";
    /** attention/mla_swa_sm90/device/sync.cuh:74 */
    public static final String M32_P0_SCORE_READY_CONSUMER = "m32_p0_score_ready_consumer";
    /** attention/mla_swa_sm90/device/sync.cuh:27 */
    public static final String M32_P0_SCORE_READY_PRODUCER = "m32_p0_score_ready_producer";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:218 */
    public static final String M_SMEM = "m_smem";
    /** mamba/kernel_checkpointing_ssu_main.cuh:931 */
    public static final String MAIN_MAXNREG = "main_maxnreg";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:21 */
    public static final String MAIN_PAGE_SUPPORTED = "main_page_supported";
    /** experimental/resserve/kext_pack16.cuh:54 */
    public static final String MAIN_QUANT16 = "main_quant16";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2275 */
    public static final String MAINLOOP_PIPELINE = "mainloop_pipeline";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:52 */
    public static final String MAKECMPVAL = "makeCmpVal";
    /** trtllm/fmha/kernelParams.h:355 */
    public static final String MAKESHAPEKV = "makeShapeKv";
    /** trtllm/fmha/kernelParams.h:385 */
    public static final String MAKESTRIDEKV = "makeStrideKv";
    /** trtllm/fmha/kernelParams.h:420 */
    public static final String MAKETMASHAPESTRIDEKV = "makeTmaShapeStrideKv";
    /** trtllm/fmha/kernelParams.h:491 */
    public static final String MAKETMASHAPESTRIDEKVSF = "makeTmaShapeStrideKvSf";
    /** trtllm/fmha/kernelParams.h:307 */
    public static final String MAKETMASHAPESTRIDEO = "makeTmaShapeStrideO";
    /** trtllm/fmha/kernelParams.h:207 */
    public static final String MAKETMASHAPESTRIDEQ = "makeTmaShapeStrideQ";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1425 */
    public static final String MAKE_A_S2R = "make_a_s2r";
    /** mamba/kernel_checkpointing_ssu_common.cuh:285 */
    public static final String MAKE_ALIASED_SWIZZLED_LAYOUT_RC = "make_aliased_swizzled_layout_rc";
    /** trtllm/common/cudaBf16Fallbacks.cuh:190 */
    public static final String MAKE_BFLOAT162 = "make_bfloat162";
    /** attention/blackwell/kernel/sm100_mla_tile_scheduler.hpp:70 */
    public static final String MAKE_COORD = "make_coord";
    /** comm/pcie_ipc_all_gather.cuh:495 */
    public static final String MAKE_COPY_ENGINE_BARRIER_PARAMS = "make_copy_engine_barrier_params";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:869 */
    public static final String MAKE_COTILED_COPY = "make_cotiled_copy";
    /** attention/blackwell/kernel/gather_tensor.hpp:122 */
    public static final String MAKE_CUSTOM_STRIDE_LAYOUT = "make_custom_stride_layout";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/delta_correction.cuh:68 */
    public static final String MAKE_DELTA_S_LAMBDA = "make_delta_s_lambda";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:89 */
    public static final String MAKE_DESC = "make_desc";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:97 */
    public static final String MAKE_DESC_SW128 = "make_desc_sw128";
    /** comm/trtllm_moe_allreduce_fusion.cuh:45 */
    public static final String MAKE_FLOAT2 = "make_float2";
    /** attention/blackwell/kernel/gather_tensor.hpp:133 */
    public static final String MAKE_GATHER_TENSOR = "make_gather_tensor";
    /** comm/trtllm_moe_allreduce_fusion.cuh:133 */
    public static final String MAKE_HALF2 = "make_half2";
    /** comm/allreduce_fusion_ws2_specialized.cuh:336 */
    public static final String MAKE_INT4 = "make_int4";
    /** comm/pcie_ipc_all_gather.cuh:475 */
    public static final String MAKE_KERNEL_PARAMS = "make_kernel_params";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:341 */
    public static final String MAKE_L2_EVICT_LAST_POLICY = "make_l2_evict_last_policy";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/delta_correction.cuh:55 */
    public static final String MAKE_LAMBDA = "make_lambda";
    /** attention/sm120/nvfp4_attention_sm120/utils/layout.cuh:29 */
    public static final String MAKE_LAYOUT = "make_layout";
    /** gemm/tgv_gemm.cuh:87 */
    public static final String MAKE_LAYOUT_A = "make_layout_A";
    /** gemm/tgv_gemm.cuh:103 */
    public static final String MAKE_LAYOUT_B = "make_layout_B";
    /** gemm/tgv_gemm.cuh:131 */
    public static final String MAKE_LAYOUT_BIAS = "make_layout_Bias";
    /** gemm/tgv_gemm.cuh:119 */
    public static final String MAKE_LAYOUT_C = "make_layout_C";
    /** megamoe/detail/ptx.cuh:60 */
    public static final String MAKE_LONGLONG4_T = "make_longlong4_t";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:136 */
    public static final String MAKE_LORA_MMA = "make_lora_mma";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/delta_correction.cuh:61 */
    public static final String MAKE_NOOP_LAMBDA = "make_noop_lambda";
    /** comm/pcie_ipc_all_reduce.cuh:2222 */
    public static final String MAKE_PEER_VIEWS = "make_peer_views";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:103 */
    public static final String MAKE_PIPELINE_STATE = "make_pipeline_state";
    /** megamoe/mxfp4_dequant.cuh:74 */
    public static final String MAKE_SCALED_LUT = "make_scaled_lut";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:99 */
    public static final String MAKE_SM120_LORA_SUBTILE_HOOK = "make_sm120_lora_subtile_hook";
    /** attention/hopper.cuh:241 */
    public static final String MAKE_SMEM_DESC = "make_smem_desc";
    /** colonels/fused_moe_helpers.cuh:76 */
    public static final String MAKE_SMEM_DESCRIPTOR = "make_smem_descriptor";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1403 */
    public static final String MAKE_STATE_B_S2R = "make_state_b_s2r";
    /** mamba/kernel_checkpointing_ssu_common.cuh:253 */
    public static final String MAKE_SWIZZLED_LAYOUT_RC = "make_swizzled_layout_rc";
    /** mamba/kernel_checkpointing_ssu_common.cuh:316 */
    public static final String MAKE_SWIZZLED_LAYOUT_RC_TRANSPOSE = "make_swizzled_layout_rc_transpose";
    /** attention/hopper/utils.cuh:153 */
    public static final String MAKE_TENSOR = "make_tensor";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1429 */
    public static final String MAKE_TILED_COPY_A = "make_tiled_copy_A";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1407 */
    public static final String MAKE_TILED_COPY_B = "make_tiled_copy_B";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:591 */
    public static final String MAKE_TILED_COPY_D = "make_tiled_copy_D";
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:579 */
    public static final String MAKE_TILED_COPY_S = "make_tiled_copy_S";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:97 */
    public static final String MAKE_TMA_LOADER = "make_tma_loader";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:102 */
    public static final String MAKE_TMA_STORER = "make_tma_storer";
    /** mamba/kernel_checkpointing_ssu_common.cuh:587 */
    public static final String MAKE_TREE_SCAN_PLAN = "make_tree_scan_plan";
    /** comm/moe_alltoall_sentinel.cuh:351 */
    public static final String MAKE_UINT2 = "make_uint2";
    /** comm/moe_alltoall_sentinel.cuh:326 */
    public static final String MAKE_UINT4 = "make_uint4";
    /** mamba/common.cuh:50 */
    public static final String MAKE_ZEROS = "make_zeros";
    /** megamoe/sym_buffer.cuh:31 */
    public static final String MAP_2 = "map";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1896 */
    public static final String MARK_CANDIDATES = "mark_candidates";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1879 */
    public static final String MARK_CANDIDATES_PAD = "mark_candidates_pad";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:93 */
    public static final String MASK_IDX_PAST_LEN = "mask_idx_past_len";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:601 */
    public static final String MASK_V_SUFFIX = "mask_v_suffix";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:60 */
    public static final String MATH_REGISTERS = "math_registers";
    /** attention/hopper.cuh:237 */
    public static final String MATRIX_DESCRIPTOR_ENCODE = "matrix_descriptor_encode";
    /** attention/scheduler.cuh:1011 */
    public static final String MAX = "max";
    /** trtllm/fused_moe/RoutingKernel.h:275 */
    public static final String MAXTOKENSMULTITILECLUSTER = "maxTokensMultiTileCluster";
    /** comm/allreduce_fusion_ws2_specialized.cuh:675 */
    public static final String MAX_GRID = "max_grid";
    /** attention/persistent_template.cuh:41 */
    public static final String MAX_THREADS = "max_threads";
    /** attention/blackwell/device/sm100_mla.hpp:153 */
    public static final String MAXIMUM_ACTIVE_BLOCKS = "maximum_active_blocks";
    /** trtllm/fused_moe/runner.h:74 */
    public static final String MAYBEGETMINTOKENCOUNT = "maybeGetMinTokenCount";
    /** comm/allreduce_fusion_ws2_specialized.cuh:373 */
    public static final String MBAR_ARRIVE = "mbar_arrive";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:589 */
    public static final String MBAR_ARRIVE_EXPECT = "mbar_arrive_expect";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:386 */
    public static final String MBAR_ARRIVE_RANK0 = "mbar_arrive_rank0";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:74 */
    public static final String MBAR_EMPTY = "mbar_empty";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:231 */
    public static final String MBAR_EXPECT = "mbar_expect";
    /** fused_moe/bf16_moe_decode_sm103.cuh:131 */
    public static final String MBAR_EXPECT_ARRIVE = "mbar_expect_arrive";
    /** comm/allreduce_fusion_ws2_specialized.cuh:366 */
    public static final String MBAR_EXPECT_TX = "mbar_expect_tx";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:71 */
    public static final String MBAR_FULL = "mbar_full";
    /** comm/allreduce_fusion_ws2_specialized.cuh:361 */
    public static final String MBAR_INIT = "mbar_init";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:120 */
    public static final String MBAR_INIT1 = "mbar_init1";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:88 */
    public static final String MBAR_INIT_EXPECT = "mbar_init_expect";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:574 */
    public static final String MBAR_INIT_PUBLISH = "mbar_init_publish";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:230 */
    public static final String MBAR_KV = "mbar_kv";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:118 */
    public static final String MBAR_VT = "mbar_vt";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:256 */
    public static final String MBAR_VT_EMPTY = "mbar_vt_empty";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:253 */
    public static final String MBAR_VT_FULL = "mbar_vt_full";
    /** comm/allreduce_fusion_ws2_specialized.cuh:378 */
    public static final String MBAR_WAIT = "mbar_wait";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:260 */
    public static final String MBAR_WAIT_CLUSTER = "mbar_wait_cluster";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:188 */
    public static final String MBAR_WAIT_HOT = "mbar_wait_hot";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:96 */
    public static final String MBAR_WAIT_LOCAL = "mbar_wait_local";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:276 */
    public static final String MBAR_WAIT_TC = "mbar_wait_tc";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:73 */
    public static final String MBARRIER_ARRIVE = "mbarrier_arrive";
    /** megamoe/detail/ptx.cuh:337 */
    public static final String MBARRIER_ARRIVE_AND_SET_TX = "mbarrier_arrive_and_set_tx";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:81 */
    public static final String MBARRIER_ARRIVE_EXPECT_TX = "mbarrier_arrive_expect_tx";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:107 */
    public static final String MBARRIER_EXPECT = "mbarrier_expect";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:64 */
    public static final String MBARRIER_INIT = "mbarrier_init";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:68 */
    public static final String MBARRIER_INVAL = "mbarrier_inval";
    /** megamoe/detail/ptx.cuh:343 */
    public static final String MBARRIER_WAIT = "mbarrier_wait";
    /** megamoe/detail/ptx.cuh:357 */
    public static final String MBARRIER_WAIT_AND_FLIP_PHASE = "mbarrier_wait_and_flip_phase";
    /** attention/sparse_mla_sm120/arch/barrier.cuh:90 */
    public static final String MBARRIER_WAIT_PARITY = "mbarrier_wait_parity";
    /** attention/sparse_mla_sm120/compute/mega.cuh:22 */
    public static final String MEGA_ROTATE = "mega_rotate";
    /** attention/sparse_mla_sm120/compute/mega.cuh:37 */
    public static final String MEGA_ROTATE8 = "mega_rotate8";
    /** attention/sparse_mla_sm120/compute/mega.cuh:57 */
    public static final String MEGA_STORE8 = "mega_store8";
    /** vec_dtypes.cuh:744 */
    public static final String MEMCPY = "memcpy";
    /** attention/state.cuh:53 */
    public static final String MERGE_2 = "merge";
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:31 */
    public static final String MERGE_VECTOR = "merge_vector";
    /** norm/fused_dit_layernorm.cuh:517 */
    public static final String META_FUSED_LAYERNORM = "meta_fused_layernorm";
    /** attention/blackwell/plan.cuh:29 */
    public static final String MIN = "min";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:208 */
    public static final String MKDESC = "mkdesc";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:217 */
    public static final String MKDESC_SW = "mkdesc_sw";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:527 */
    public static final String MMA = "mma";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:142 */
    public static final String MMA16 = "mma16";
    /** mhc/mhc_pre_glm/compact_t256.cuh:71 */
    public static final String MMA16816 = "mma16816";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:175 */
    public static final String MMA_BF16 = "mma_bf16";
    /** fused_moe/bf16_moe_decode_sm103.cuh:293 */
    public static final String MMA_BF16_02 = "mma_bf16_02";
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:78 */
    public static final String MMA_BF16_M16N8K16 = "mma_bf16_m16n8k16";
    /** attention/hopper/mainloop_mma.cuh:18 */
    public static final String MMA_F16 = "mma_f16";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:37 */
    public static final String MMA_F8 = "mma_f8";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:144 */
    public static final String MMA_FP8 = "mma_fp8";
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:61 */
    public static final String MMA_FP8_BLOCK_SCALED_M16N8K32 = "mma_fp8_block_scaled_m16n8k32";
    /** attention/sparse_mla_sm120/arch/mma_sm120.cuh:49 */
    public static final String MMA_FP8_M16N8K32 = "mma_fp8_m16n8k32";
    /** attention/hopper/named_barrier.cuh:87 */
    public static final String MMA_INIT = "mma_init";
    /** fused_moe/bf16_moe_decode_sm103.cuh:303 */
    public static final String MMA_K64 = "mma_k64";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1614 */
    public static final String MMA_LORA = "mma_lora";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1682 */
    public static final String MMA_LORA_BEGIN = "mma_lora_begin";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1725 */
    public static final String MMA_LORA_SUBTILE = "mma_lora_subtile";
    /** attention/qsa_sparse_paged.cuh:184 */
    public static final String MMA_M16N8K16_BF16 = "mma_m16n8k16_bf16";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:33 */
    public static final String MMA_M16N8K16_ROW_COL = "mma_m16n8k16_row_col";
    /** attention/sparse_mla_sm120/arch/mma_sm120_nvfp4.cuh:38 */
    public static final String MMA_NVFP4_BLOCK_SCALED_M16N8K64 = "mma_nvfp4_block_scaled_m16n8k64";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:133 */
    public static final String MMA_STORE = "mma_store";
    /** mma.cuh:589 */
    public static final String MMA_SYNC_M16N16K16_ROW_COL_F16F16F16 = "mma_sync_m16n16k16_row_col_f16f16f16";
    /** mma.cuh:317 */
    public static final String MMA_SYNC_M16N16K16_ROW_COL_F16F16F32 = "mma_sync_m16n16k16_row_col_f16f16f32";
    /** mma.cuh:216 */
    public static final String MMA_SYNC_M16N16K32_ROW_COL_F8F8F32 = "mma_sync_m16n16k32_row_col_f8f8f32";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1852 */
    public static final String MMA_TAIL = "mma_tail";
    /** attention/sm120/nvfp4_attention_sm120/common/gemm_with_interleave.h:30 */
    public static final String MMA_UNPACK_INTERLEAVED = "mma_unpack_interleaved";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:407 */
    public static final String MMA_W4A4 = "mma_w4a4";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:392 */
    public static final String MMA_W4A8 = "mma_w4a8";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:416 */
    public static final String MMAF = "mmaf";
    /** comm/mixed_comm_decl.cuh:121 */
    public static final String MOD = "mod";
    /** comm/moe_alltoall_sentinel.cuh:941 */
    public static final String MOE_A2A_SENTINEL_COMBINE_LAUNCH = "moe_a2a_sentinel_combine_launch";
    /** comm/moe_alltoall_sentinel.cuh:939 */
    public static final String MOE_A2A_SENTINEL_DISPATCH_LAUNCH = "moe_a2a_sentinel_dispatch_launch";
    /** comm/moe_alltoall_sentinel.cuh:938 */
    public static final String MOE_A2A_SENTINEL_KERNELS_AVAILABLE = "moe_a2a_sentinel_kernels_available";
    /** fused_moe/hash_topk.cuh:93 */
    public static final String MOE_HASH_TOPK_FUSED = "moe_hash_topk_fused";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1444 */
    public static final String MOEFINALIZE_ALLREDUCE_FUSION_KERNEL_LAUNCHER = "moefinalize_allreduce_fusion_kernel_launcher";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1258 */
    public static final String MOEFINALIZE_ALLREDUCE_FUSION_KERNEL_ONESHOT_LAMPORT = "moefinalize_allreduce_fusion_kernel_oneshot_lamport";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1531 */
    public static final String MOEFINALIZE_ALLREDUCE_FUSION_OP = "moefinalize_allreduce_fusion_op";
    /** comm/trtllm_moe_allreduce_fusion.cuh:947 */
    public static final String MOEREDUCE_ALLREDUCE_FUSION_KERNEL_ONESHOT_LAMPORT = "moereduce_allreduce_fusion_kernel_oneshot_lamport";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1112 */
    public static final String MOEREDUCTION_ALLREDUCE_FUSION_KERNEL_LAUNCHER = "moereduction_allreduce_fusion_kernel_launcher";
    /** comm/trtllm_moe_allreduce_fusion.cuh:1210 */
    public static final String MOEREDUCTION_ALLREDUCE_FUSION_OP = "moereduction_allreduce_fusion_op";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2186 */
    public static final String MSB_SET = "msb_set";
    /** math.cuh:80 */
    public static final String MUL = "mul";
    /** megamoe/detail/common.cuh:226 */
    public static final String MUL2 = "mul2";
    /** trtllm/fused_moe/RoutingKernel.cuh:155 */
    public static final String MULLOG2 = "mulLog2";
    /** trtllm/fused_moe/RoutingKernel.cuh:176 */
    public static final String MULTILEN = "mulTileN";
    /** attention/qsa_sparse_paged.cuh:158 */
    public static final String MUL_BF16X2 = "mul_bf16x2";
    /** mamba/ssu_mtp_common.cuh:96 */
    public static final String MUL_F32X2 = "mul_f32x2";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:424 */
    public static final String MULBF2 = "mulbf2";
    /** trtllm/fmha/fmhaKernels.cuh:429 */
    public static final String MULTIWAVEKVSPLITMODE = "multiWaveKvSplitMode";
    /** comm/vllm_custom_all_reduce.cuh:190 */
    public static final String MULTI_GPU_BARRIER = "multi_gpu_barrier";
    /** comm/mixed_comm.cuh:38 */
    public static final String MULTICAST_ADD_SIGNAL = "multicast_add_signal";
    /** comm/mixed_comm.cuh:50 */
    public static final String MULTICAST_LOAD_REDUCE = "multicast_load_reduce";
    /** comm/mixed_comm.cuh:70 */
    public static final String MULTICAST_STORE = "multicast_store";
    /** comm/mixed_comm.cuh:45 */
    public static final String MULTICAST_WAIT_SIGNAL = "multicast_wait_signal";
    /** comm/moe_alltoall_sentinel.cuh:349 */
    public static final String MX_SCALES_FROM_WIRE = "mx_scales_from_wire";
    /** comm/moe_alltoall_sentinel.cuh:343 */
    public static final String MX_SCALES_TO_WIRE = "mx_scales_to_wire";
    /** comm/trtllm_allreduce_fusion.cuh:1421 */
    public static final String MXFP8_QUANT = "mxfp8_quant";
    /** comm/trtllm_allreduce_fusion.cuh:900 */
    public static final String MXFP8_QUANTIZE_STORE = "mxfp8_quantize_store";
    /** comm/trtllm_allreduce_fusion.cuh:875 */
    public static final String MXFP8_SF_OFFSET = "mxfp8_sf_offset";
    /** norm/ln_silu_headers.cuh:457 */
    public static final String NAMEDBARRIERSYNC = "namedBarrierSync";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:627 */
    public static final String NARROW_SF_LAYOUT = "narrow_sf_layout";
    /** attention/persistent.cuh:703 */
    public static final String NBLKS = "nblks";
    /** attention/batch_pod.cuh:319 */
    public static final String NBLKS_D = "nblks_d";
    /** attention/batch_pod.cuh:317 */
    public static final String NBLKS_P = "nblks_p";
    /** comm/rdma_moe_alltoall/kernels/gin_device.cuh:74 */
    public static final String NCCLGIN = "ncclGin";
    /** comm/trtllm_mnnvl_allreduce.cuh:177 */
    public static final String NEGZERO = "negZero";
    /** comm/trtllm_moe_allreduce_fusion.cuh:852 */
    public static final String NEG_ZERO = "neg_zero";
    /** fused_moe/bf16_moe_decode_sm103.cuh:348 */
    public static final String NEXT = "next";
    /** mamba/ssu_mtp_common.cuh:31 */
    public static final String NEXTPOW2_2 = "nextPow2";
    /** trtllm/fmha/decoder_impl_common.h:180 */
    public static final String NEXTWORKSPACEPTRCOMMON = "nextWorkspacePtrCommon";
    /** trtllm/fmha/decoder_impl_common.h:187 */
    public static final String NEXTWORKSPACEPTRWITHALIGNMENT = "nextWorkspacePtrWithAlignment";
    /** comm/trtllm_allreduce_fusion.cuh:1227 */
    public static final String NEXT_FLAG = "next_flag";
    /** mamba/kernel_checkpointing_ssu_common.cuh:77 */
    public static final String NEXT_MULTIPLE_OF = "next_multiple_of";
    /** attention/state.cuh:74 */
    public static final String NORMALIZE = "normalize";
    /** attention/persistent.cuh:142 */
    public static final String NORMALIZE_D = "normalize_d";
    /** attention/mla_hopper.cuh:640 */
    public static final String NORMALIZE_D_ = "normalize_d_";
    /** comm/mixed_comm_decl.cuh:229 */
    public static final String NS_BUFFER_INDEX = "ns_buffer_index";
    /** comm/mixed_comm_decl.cuh:248 */
    public static final String NS_OFST_DATA = "ns_ofst_data";
    /** comm/mixed_comm_decl.cuh:250 */
    public static final String NS_OFST_DATA_PREV = "ns_ofst_data_prev";
    /** comm/mixed_comm_decl.cuh:255 */
    public static final String NS_OFST_SIGNAL = "ns_ofst_signal";
    /** comm/mixed_comm_decl.cuh:257 */
    public static final String NS_OFST_SIGNAL_PREV = "ns_ofst_signal_prev";
    /** comm/mixed_comm.cuh:198 */
    public static final String NS_REDUCE_DATA = "ns_reduce_data";
    /** comm/mixed_comm_decl.cuh:233 */
    public static final String NS_RESET_SIZE = "ns_reset_size";
    /** attention/persistent.cuh:704 */
    public static final String NTHRS = "nthrs";
    /** attention/batch_pod.cuh:321 */
    public static final String NTHRS_D = "nthrs_d";
    /** attention/batch_pod.cuh:318 */
    public static final String NTHRS_P = "nthrs_p";
    /** allocator.h:96 */
    public static final String NUM_ALLOCATED_BYTES = "num_allocated_bytes";
    /** trtllm/common/cudaUtils.h:171 */
    public static final String NUM_ELEMS = "num_elems";
    /** topk_common.cuh:30 */
    public static final String NUM_ROUNDS = "num_rounds";
    /** page.cuh:367 */
    public static final String NVFP4_APPEND_IS_POSITIVE_FINITE_SCALE = "nvfp4_append_is_positive_finite_scale";
    /** page.cuh:313 */
    public static final String NVFP4_APPEND_QUANTIZE_BLOCK = "nvfp4_append_quantize_block";
    /** page.cuh:286 */
    public static final String NVFP4_APPEND_QUANTIZE_E2M1 = "nvfp4_append_quantize_e2m1";
    /** page.cuh:271 */
    public static final String NVFP4_APPEND_TO_FLOAT = "nvfp4_append_to_float";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:61 */
    public static final String NVFP4_INPUT_TO_FLOAT = "nvfp4_input_to_float";
    /** attention/prefill.cuh:95 */
    public static final String NVFP4_SF4_TO_PACKED2X2 = "nvfp4_sf4_to_packed2x2";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/nvfp4_mma.cuh:30 */
    public static final String NVFP4_SMEM_TILE = "nvfp4_smem_tile";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:555 */
    public static final String NVFP4_SMOOTH_QUANTIZE = "nvfp4_smooth_quantize";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:993 */
    public static final String NVFP4_SMOOTH_QUANTIZE_LORA_DOWN_DYN_SM120 = "nvfp4_smooth_quantize_lora_down_dyn_sm120";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:1040 */
    public static final String NVFP4_SMOOTH_QUANTIZE_LORA_DOWN_FAMILY_SM120 = "nvfp4_smooth_quantize_lora_down_family_sm120";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:1097 */
    public static final String NVFP4_SMOOTH_QUANTIZE_LORA_DOWN_SM120 = "nvfp4_smooth_quantize_lora_down_sm120";
    /** gemm/nvfp4_svdquant_gemm_cutlass.h:77 */
    public static final String NVFP4_SVDQUANT_GEMM_RUN = "nvfp4_svdquant_gemm_run";
    /** gemm/nvfp4_svdquant_gemm_cutlass.h:76 */
    public static final String NVFP4_SVDQUANT_GEMM_WORKSPACE_SIZE = "nvfp4_svdquant_gemm_workspace_size";
    /** comm/moe_alltoall_sentinel.cuh:325 */
    public static final String NVFP4_WIRE_XOR = "nvfp4_wire_xor";
    /** megamoe/barrier.cuh:35 */
    public static final String NVLINK_BARRIER = "nvlink_barrier";
    /** attention/mla.cuh:879 */
    public static final String O_SMEM = "o_smem";
    /** norm/ln_silu_headers.cuh:219 */
    public static final String OF = "of";
    /** attention/mla_swa_sm90/device/traits.cuh:69 */
    public static final String OFFSETOF = "offsetof";
    /** comm/trtllm_allreduce.cuh:1161 */
    public static final String ONESHOTALLREDUCEKERNEL = "oneShotAllReduceKernel";
    /** comm/trtllm_allreduce.cuh:1061 */
    public static final String ONE_SHOT_ALL_REDUCE_NORM_KERNEL_LAUNCHER = "one_shot_all_reduce_norm_kernel_launcher";
    /** comm/trtllm_mnnvl_allreduce.cuh:1253 */
    public static final String ONESHOTALLREDUCEFUSIONDISPATCH = "oneshotAllreduceFusionDispatch";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:812 */
    public static final String ONLINE_SOFTMAX_CHUNK = "online_softmax_chunk";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:90 */
    public static final String ONLINE_SOFTMAX_WITH_QUANT = "online_softmax_with_quant";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:417 */
    public static final String ONLINE_SOFTMAX_WITH_QUANT_FP16 = "online_softmax_with_quant_fp16";
    /** attention/hopper.cuh:74 */
    public static final String OP = "op";
    /** comm/vllm_custom_all_reduce.cuh:348 */
    public static final String OPEN_IPC_HANDLE = "open_ipc_handle";
    /** fused_moe/da_moe.cuh:155 */
    public static final String OPERATION_2 = "operation";
    /** comm/trtllm_allreduce_fusion.cuh:1274 */
    public static final String OPERATOR = "operator";
    /** gemm/fp4_gemm_cutlass.h:33 */
    public static final String OUTPUT = "output";
    /** mamba/kernel_checkpointing_ssu_main.cuh:312 */
    public static final String OUTPUT_HEAD_2K = "output_head_2k";
    /** comm/pcie_ipc_all_reduce.cuh:742 */
    public static final String OWNER_PAIR_BARRIER = "owner_pair_barrier";
    /** attention/mla_swa_sm90/device/sync.cuh:52 */
    public static final String P1_ACQUIRE = "p1_acquire";
    /** attention/mla_swa_sm90/device/memory.cuh:162 */
    public static final String P1_MAILBOX = "p1_mailbox";
    /** attention/mla_swa_sm90/device/sync.cuh:43 */
    public static final String P1_RELEASE = "p1_release";
    /** attention/mla_swa_sm90/device/sync.cuh:35 */
    public static final String P1_WG_SYNC = "p1_wg_sync";
    /** attention/prefill.cuh:3968 */
    public static final String P8 = "p8";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:185 */
    public static final String P_BF2F = "p_bf2f";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:200 */
    public static final String P_CVT_FP8X4 = "p_cvt_fp8x4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:212 */
    public static final String P_DOT16 = "p_dot16";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:227 */
    public static final String P_DOT16_PAIR = "p_dot16_pair";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:130 */
    public static final String P_FP4 = "p_fp4";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:274 */
    public static final String P_FULL = "p_full";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:191 */
    public static final String P_LD_INTER_L1_EVICT_LAST = "p_ld_inter_l1_evict_last";
    /** attention/mla_hopper.cuh:631 */
    public static final String P_SMEM = "p_smem";
    /** attention/prefill.cuh:311 */
    public static final String P_SMEM_PTR = "p_smem_ptr";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:368 */
    public static final String P_T16_DEPENDENCY_BARRIER = "p_t16_dependency_barrier";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:297 */
    public static final String P_T16_RELEASE_BARRIER = "p_t16_release_barrier";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:343 */
    public static final String P_T16_TOKEN_BARRIER = "p_t16_token_barrier";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:318 */
    public static final String P_T4_TOKEN_BARRIER = "p_t4_token_barrier";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:250 */
    public static final String P_WARP_SUM = "p_warp_sum";
    /** comm/pcie_ipc_reduce_scatter.cuh:149 */
    public static final String PACK = "pack";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:182 */
    public static final String PACK2 = "pack2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:105 */
    public static final String PACK4 = "pack4";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:111 */
    public static final String PACK4E5 = "pack4e5";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:177 */
    public static final String PACK_BF2 = "pack_bf2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:506 */
    public static final String PACK_BYTES = "pack_bytes";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:165 */
    public static final String PACK_F32X2 = "pack_f32x2";
    /** mamba/kernel_checkpointing_ssu_common.cuh:151 */
    public static final String PACK_FLOAT2 = "pack_float2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:188 */
    public static final String PACK_H2 = "pack_h2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:132 */
    public static final String PACK_H2_TO_F8 = "pack_h2_to_f8";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:193 */
    public static final String PACK_H2S = "pack_h2s";
    /** experimental/resserve/kext_pack8.cuh:16 */
    public static final String PACK_PACK8_RESIDUE_GROUP_R0125 = "pack_pack8_residue_group_r0125";
    /** experimental/resserve/kext_pack8.cuh:32 */
    public static final String PACK_PACK8_RESIDUE_GROUP_R025 = "pack_pack8_residue_group_r025";
    /** experimental/resserve/kext_pack8.cuh:49 */
    public static final String PACK_PACK8_RESIDUE_GROUP_R050 = "pack_pack8_residue_group_r050";
    /** comm/pcie_ipc_all_reduce.cuh:311 */
    public static final String PACKED_ADD_U4 = "packed_add_u4";
    /** trtllm/common/cudaUtils.h:214 */
    public static final String PACKED_AS = "packed_as";
    /** comm/vllm_custom_all_reduce.cuh:120 */
    public static final String PACKED_ASSIGN_ADD = "packed_assign_add";
    /** attention/scheduler.cuh:1004 */
    public static final String PACKED_CAUSAL_KV_END = "packed_causal_kv_end";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_convert.cuh:30 */
    public static final String PACKED_FLOAT_TO_E2M1 = "packed_float_to_e2m1";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_convert.cuh:25 */
    public static final String PACKED_FLOAT_TO_UE4M3 = "packed_float_to_ue4m3";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1320 */
    public static final String PACKED_META_VALUE = "packed_meta_value";
    /** comm/vllm_custom_all_reduce.cuh:212 */
    public static final String PACKED_REDUCE = "packed_reduce";
    /** comm/vllm_custom_all_reduce.cuh:80 */
    public static final String PACKED_T = "packed_t";
    /** experimental/resserve/quant_utils.cuh:162 */
    public static final String PACKED_VEC_TO_FLOAT2 = "packed_vec_to_float2";
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:57 */
    public static final String PADDSTATE = "padDstate";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:349 */
    public static final String PADUP = "padUp";
    /** attention/sparse_mla_sm120/execution/prefill_launch.cuh:357 */
    public static final String PAGE = "page";
    /** attention/sparse_mla_sm120/common/kv_cache_io.cuh:80 */
    public static final String PAGE_DIVMOD = "page_divmod";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:136 */
    public static final String PAGE_GEOM = "page_geom";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/gather.cuh:12 */
    public static final String PAGE_LOCATION = "page_location";
    /** attention/prefill.cuh:689 */
    public static final String PAGE_PRODUCE_KV = "page_produce_kv";
    /** attention/prefill.cuh:782 */
    public static final String PAGE_PRODUCE_KV_ON_THE_FLY = "page_produce_kv_on_the_fly";
    /** attention/prefill.cuh:887 */
    public static final String PAGE_PRODUCE_KV_SF = "page_produce_kv_sf";
    /** attention/prefill.cuh:1129 */
    public static final String PAGE_PRODUCE_KV_TOKEN_HEAD_SF = "page_produce_kv_token_head_sf";
    /** page.cuh:903 */
    public static final String PAGED_KV_MLA_T = "paged_kv_mla_t";
    /** page.cuh:37 */
    public static final String PAGED_KV_T = "paged_kv_t";
    /** norm/fused_dit_layernorm.cuh:808 */
    public static final String PARAM = "param";
    /** attention/blackwell/device/sm100_mla.hpp:112 */
    public static final String PARAMS_2 = "params";
    /** trtllm/common.h:131 */
    public static final String PARSELOGLEVEL = "parseLogLevel";
    /** comm/rdma_moe_alltoall/gin_local_partial.cuh:17 */
    public static final String PARTIAL_BUILD_SLOTS = "partial_build_slots";
    /** comm/rdma_moe_alltoall/gin_local_partial.cuh:47 */
    public static final String PARTIAL_WAIT_EPOCH_ABSOLUTE = "partial_wait_epoch_absolute";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:448 */
    public static final String PARTITION_SFA = "partition_SFA";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:463 */
    public static final String PARTITION_SFB = "partition_SFB";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:106 */
    public static final String PARTITION_ACCUMULATOR = "partition_accumulator";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:790 */
    public static final String PARTITION_ACCUMULATOR_SHAPE = "partition_accumulator_shape";
    /** attention/mla_swa_sm90/device/qk.cuh:141 */
    public static final String PARTITION_FRAGMENT_C = "partition_fragment_C";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:314 */
    public static final String PARTITION_FRAGMENT_SFA = "partition_fragment_SFA";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:326 */
    public static final String PARTITION_FRAGMENT_SFB = "partition_fragment_SFB";
    /** comm/pcie_ipc_all_reduce.cuh:150 */
    public static final String PDL_GRID_RELEASE_CONST = "pdl_grid_release_const";
    /** comm/pcie_ipc_all_reduce.cuh:141 */
    public static final String PDL_GRID_SYNC_CONST = "pdl_grid_sync_const";
    /** comm/ulysses_lowp.cuh:78 */
    public static final String PDL_LAUNCH_DEPENDENTS = "pdl_launch_dependents";
    /** comm/ulysses_lowp.cuh:73 */
    public static final String PDL_WAIT = "pdl_wait";
    /** mhc/mhc_pre_glm/compact_t256.cuh:118 */
    public static final String PEER_ADDR = "peer_addr";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:188 */
    public static final String PERM16 = "perm16";
    /** attention/hopper/utils.cuh:131 */
    public static final String PERMUTE_REGS_A_TO_C = "permute_regs_A_to_C";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:13 */
    public static final String PHASE = "phase";
    /** sampling.cuh:1773 */
    public static final String PHASE1_NBLKS = "phase1_nblks";
    /** sampling.cuh:1774 */
    public static final String PHASE1_NTHRS = "phase1_nthrs";
    /** sampling.cuh:1807 */
    public static final String PHASE2_NBLKS = "phase2_nblks";
    /** sampling.cuh:1808 */
    public static final String PHASE2_NTHRS = "phase2_nthrs";
    /** comm/pcie_ipc_all_reduce.cuh:529 */
    public static final String PHASE_OFFSET = "phase_offset";
    /** mamba/conversion.cuh:153 */
    public static final String PHILOX_RANDINT = "philox_randint";
    /** mamba/conversion.cuh:116 */
    public static final String PHILOX_RANDINT4X = "philox_randint4x";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:269 */
    public static final String PICK = "pick";
    /** experimental/resserve/kext_pack8.cuh:8 */
    public static final String PICK_PACK8_RESIDUE_VALUE = "pick_pack8_residue_value";
    /** experimental/resserve/kext_pack16.cuh:10 */
    public static final String PICK_RESIDUE_VALUE = "pick_residue_value";
    /** attention/sparse_mla_sm120/kernels/dsv4_fp8_splitkv_decode.cuh:184 */
    public static final String PIPELINE = "pipeline";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:120 */
    public static final String PIPELINE_CONSUMER_COMPUTE = "pipeline_consumer_compute";
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:138 */
    public static final String PIPELINE_K = "pipeline_k";
    /** attention/mla_hopper.cuh:880 */
    public static final String PIPELINE_KV = "pipeline_kv";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:515 */
    public static final String PIPELINE_LOAD_QK = "pipeline_load_qk";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:556 */
    public static final String PIPELINE_MMA_O = "pipeline_mma_o";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:529 */
    public static final String PIPELINE_MMA_S = "pipeline_mma_s";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:543 */
    public static final String PIPELINE_P_MMA = "pipeline_p_mma";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:569 */
    public static final String PIPELINE_PAGE_TABLE = "pipeline_page_table";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:109 */
    public static final String PIPELINE_PRODUCER_LOAD = "pipeline_producer_load";
    /** attention/mla_hopper.cuh:875 */
    public static final String PIPELINE_Q = "pipeline_q";
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:139 */
    public static final String PIPELINE_V = "pipeline_v";
    /** attention/hopper/quantization/prefill_sm90.cuh:132 */
    public static final String PIPELINE_VT = "pipeline_vt";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1605 */
    public static final String PIPELINED_KLOOP_GEMM = "pipelined_kloop_gemm";
    /** attention/blackwell/plan.cuh:64 */
    public static final String PLAN_KERNEL = "plan_kernel";
    /** attention/blackwell/plan.cuh:146 */
    public static final String PLAN_KERNEL_WRAPPER = "plan_kernel_wrapper";
    /** top_p_renorm_specialized.cuh:760 */
    public static final String PLAN_LAUNCH = "plan_launch";
    /** comm/rdma_moe_alltoall/gin_planned.cuh:10 */
    public static final String PLANNED_PACK_HEADER = "planned_pack_header";
    /** comm/rdma_moe_alltoall/gin_planned.cuh:30 */
    public static final String PLANNED_RECORD_ROW = "planned_record_row";
    /** fused_moe/bf16_moe_decode_sm103.cuh:194 */
    public static final String POLICY_EVICT_FIRST = "policy_evict_first";
    /** fused_moe/bf16_moe_decode_sm103.cuh:199 */
    public static final String POLICY_EVICT_LAST = "policy_evict_last";
    /** comm/trtllm_mnnvl_allreduce.cuh:478 */
    public static final String POLLONESHOTREMOTERANK = "pollOneshotRemoteRank";
    /** comm/trtllm_mnnvl_allreduce.cuh:494 */
    public static final String POLLONESHOTREMOTERANKS = "pollOneshotRemoteRanks";
    /** comm/moe_alltoall_sentinel.cuh:529 */
    public static final String POLL_IDS_ROWS = "poll_ids_rows";
    /** comm/moe_alltoall_sentinel.cuh:243 */
    public static final String POLL_UNTIL_ARRIVED = "poll_until_arrived";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:134 */
    public static final String POOL_ROW_BYTES = "pool_row_bytes";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:192 */
    public static final String POOL_SLOTS = "pool_slots";
    /** attention/heap.h:45 */
    public static final String POP = "pop";
    /** comm/moe_alltoall_sentinel.cuh:287 */
    public static final String POP_LOWEST_RANK = "pop_lowest_rank";
    /** comm/pcie_ipc_all_reduce.cuh:429 */
    public static final String POS_ZERO = "pos_zero";
    /** norm/fused_dit_layernorm.cuh:319 */
    public static final String POST_PROCESS = "post_process";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:375 */
    public static final String PRECISE_CHUNK = "precise_chunk";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:413 */
    public static final String PRECISE_CHUNK_RB = "precise_chunk_rb";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:351 */
    public static final String PRECISE_DOT = "precise_dot";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:391 */
    public static final String PRECISE_DOT_RB = "precise_dot_rb";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1292 */
    public static final String PRECOMPUTE_DB_COEFF = "precompute_dB_coeff";
    /** cp_async.cuh:173 */
    public static final String PRED_LOAD = "pred_load";
    /** cp_async.cuh:99 */
    public static final String PRED_LOAD_128B = "pred_load_128b";
    /** attention/qsa_sparse_paged.cuh:245 */
    public static final String PRED_LOAD_128B_EVICT_FIRST = "pred_load_128b_evict_first";
    /** cp_async.cuh:191 */
    public static final String PRED_LOAD_128B_FROM_64B = "pred_load_128b_from_64b";
    /** cp_async.cuh:234 */
    public static final String PRED_LOAD_32B = "pred_load_32b";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:58 */
    public static final String PREFETCH = "prefetch";
    /** utils.cuh:587 */
    public static final String PREFETCH_L2 = "prefetch_L2";
    /** mamba/kernel_checkpointing_ssu_main.cuh:780 */
    public static final String PREFETCH_ASYNC = "prefetch_async";
    /** mamba/kernel_checkpointing_ssu_main.cuh:762 */
    public static final String PREFETCH_ASYNC_POST_GDC = "prefetch_async_post_gdc";
    /** mamba/kernel_checkpointing_ssu_main.cuh:747 */
    public static final String PREFETCH_ASYNC_PRE_GDC = "prefetch_async_pre_gdc";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:584 */
    public static final String PREFETCH_FC1_A = "prefetch_fc1_a";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:599 */
    public static final String PREFETCH_FC2_B = "prefetch_fc2_b";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:67 */
    public static final String PREFETCH_KV_ROPE = "prefetch_kv_rope";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:54 */
    public static final String PREFETCH_L2_BULK = "prefetch_l2_bulk";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:99 */
    public static final String PREFETCH_L2_LINE = "prefetch_l2_line";
    /** attention/hopper/tile_scheduler.cuh:66 */
    public static final String PREFETCH_NEXT_WORK = "prefetch_next_work";
    /** attention/persistent.cuh:40 */
    public static final String PREFETCH_OFFEST = "prefetch_offest";
    /** attention/mla_hopper.cuh:245 */
    public static final String PREFETCH_OFFSET = "prefetch_offset";
    /** mamba/kernel_checkpointing_ssu_main.cuh:169 */
    public static final String PREFETCH_STATE = "prefetch_state";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:47 */
    public static final String PREFETCH_TMA_DESCRIPTOR = "prefetch_tma_descriptor";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:97 */
    public static final String PREFETCH_TMA_DESCRIPTORS = "prefetch_tma_descriptors";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:52 */
    public static final String PREFILL_EXTRA_LENGTH = "prefill_extra_length";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:98 */
    public static final String PREFILL_KV_ENTRY_BASE = "prefill_kv_entry_base";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_mg.cuh:47 */
    public static final String PREFILL_MG_IMPL = "prefill_mg_impl";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_common.cuh:58 */
    public static final String PREFILL_SECTION = "prefill_section";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_nvfp4.cuh:60 */
    public static final String PREFILL_SINK_NORMALIZATION = "prefill_sink_normalization";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:340 */
    public static final String PREFILTERTOPKCANDIDATES = "prefilterTopKCandidates";
    /** mamba/seq_chunk_cumsum.cuh:105 */
    public static final String PREFIX_OP = "prefix_op";
    /** attention/sparse_mla_sm120/compute/q_rope.cuh:55 */
    public static final String PRELOAD_Q_ROPE_REGS = "preload_q_rope_regs";
    /** attention/sparse_mla_sm120/compute/nvfp4_vt.cuh:56 */
    public static final String PREPARE_NVFP4_VT_FROM_SMEM = "prepare_nvfp4_vt_from_smem";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:319 */
    public static final String PREPARE_ONLINE_SOFTMAX_N128 = "prepare_online_softmax_n128";
    /** attention/sm120/nvfp4_attention_sm120/compute/producer/load_v.cuh:68 */
    public static final String PREPARE_TMA_TENSORS = "prepare_tma_tensors";
    /** comm/trtllm_allreduce_fusion.cuh:1229 */
    public static final String PREV_FLAG = "prev_flag";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:812 */
    public static final String PRINT = "print";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:65 */
    public static final String PRM = "prm";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:71 */
    public static final String PRM1404 = "prm1404";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:77 */
    public static final String PRM3424 = "prm3424";
    /** comm/allreduce_fusion_ws2_specialized.cuh:286 */
    public static final String PRMT = "prmt";
    /** vec_dtypes.cuh:428 */
    public static final String PRMT_B32 = "prmt_b32";
    /** comm/allreduce_fusion_ws2_specialized.cuh:341 */
    public static final String PROBE_FINISH2 = "probe_finish2";
    /** comm/allreduce_fusion_ws2_specialized.cuh:262 */
    public static final String PROBE_ISSUE = "probe_issue";
    /** comm/allreduce_fusion_ws2_specialized.cuh:269 */
    public static final String PROBE_READY = "probe_ready";
    /** mamba/kernel_checkpointing_ssu_main.cuh:905 */
    public static final String PROCESS_HEAD = "process_head";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/prefill_schedule.cuh:38 */
    public static final String PRODUCE = "produce";
    /** attention/prefill.cuh:627 */
    public static final String PRODUCE_KV = "produce_kv";
    /** attention/prefill.cuh:996 */
    public static final String PRODUCE_KV_SF = "produce_kv_sf";
    /** attention/prefill.cuh:1077 */
    public static final String PRODUCE_KV_TOKEN_HEAD_SF = "produce_kv_token_head_sf";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:42 */
    public static final String PRODUCER_ACQUIRE = "producer_acquire";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:50 */
    public static final String PRODUCER_COMMIT = "producer_commit";
    /** fused_moe/bf16_moe_decode_sm103.cuh:274 */
    public static final String PRODUCER_EXIT = "producer_exit";
    /** mamba/kernel_selective_state_update_stp.cuh:818 */
    public static final String PRODUCER_FUNC_HORIZONTAL = "producer_func_horizontal";
    /** mamba/kernel_selective_state_update_stp.cuh:330 */
    public static final String PRODUCER_FUNC_VERTICAL = "producer_func_vertical";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:46 */
    public static final String PRODUCER_GET_BARRIER = "producer_get_barrier";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:54 */
    public static final String PRODUCER_TAIL = "producer_tail";
    /** attention/sm120/nvfp4_attention_sm120/primitives/pipeline.cuh:96 */
    public static final String PRODUCER_TAIL_ALL = "producer_tail_all";
    /** page.cuh:248 */
    public static final String PROTECTIVE_GET_K_OFFSET = "protective_get_k_offset";
    /** page.cuh:237 */
    public static final String PROTECTIVE_GET_K_PTR = "protective_get_k_ptr";
    /** page.cuh:227 */
    public static final String PROTECTIVE_GET_KV_OFFSET = "protective_get_kv_offset";
    /** page.cuh:1029 */
    public static final String PROTECTIVE_GET_OFFSET_CKV = "protective_get_offset_ckv";
    /** page.cuh:1044 */
    public static final String PROTECTIVE_GET_OFFSET_KPE = "protective_get_offset_kpe";
    /** page.cuh:254 */
    public static final String PROTECTIVE_GET_V_OFFSET = "protective_get_v_offset";
    /** page.cuh:264 */
    public static final String PROTECTIVE_GET_V_PTR = "protective_get_v_ptr";
    /** vec_dtypes.cuh:745 */
    public static final String PTR = "ptr";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:875 */
    public static final String PTX_EXP2 = "ptx_exp2";
    /** math.cuh:178 */
    public static final String PTX_LOG2 = "ptx_log2";
    /** math.cuh:209 */
    public static final String PTX_RCP = "ptx_rcp";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:30 */
    public static final String PUBLISH = "publish";
    /** megamoe/scheduler.cuh:502 */
    public static final String PUBLISH_TASK = "publish_task";
    /** comm/allreduce_fusion_ws2_specialized.cuh:420 */
    public static final String PUSH_CHUNK = "push_chunk";
    /** comm/moe_alltoall_sentinel.cuh:475 */
    public static final String PUSH_IDS_AND_WEIGHTS = "push_ids_and_weights";
    /** comm/moe_alltoall_sentinel.cuh:754 */
    public static final String PUSH_PARTIALS = "push_partials";
    /** comm/moe_alltoall_sentinel.cuh:455 */
    public static final String PUSH_VECTOR = "push_vector";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:66 */
    public static final String PV_FP8_D2_16X8 = "pv_fp8_d2_16x8";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:82 */
    public static final String PV_FP8_D2_16X8_PAIR = "pv_fp8_d2_16x8_pair";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:186 */
    public static final String PV_NVFP4_VT_16X16 = "pv_nvfp4_vt_16x16";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:77 */
    public static final String PV_OWNER_TMA_SLICE_STATIC = "pv_owner_tma_slice_static";
    /** attention/mla_swa_sm90/device/pv.cuh:4 */
    public static final String PV_STEP = "pv_step";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:50 */
    public static final String PV_STEP_OWNER_LOOKAHEAD_M32 = "pv_step_owner_lookahead_m32";
    /** attention/mla_swa_sm90/device/owner_pv.cuh:101 */
    public static final String PV_STEP_OWNER_TMA_STATIC = "pv_step_owner_tma_static";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:34 */
    public static final String Q = "q";
    /** gemm/fp8bs_gemm_decodem_sm90/hmma.cuh:60 */
    public static final String Q2 = "q2";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:97 */
    public static final String Q_FP4 = "q_fp4";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:59 */
    public static final String Q_FP8 = "q_fp8";
    /** attention/prefill.cuh:572 */
    public static final String Q_FRAG_APPLY_LLAMA_ROPE = "q_frag_apply_llama_rope";
    /** attention/prefill.cuh:592 */
    public static final String Q_FRAG_APPLY_LLAMA_ROPE_WITH_POS = "q_frag_apply_llama_rope_with_pos";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:196 */
    public static final String Q_NOPE_BF16 = "q_nope_bf16";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:193 */
    public static final String Q_NOPE_FP8 = "q_nope_fp8";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:199 */
    public static final String Q_NOPE_SC = "q_nope_sc";
    /** attention/sm120/nvfp4_attention_sm120/common/block_info.h:46 */
    public static final String Q_OFFSET = "q_offset";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:56 */
    public static final String Q_ROPE = "q_rope";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:62 */
    public static final String Q_SC = "q_sc";
    /** attention/persistent.cuh:243 */
    public static final String Q_SMEM = "q_smem";
    /** attention/prefill.cuh:1279 */
    public static final String Q_SMEM_INPLACE_APPLY_ROTARY = "q_smem_inplace_apply_rotary";
    /** attention/prefill.cuh:1315 */
    public static final String Q_SMEM_INPLACE_APPLY_ROTARY_WITH_POS = "q_smem_inplace_apply_rotary_with_pos";
    /** attention/mla_hopper.cuh:206 */
    public static final String Q_SMEM_NOPE = "q_smem_nope";
    /** attention/mla_hopper.cuh:208 */
    public static final String Q_SMEM_PE = "q_smem_pe";
    /** attention/sm120/nvfp4_attention_sm120/utils/layout.cuh:53 */
    public static final String QK_ACC_COL_TO_K_COL = "qk_acc_col_to_k_col";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:110 */
    public static final String QK_BF16_FROM_FP8_NOPE_16X8 = "qk_bf16_from_fp8_nope_16x8";
    /** attention/qsa_sparse_paged.cuh:141 */
    public static final String QK_DIM = "qk_dim";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:16 */
    public static final String QK_FP8_NOPE_16X8 = "qk_fp8_nope_16x8";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:46 */
    public static final String QK_FP8_SCALE_GROUP_16X8 = "qk_fp8_scale_group_16x8";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:46 */
    public static final String QK_K_SCALE_SELECTOR = "qk_k_scale_selector";
    /** attention/sparse_mla_sm120/compute/warp_tiles.cuh:154 */
    public static final String QK_NVFP4_NOPE_16X8 = "qk_nvfp4_nope_16x8";
    /** attention/mla_swa_sm90/device/native_softmax.cuh:48 */
    public static final String QK_WARPGROUP_BARRIER = "qk_warpgroup_barrier";
    /** attention/prefill.cuh:2739 */
    public static final String QO_SMEM = "qo_smem";
    /** attention/hopper/attention_updater.cuh:71 */
    public static final String QUAD_ALLREDUCE_ = "quad_allreduce_";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:429 */
    public static final String QUAD_TRANSPOSE = "quad_transpose";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1078 */
    public static final String QUANT32 = "quant32";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1048 */
    public static final String QUANT_FP4 = "quant_fp4";
    /** comm/trtllm_mnnvl_allreduce.cuh:919 */
    public static final String QUANT_FP8 = "quant_fp8";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:141 */
    public static final String QUANT_MAX_8BIT = "quant_max_8bit";
    /** comm/trtllm_mnnvl_allreduce.cuh:1017 */
    public static final String QUANT_NVFP4 = "quant_nvfp4";
    /** comm/trtllm_mnnvl_allreduce.cuh:935 */
    public static final String QUANT_PER_TOKEN_GROUP_FP8_PACKED = "quant_per_token_group_fp8_packed";
    /** gemm/nvfp4_smooth_quantize_sm100.cuh:354 */
    public static final String QUANTIZESMOOTHED16 = "quantizeSmoothed16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:330 */
    public static final String QUANTIZE_ACTIVATION_ROW = "quantize_activation_row";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:375 */
    public static final String QUANTIZE_ACTIVATION_ROW_CONTIGUOUS16 = "quantize_activation_row_contiguous16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:446 */
    public static final String QUANTIZE_ACTIVATION_ROW_CONTIGUOUS8_FAST = "quantize_activation_row_contiguous8_fast";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:282 */
    public static final String QUANTIZE_ACTIVATION_ROW_RAW = "quantize_activation_row_raw";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:651 */
    public static final String QUANTIZE_AFTER_PARTIAL_SOFTMAX = "quantize_after_partial_softmax";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:26 */
    public static final String QUANTIZE_BF16_TO_FP8 = "quantize_bf16_to_fp8";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:18 */
    public static final String QUANTIZE_BF16_TO_NVFP4 = "quantize_bf16_to_nvfp4";
    /** comm/rdma_moe_alltoall/kernels/extension_api.cuh:20 */
    public static final String QUANTIZE_BF16_TO_NVFP4_UNIFORM = "quantize_bf16_to_nvfp4_uniform";
    /** attention/sparse_mla_sm120/arch/common.cuh:53 */
    public static final String QUANTIZE_E4M3_BYTE = "quantize_e4m3_byte";
    /** attention/sparse_mla_sm120/arch/common.cuh:64 */
    public static final String QUANTIZE_E4M3_RESIDUAL_BYTE = "quantize_e4m3_residual_byte";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:98 */
    public static final String QUANTIZE_FP32_GROUP16_TO_NVFP4 = "quantize_fp32_group16_to_nvfp4";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:77 */
    public static final String QUANTIZE_FP32_GROUP16_TO_NVFP4_REGS = "quantize_fp32_group16_to_nvfp4_regs";
    /** norm/fused_qk_rmsnorm_rope.cuh:183 */
    public static final String QUANTIZE_FP8_E4M3 = "quantize_fp8_e4m3";
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:108 */
    public static final String QUANTIZE_GROUP16_TO_NVFP4 = "quantize_group16_to_nvfp4";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/pv_gemm.cuh:71 */
    public static final String QUANTIZE_P = "quantize_p";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/q_stage.cuh:28 */
    public static final String QUANTIZE_Q_NVFP4_TO_SMEM = "quantize_q_nvfp4_to_smem";
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:99 */
    public static final String QUANTIZE_Q_TO_REGS_SWAPAB = "quantize_q_to_regs_swapab";
    /** attention/sparse_mla_sm120/compute/q_stage.cuh:162 */
    public static final String QUANTIZE_Q_TO_SMEM = "quantize_q_to_smem";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:150 */
    public static final String QUANTIZE_ROW_HALF = "quantize_row_half";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:97 */
    public static final String QUANTIZE_ROW_WARP = "quantize_row_warp";
    /** norm/fused_qk_rmsnorm_rope.cuh:282 */
    public static final String QUANTIZE_STORE_FP8 = "quantize_store_fp8";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:100 */
    public static final String QUANTIZE_WEIGHT_E4M3_FOR_PASS = "quantize_weight_e4m3_for_pass";
    /** attention/sparse_mla_sm120/compute/scale_mma.cuh:109 */
    public static final String QUANTIZE_WEIGHT_QUAD_FOR_PASS = "quantize_weight_quad_for_pass";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1283 */
    public static final String QUERYDISPATCHEDMAXEXPERTS = "queryDispatchedMaxExperts";
    /** trtllm/fmha/fmhaKernels.cuh:184 */
    public static final String QUERYMAXDEVICESMEMSIZE = "queryMaxDeviceSmemSize";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1312 */
    public static final String QUERYPOLICYHASCOMPILEDTIER = "queryPolicyHasCompiledTier";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:1295 */
    public static final String QUERYPOLICYSUPPORTSBLOCKPERTOKEN = "queryPolicySupportsBlockPerToken";
    /** top_p_renorm_specialized.cuh:182 */
    public static final String RADIX_KEEP = "radix_keep";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1855 */
    public static final String RANK_CANDIDATES = "rank_candidates";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:32 */
    public static final String RAW = "raw";
    /** attention/mla_swa_sm90/device/accumulator.cuh:22 */
    public static final String RAW_EXP_WEIGHT = "raw_exp_weight";
    /** attention/mla_swa_sm90/device/accumulator.cuh:25 */
    public static final String RAW_PAIR_WEIGHTS = "raw_pair_weights";
    /** mhc/mhc_pre_glm/compact_t256.cuh:170 */
    public static final String RCP_FAST = "rcp_fast";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:29 */
    public static final String READY = "ready";
    /** comm/moe_alltoall_sentinel.cuh:867 */
    public static final String REARM_IDS_AND_ADVANCE_EPOCH = "rearm_ids_and_advance_epoch";
    /** comm/moe_alltoall_sentinel.cuh:791 */
    public static final String RECEIVE_GROUP = "receive_group";
    /** comm/moe_alltoall_sentinel.cuh:645 */
    public static final String RECEIVE_TOKEN_SLOT = "receive_token_slot";
    /** comm/moe_alltoall_sentinel.cuh:587 */
    public static final String RECEIVE_VECTORS = "receive_vectors";
    /** comm/trtllm_moe_allreduce_fusion.cuh:377 */
    public static final String RECIPROCAL_APPROXIMATE_FTZ = "reciprocal_approximate_ftz";
    /** megamoe/detail/ptx.cuh:275 */
    public static final String RED_ADD = "red_add";
    /** colonels/fused_moe_helpers.cuh:1255 */
    public static final String RED_ADD_BF16X8 = "red_add_bf16x8";
    /** fused_moe/bf16_moe_decode_sm103.cuh:278 */
    public static final String RED_ADD_F32 = "red_add_f32";
    /** megamoe/detail/ptx.cuh:287 */
    public static final String RED_ADD_REL = "red_add_rel";
    /** megamoe/detail/ptx.cuh:291 */
    public static final String RED_ADD_REL_SYS = "red_add_rel_sys";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1676 */
    public static final String RED_ADD_U32 = "red_add_u32";
    /** megamoe/detail/ptx.cuh:283 */
    public static final String RED_OR_REL_GPU = "red_or_rel_gpu";
    /** fused_moe/bf16_moe_decode_sm103.cuh:242 */
    public static final String RED_RELAXED_ADD64 = "red_relaxed_add64";
    /** topk.cuh:95 */
    public static final String RED_RELEASE = "red_release";
    /** fused_moe/bf16_moe_decode_sm103.cuh:223 */
    public static final String RED_RELEASE_ADD64 = "red_release_add64";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:262 */
    public static final String RED_SMEM_BYTES = "red_smem_bytes";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:77 */
    public static final String REDUCE_2 = "reduce";
    /** comm/trtllm_mnnvl_allreduce.cuh:574 */
    public static final String REDUCELAMPORTRANKSCHUNKED = "reduceLamportRanksChunked";
    /** comm/trtllm_mnnvl_allreduce.cuh:553 */
    public static final String REDUCEONESHOTDETERMINISTIC = "reduceOneshotDeterministic";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:270 */
    public static final String REDUCETOPK = "reduceTopK";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:545 */
    public static final String REDUCETOPKFORLANE = "reduceTopKForLane";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:413 */
    public static final String REDUCETOPKPREFILTERED = "reduceTopKPrefiltered";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:454 */
    public static final String REDUCETOPKPREFILTEREDFORLANE = "reduceTopKPrefilteredForLane";
    /** attention/hopper/attention_updater.cuh:81 */
    public static final String REDUCE_ = "reduce_";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:215 */
    public static final String REDUCE_BUF = "reduce_buf";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:72 */
    public static final String REDUCE_MAX = "reduce_max";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:65 */
    public static final String REDUCE_ROW_MAX_FROM_PAIRS = "reduce_row_max_from_pairs";
    /** comm/pcie_ipc_reduce_scatter.cuh:642 */
    public static final String REDUCE_SCATTER = "reduce_scatter";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:121 */
    public static final String REDUCE_SCRATCH = "reduce_scratch";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:124 */
    public static final String REDUCE_SCRATCH_SECOND = "reduce_scratch_second";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:80 */
    public static final String REDUCE_SUM = "reduce_sum";
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:53 */
    public static final String REDUCE_SUM_BFLY = "reduce_sum_bfly";
    /** trtllm/common/reduceKernelUtils.cuh:339 */
    public static final String REDUCE_TOPK_OP = "reduce_topk_op";
    /** trtllm/common/reduceKernelUtils.cuh:365 */
    public static final String REDUCE_TOPK_OP_2 = "reduce_topk_op_2";
    /** comm/pcie_ipc_all_reduce.cuh:358 */
    public static final String REDUCE_U4_FP32 = "reduce_u4_fp32";
    /** norm/ln_silu_headers.cuh:1340 */
    public static final String REDUCED_DIVISOR = "reduced_divisor";
    /** comm/mixed_comm_decl.cuh:433 */
    public static final String REDUCESCATTER_KERNEL = "reducescatter_kernel";
    /** comm/mixed_comm.cuh:2003 */
    public static final String REDUCESCATTER_MULTICAST_MULTI = "reducescatter_multicast_multi";
    /** comm/mixed_comm.cuh:1864 */
    public static final String REDUCESCATTER_MULTICAST_SINGLE = "reducescatter_multicast_single";
    /** comm/mixed_comm.cuh:2142 */
    public static final String REDUCESCATTER_UNICAST_MULTI = "reducescatter_unicast_multi";
    /** comm/mixed_comm.cuh:1939 */
    public static final String REDUCESCATTER_UNICAST_SINGLE = "reducescatter_unicast_single";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:140 */
    public static final String REDUX_MAX_U32 = "redux_max_u32";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:524 */
    public static final String REFILL_K = "refill_k";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:525 */
    public static final String REFILL_V = "refill_v";
    /** topk.cuh:1027 */
    public static final String REFINE_VEC_SIZE = "refine_vec_size";
    /** colonels/fused_moe_helpers.cuh:1241 */
    public static final String REG_ALLOC = "reg_alloc";
    /** colonels/fused_moe_helpers.cuh:1248 */
    public static final String REG_DEALLOC = "reg_dealloc";
    /** comm/allreduce_fusion_ws2_specialized.cuh:656 */
    public static final String REGION_BYTES = "region_bytes";
    /** comm/vllm_custom_all_reduce.cuh:390 */
    public static final String REGISTER_BUFFER = "register_buffer";
    /** attention/mla_swa_sm90/device/native_softmax.cuh:1 */
    public static final String REGISTER_FRAGMENT_SOFTMAX = "register_fragment_softmax";
    /** comm/vllm_custom_all_reduce.cuh:408 */
    public static final String REGISTER_GRAPH_BUFFERS = "register_graph_buffers";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:55 */
    public static final String REGISTER_TO_SMEM = "register_to_smem";
    /** comm/moe_alltoall_sentinel.cuh:519 */
    public static final String REJECT_MASKED_SOURCE = "reject_masked_source";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:42 */
    public static final String RELEASE = "release";
    /** megamoe/scheduler.cuh:520 */
    public static final String RELEASE_TASK_INFO = "release_task_info";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:103 */
    public static final String RELU_NAN = "relu_nan";
    /** colonels/fused_moe_helpers.cuh:59 */
    public static final String RELU_SQ = "relu_sq";
    /** comm/trtllm_moe_allreduce_fusion.cuh:914 */
    public static final String REMOVE_NEG_ZERO = "remove_neg_zero";
    /** attention/prefill.cuh:1482 */
    public static final String REPACK_FP4_TILE_TO_16B = "repack_fp4_tile_to_16b";
    /** attention/mla_hopper.cuh:352 */
    public static final String REPACK_FP8_KV_TO_BF16 = "repack_fp8_kv_to_bf16";
    /** attention/prefill.cuh:1435 */
    public static final String REPACK_FP8_TILE_TO_BF16 = "repack_fp8_tile_to_bf16";
    /** attention/prefill.cuh:1529 */
    public static final String REPACK_KV_TILE_TO_16B = "repack_kv_tile_to_16b";
    /** comm/mixed_comm_decl.cuh:190 */
    public static final String REPLACE_NEG_ZERO = "replace_neg_zero";
    /** mamba/kernel_checkpointing_ssu_main.cuh:795 */
    public static final String REPLAY_STATE = "replay_state";
    /** mamba/kernel_checkpointing_ssu.cuh:278 */
    public static final String REPLAY_STATE_MMA = "replay_state_mma";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:259 */
    public static final String REPLAY_STATE_MMA_8BIT_CHAIN = "replay_state_mma_8bit_chain";
    /** mamba/kernel_checkpointing_ssu_main.cuh:501 */
    public static final String REPLAY_STATE_MMA_MAIN = "replay_state_mma_main";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/convert.cuh:42 */
    public static final String REQUANTIZE_E2M1_E4M3_G16_TO_E4M3_UE8M0_G32 = "requantize_e2m1_e4m3_g16_to_e4m3_ue8m0_g32";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1643 */
    public static final String RESCALE = "rescale";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:572 */
    public static final String RESCALE_O = "rescale_o";
    /** attention/mla_hopper.cuh:574 */
    public static final String RESCALE_O_ = "rescale_o_";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:589 */
    public static final String RESCALE_O_INPLACE = "rescale_o_inplace";
    /** attention/mla_swa_sm90/device/accumulator.cuh:2 */
    public static final String RESCALE_OUTPUT_FRAGMENT = "rescale_output_fragment";
    /** comm/mixed_comm_decl.cuh:284 */
    public static final String RESET_NS_SIGNAL = "reset_ns_signal";
    /** comm/mixed_comm_decl.cuh:277 */
    public static final String RESET_VM_BUFFER = "reset_vm_buffer";
    /** experimental/resserve/kext_pack16.cuh:17 */
    public static final String RESIDUE_DATA_OFFSET = "residue_data_offset";
    /** experimental/resserve/kext_pack16.cuh:40 */
    public static final String RESIDUE_SF_OFFSET = "residue_sf_offset";
    /** gemm/bmm_fp8.cuh:270 */
    public static final String RESOLVE = "resolve";
    /** gemm/bmm_fp8.cuh:215 */
    public static final String RESOLVE_ALGO = "resolve_algo";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:179 */
    public static final String RESOLVE_ATTENTION = "resolve_attention";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:182 */
    public static final String RESOLVE_DSV4_NVFP4 = "resolve_dsv4_nvfp4";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:160 */
    public static final String RESOLVE_TACTIC = "resolve_tactic";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:153 */
    public static final String RESOLVE_WAVE_CPB = "resolve_wave_cpb";
    /** gemm/bmm_fp8.cuh:298 */
    public static final String RESOLVED_ALGO_CACHE = "resolved_algo_cache";
    /** megamoe/scheduler.cuh:438 */
    public static final String RESULT = "result";
    /** comm/pcie_ipc_common.cuh:166 */
    public static final String RETIRE_CALL_EPOCH = "retire_call_epoch";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:14 */
    public static final String REUSES = "reuses";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:171 */
    public static final String REVERSE = "reverse";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:507 */
    public static final String RING_STAGES = "ring_stages";
    /** comm/trtllm_moe_allreduce_fusion.cuh:776 */
    public static final String RMS_NORM = "rms_norm";
    /** comm/trtllm_allreduce.cuh:388 */
    public static final String RMS_NORM_KERNEL = "rms_norm_kernel";
    /** comm/trtllm_allreduce.cuh:534 */
    public static final String RMS_NORM_KERNEL_LAUNCHER = "rms_norm_kernel_launcher";
    /** comm/trtllm_allreduce.cuh:456 */
    public static final String RMS_PRE_POST_NORM_KERNEL = "rms_pre_post_norm_kernel";
    /** comm/trtllm_mnnvl_allreduce.cuh:2028 */
    public static final String RNGRID = "rnGrid";
    /** attention/mla_swa_sm90/device/sync.cuh:9 */
    public static final String ROLE_BARRIER = "role_barrier";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:327 */
    public static final String ROLE_EPILOGUE = "role_epilogue";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:95 */
    public static final String ROLE_LOAD = "role_load";
    /** mamba/kernel_selective_state_update_mtp_horizontal.cuh:88 */
    public static final String ROLE_LOAD_HORIZONTAL = "role_load_horizontal";
    /** attention/sparse_mla_sm120/kernels/dsv41_fp8/resources.cuh:56 */
    public static final String ROLE_TID = "role_tid";
    /** mamba/kernel_selective_state_update_mtp_vertical.cuh:184 */
    public static final String ROLE_UPDATE_STATE = "role_update_state";
    /** mamba/kernel_selective_state_update_mtp_horizontal.cuh:159 */
    public static final String ROLE_UPDATE_STATE_HORIZONTAL = "role_update_state_horizontal";
    /** pos_enc.cuh:310 */
    public static final String ROPE_COS_SIN_BY_LANE = "rope_cos_sin_by_lane";
    /** trtllm/common/cudaUtils.h:168 */
    public static final String ROUNDUP = "roundUp";
    /** comm/mixed_comm_decl.cuh:158 */
    public static final String ROUND_DOWN = "round_down";
    /** comm/mixed_comm_decl.cuh:172 */
    public static final String ROUND_UP = "round_up";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1122 */
    public static final String ROUTE = "route";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:800 */
    public static final String ROUTE_BUILD = "route_build";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:195 */
    public static final String ROUTE_DEC_K = "route_dec_k";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1127 */
    public static final String ROUTE_IN = "route_in";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:145 */
    public static final String ROUTE_K = "route_k";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1114 */
    public static final String ROUTE_OF = "route_of";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:127 */
    public static final String ROUTE_TILE = "route_tile";
    /** comm/moe_alltoall_sentinel.cuh:362 */
    public static final String ROUTE_TOKEN = "route_token";
    /** trtllm/fused_moe/RoutingKernel.h:233 */
    public static final String ROUTINGACTIVETOKENCOUNT = "routingActiveTokenCount";
    /** trtllm/fused_moe/RoutingKernel.cuh:1352 */
    public static final String ROUTINGINDICESCOOPKERNEL = "routingIndicesCoopKernel";
    /** trtllm/fused_moe/RoutingKernel.cuh:1089 */
    public static final String ROUTINGINDICESCOOPKERNELIMPL = "routingIndicesCoopKernelImpl";
    /** trtllm/fused_moe/RoutingKernel.cuh:1356 */
    public static final String ROUTINGINDICESCOOPKERNELWIDE = "routingIndicesCoopKernelWide";
    /** trtllm/fused_moe/RoutingKernel.cuh:338 */
    public static final String ROUTINGPERMUTATION = "routingPermutation";
    /** attention/sparse_mla_sm120/compute/mega.cuh:18 */
    public static final String ROW = "row";
    /** attention/mla_swa_sm90/device/memory.cuh:137 */
    public static final String ROW_DIRECT_OFFSET = "row_direct_offset";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:79 */
    public static final String ROW_MAX4 = "row_max4";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:84 */
    public static final String ROW_SUM4 = "row_sum4";
    /** top_p_renorm_specialized.cuh:115 */
    public static final String ROW_TARGET = "row_target";
    /** mhc/mhc_pre_glm/compact_t256.cuh:151 */
    public static final String ROWNORM = "rownorm";
    /** comm/pcie_ipc_all_reduce.cuh:1017 */
    public static final String RSAG_OWNER_FOR_PACK = "rsag_owner_for_pack";
    /** math.cuh:243 */
    public static final String RSQRT = "rsqrt";
    /** norm/fused_dit_layernorm.cuh:69 */
    public static final String RSQRTF = "rsqrtf";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:99 */
    public static final String RUN_2 = "run";
    /** trtllm/fmha/fmhaReduction.h:28 */
    public static final String RUNFMHAREDUCTION = "runFmhaReduction";
    /** gemm/fp4_gemm_template_sm120.h:152 */
    public static final String RUNFP4GEMMIMPL = "runFp4GemmImpl";
    /** trtllm/fused_moe/runner.h:579 */
    public static final String RUNLOCALIZED = "runLocalized";
    /** attention/cutlass_mla.cuh:130 */
    public static final String RUNMLA = "runMla";
    /** trtllm/fused_moe/RoutingKernel.h:278 */
    public static final String RUNMULTITILECLUSTER = "runMultiTileCluster";
    /** trtllm/fused_moe/RoutingKernel.h:487 */
    public static final String RUNPOSTTOPKPIPELINE = "runPostTopKPipeline";
    /** attention/sparse_mla_sm120/kernels/dsv41_bf16/prefill.cuh:14 */
    public static final String RUN_BF16_TILES = "run_bf16_tiles";
    /** comm/mixed_comm.cuh:244 */
    public static final String RUN_FIRST_BLOCK_Y = "run_first_block_y";
    /** attention/sm120/nvfp4_attention_sm120/api/launcher.h:36 */
    public static final String RUN_FLASH_FWD = "run_flash_fwd";
    /** attention/blackwell/fmha_cutlass_sm100.cuh:163 */
    public static final String RUN_FMHA_FWD = "run_fmha_fwd";
    /** attention/mla_swa_sm90/device/softmax.cuh:163 */
    public static final String RUN_M32_P0_SOFTMAX_HELPER = "run_m32_p0_softmax_helper";
    /** attention/sm120/nvfp4_attention_sm120/api/launcher.h:128 */
    public static final String RUN_MHA_FWD_ = "run_mha_fwd_";
    /** attention/mla_swa_sm90/device/pv_role.cuh:2 */
    public static final String RUN_PV_ROLE = "run_pv_role";
    /** attention/mla_swa_sm90/device/qk.cuh:126 */
    public static final String RUN_QK_ROLE = "run_qk_role";
    /** attention/mla_swa_sm90/device/softmax.cuh:176 */
    public static final String RUN_SOFTMAX_HELPER = "run_softmax_helper";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:235 */
    public static final String RUN_TACTIC = "run_tactic";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:720 */
    public static final String RUN_TACTIC_IMPL = "run_tactic_impl";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:843 */
    public static final String RUN_TACTIC_NO_INLINE_DOWN = "run_tactic_no_inline_down";
    /** gemm/mm_bf16_cublaslt.cuh:119 */
    public static final String RUN_WITH_DESCRIPTOR = "run_with_descriptor";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:16 */
    public static final String RUNTIME_PAGE = "runtime_page";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:592 */
    public static final String RUNTIME_TACTIC_FEASIBLE = "runtime_tactic_feasible";
    /** attention/blackwell/kernel/gather_tensor.hpp:105 */
    public static final String SAFE_DIV = "safe_div";
    /** gemm/group_gemm_nvfp4_groupwise_sm120.cuh:34 */
    public static final String SAFE_INC_PTR = "safe_inc_ptr";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:81 */
    public static final String SAFE_INV_ABSMAX = "safe_inv_absmax";
    /** comm/allreduce_fusion_ws2_specialized.cuh:232 */
    public static final String SANITIZE = "sanitize";
    /** comm/trtllm_mnnvl_allreduce.cuh:412 */
    public static final String SANITIZELAMPORTPAYLOAD = "sanitizeLamportPayload";
    /** comm/dcp_lse_reduce.cuh:132 */
    public static final String SANITIZE_LSE = "sanitize_lse";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:346 */
    public static final String SCALBNF = "scalbnf";
    /** norm/ln_silu_headers.cuh:1496 */
    public static final String SCALE = "scale";
    /** attention/hopper/attention_updater.cuh:124 */
    public static final String SCALE_APPLY_EXP2 = "scale_apply_exp2";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:63 */
    public static final String SCALE_OFFSET = "scale_offset";
    /** attention/sparse_mla_sm120/common/lse.cuh:11 */
    public static final String SCALE_OUTPUT_LSE = "scale_output_lse";
    /** pos_enc.cuh:334 */
    public static final String SCALE_STORE_BY_LANE = "scale_store_by_lane";
    /** mamba/kernel_checkpointing_ssu_precompute.cuh:306 */
    public static final String SCALE_STORE_CB = "scale_store_cb";
    /** pos_enc.cuh:255 */
    public static final String SCALE_STORE_PARTIAL_CHUNK = "scale_store_partial_chunk";
    /** attention/sparse_mla_sm120/model/kv_cache_traits.cuh:99 */
    public static final String SCALE_TO_UE8M0 = "scale_to_ue8m0";
    /** mamba/kernel_checkpointing_ssu_common.cuh:569 */
    public static final String SCAN_STEPS = "scan_steps";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2247 */
    public static final String SCHEDULER_PIPELINE = "scheduler_pipeline";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:2250 */
    public static final String SCHEDULER_THROTTLE_PIPELINE = "scheduler_throttle_pipeline";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2122 */
    public static final String SCORE_BUCKET = "score_bucket";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:2209 */
    public static final String SCORE_BUCKET4_DISPATCH = "score_bucket4_dispatch";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:2178 */
    public static final String SCORE_BUCKET4_PACKED = "score_bucket4_packed";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2159 */
    public static final String SCORE_BUCKET_RAW128 = "score_bucket_raw128";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:57 */
    public static final String SCORE_EVICT_LAST_POLICY = "score_evict_last_policy";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:69 */
    public static final String SCORE_SPATIAL_POLICY = "score_spatial_policy";
    /** comm/pcie_ipc_all_reduce.cuh:565 */
    public static final String SCRATCH_STATE_OFFSET = "scratch_state_offset";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1912 */
    public static final String SEL_FAST = "sel_fast";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2575 */
    public static final String SEL_FAST_RADIX = "sel_fast_radix";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2192 */
    public static final String SEL_FAST_SWAR = "sel_fast_swar";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:2744 */
    public static final String SEL_GEN = "sel_gen";
    /** trtllm/batched_gemm/KernelRunner.h:219 */
    public static final String SELECTGEMMCONFIG = "selectGemmConfig";
    /** trtllm/fmha/fmhaKernels.cuh:1398 */
    public static final String SELECTGQGENERATIONKERNEL = "selectGqGenerationKernel";
    /** trtllm/fmha/fmhaKernels.cuh:1158 */
    public static final String SELECTGROUPEDMLAGENERATIONKERNEL = "selectGroupedMlaGenerationKernel";
    /** trtllm/fmha/fmhaKernels.cuh:1456 */
    public static final String SELECTKERNEL = "selectKernel";
    /** trtllm/fmha/fmhaKernels.cuh:1189 */
    public static final String SELECTMLAGENERATIONKERNEL = "selectMlaGenerationKernel";
    /** trtllm/fmha/fmhaKernels.cuh:680 */
    public static final String SELECTNUMTOKENSPERPAGE = "selectNumTokensPerPage";
    /** trtllm/fmha/fmhaKernels.cuh:1063 */
    public static final String SELECTSPARSEMLAGENERATIONKERNEL = "selectSparseMlaGenerationKernel";
    /** trtllm/fmha/fmhaKernels.cuh:1275 */
    public static final String SELECTTILESIZEQFORGQAGENERATION = "selectTileSizeQForGqaGeneration";
    /** megamoe/detail/mma_sm90.cuh:35 */
    public static final String SELECT_MMA = "select_mma";
    /** comm/pcie_ipc_common.cuh:178 */
    public static final String SELECT_STAGING_SLOT = "select_staging_slot";
    /** megamoe/detail/mma_sm90.cuh:70 */
    public static final String SELECT_TYPE = "select_type";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1435 */
    public static final String SELECT_WARP_EXACT = "select_warp_exact";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:67 */
    public static final String SELECTED_DATA_OFFSET = "selected_data_offset";
    /** attention/sparse_mla_sm120/model/kv_storage.cuh:71 */
    public static final String SELECTED_SCALE_OFFSET = "selected_scale_offset";
    /** mamba/kernel_selective_state_update_stp.cuh:1033 */
    public static final String SELECTIVE_STATE_UPDATE_KERNEL_PRODUCER_CONSUMER_HORIZONTAL = "selective_state_update_kernel_producer_consumer_horizontal";
    /** mamba/kernel_selective_state_update_stp.cuh:637 */
    public static final String SELECTIVE_STATE_UPDATE_KERNEL_PRODUCER_CONSUMER_VERTICAL = "selective_state_update_kernel_producer_consumer_vertical";
    /** mamba/kernel_selective_state_update_stp.cuh:77 */
    public static final String SELECTIVE_STATE_UPDATE_KERNEL_SIMPLE = "selective_state_update_kernel_simple";
    /** comm/dcp_lse_reduce.cuh:153 */
    public static final String SEND_ROW = "send_row";
    /** trtllm/fmha/decoder_impl_common.h:158 */
    public static final String SERIALIZE = "serialize";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:70 */
    public static final String SET = "set";
    /** trtllm/fmha/fmhaRunnerParams.h:408 */
    public static final String SETATTENTIONMASKTYPE = "setAttentionMaskType";
    /** gemm/bmm_fp8.cuh:94 */
    public static final String SETATTRIBUTE = "setAttribute";
    /** trtllm/fused_moe/RoutingKernel.h:191 */
    public static final String SETBASEPARAMS = "setBaseParams";
    /** trtllm/fused_moe/RoutingKernel.cuh:247 */
    public static final String SETBITS = "setBits";
    /** air_top_p.cuh:116 */
    public static final String SETBUFPOINTERS = "setBufPointers";
    /** trtllm/fmha/kernelParams.h:673 */
    public static final String SETKERNELPARAMS = "setKernelParams";
    /** trtllm/fmha/fmhaKernels.cuh:663 */
    public static final String SETNONPORTABLECLUSTERIFNEEDED = "setNonPortableClusterIfNeeded";
    /** trtllm/fused_moe/runner.h:595 */
    public static final String SETOPSDATA = "setOpsData";
    /** megamoe/layout.cuh:291 */
    public static final String SET_BASE_PTR = "set_base_ptr";
    /** megamoe/scheduler.cuh:94 */
    public static final String SET_EXPERT_IDX = "set_expert_idx";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:177 */
    public static final String SET_FP8_DECODE_RESOURCES = "set_fp8_decode_resources";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:178 */
    public static final String SET_FP8_PREFILL_RESOURCES = "set_fp8_prefill_resources";
    /** logging.h:32 */
    public static final String SET_LOG_LEVEL = "set_log_level";
    /** comm/trtllm_moe_allreduce_fusion.cuh:922 */
    public static final String SET_NEG_ZERO = "set_neg_zero";
    /** attention/blackwell/device/sm100_mla.hpp:113 */
    public static final String SET_SPLIT_KV = "set_split_kv";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:821 */
    public static final String SET_TMEM_OFFSETS = "set_tmem_offsets";
    /** comm/mixed_comm.cuh:231 */
    public static final String SET_UC_DATA_ARRAY = "set_uc_data_array";
    /** trtllm/fmha/fmhaKernels.cuh:152 */
    public static final String SETUPKERNELSMEM = "setupKernelSmem";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:230 */
    public static final String SFBF = "sfbf";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:454 */
    public static final String SFOFF = "sfoff";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:225 */
    public static final String SFSEL = "sfsel";
    /** gemm/nvfp4_svdquant_gemm_template_sm120.h:663 */
    public static final String SHARED_STORAGE_SIZE_FOR_TACTIC = "shared_storage_size_for_tactic";
    /** norm/ln_silu_headers.cuh:444 */
    public static final String SHFL_SYNC_HELPER = "shfl_sync_helper";
    /** math.cuh:221 */
    public static final String SHFL_XOR_SYNC = "shfl_xor_sync";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:62 */
    public static final String SHUFFLE = "shuffle";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:67 */
    public static final String SHUFFLE_XOR = "shuffle_xor";
    /** attention/qsa_sparse_paged.cuh:169 */
    public static final String SIGMOID = "sigmoid";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:562 */
    public static final String SIGMOID_ACCURATE = "sigmoid_accurate";
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:560 */
    public static final String SIGMOID_EXP = "sigmoid_exp";
    /** mhc/mhc_pre_glm/compact_t256.cuh:150 */
    public static final String SIGMOIDF = "sigmoidf";
    /** comm/pcie_ipc_all_gather.cuh:227 */
    public static final String SIGNAL_BASE = "signal_base";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:95 */
    public static final String SILU_MUL = "silu_mul";
    /** mhc/mhc_pre_glm/compact_t256.cuh:176 */
    public static final String SINKHORN20_FACTORED = "sinkhorn20_factored";
    /** mhc/mhc_pre_glm/compact_t256.cuh:225 */
    public static final String SINKHORN_FLUSH = "sinkhorn_flush";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:196 */
    public static final String SIZE_T = "size_t";
    /** gemm/gemm_groupwise_sm100.cuh:161 */
    public static final String SIZES = "sizes";
    /** attention/mla_swa_sm90/config.cuh:129 */
    public static final String SLICE = "slice";
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:796 */
    public static final String SLICE_ACCUMULATOR = "slice_accumulator";
    /** attention/sparse_mla_sm120/pipeline/stage_contracts.cuh:12 */
    public static final String SLOT = "slot";
    /** comm/allreduce_fusion_ws2_specialized.cuh:654 */
    public static final String SLOT_BYTES = "slot_bytes";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:145 */
    public static final String SLOT_WORDS = "slot_words";
    /** comm/ulysses_lowp.cuh:171 */
    public static final String SLOTS = "slots";
    /** gemm/mxfp8_gemm_cutlass_template.h:196 */
    public static final String SM100CANDIDATECONFIGS = "sm100CandidateConfigs";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:152 */
    public static final String SM90_MXFP4_NUM_THREADS = "sm90_mxfp4_num_threads";
    /** megamoe/sm90_mxfp4_mega_moe_fused.cuh:148 */
    public static final String SM90_MXFP4_SPLIT_DECODE = "sm90_mxfp4_split_decode";
    /** megamoe/sm90_nvfp4_mega_moe_fused.cuh:258 */
    public static final String SM90_NVFP4_PUSH_DISPATCH_ROWS = "sm90_nvfp4_push_dispatch_rows";
    /** trtllm/fmha/fmhaRunner.cuh:62 */
    public static final String SMVERSION = "smVersion";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:36 */
    public static final String SM_ADDR = "sm_addr";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:80 */
    public static final String SMADDR = "smaddr";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:276 */
    public static final String SMALL_SCALE_WORD = "small_scale_word";
    /** attention/prefill.cuh:699 */
    public static final String SMEM_2 = "smem";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:582 */
    public static final String SMEM_ADDR = "smem_addr";
    /** mhc/mhc_pre_glm/compact_t256.cuh:615 */
    public static final String SMEM_BYTES = "smem_bytes";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:28 */
    public static final String SMEM_DOWN = "smem_down";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_tmem.cuh:74 */
    public static final String SMEM_DOWN_STORAGE = "smem_down_storage";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:113 */
    public static final String SMEM_DOWN_TMA = "smem_down_tma";
    /** colonels/fused_moe_w8a8_up_down_acc.cuh:38 */
    public static final String SMEM_LAYOUT = "smem_layout";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:44 */
    public static final String SMEM_OVERLAY_OFFSET = "smem_overlay_offset";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:35 */
    public static final String SMEM_PERSISTENT = "smem_persistent";
    /** permuted_smem.cuh:60 */
    public static final String SMEM_T = "smem_t";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:78 */
    public static final String SMEM_TO_GMEM = "smem_to_gmem";
    /** comm/allreduce_fusion_ws2_specialized.cuh:357 */
    public static final String SMEM_U32 = "smem_u32";
    /** colonels/fused_moe_bf16_up_down_acc_persistent.cuh:21 */
    public static final String SMEM_UP = "smem_up";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:1519 */
    public static final String SOFTMAX = "softmax";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:880 */
    public static final String SOFTMAX_EXP2 = "softmax_exp2";
    /** attention/sparse_mla_sm120/compute/online_softmax.cuh:65 */
    public static final String SOFTMAX_LSE = "softmax_lse";
    /** attention/mla_swa_sm90/device/softmax.cuh:22 */
    public static final String SOFTMAX_ONE_ROW = "softmax_one_row";
    /** attention/mla_swa_sm90/device/softmax.cuh:11 */
    public static final String SOFTMAX_ORDERED_WARP_MAX = "softmax_ordered_warp_max";
    /** attention/sm120/nvfp4_attention_sm120/compute/consumer/softmax.cuh:362 */
    public static final String SOFTMAX_QUANTIZE_N64 = "softmax_quantize_n64";
    /** attention/blackwell/collective/sm100_fmha_fwd_mainloop_tma_warpspecialized.hpp:487 */
    public static final String SOFTMAX_STEP = "softmax_step";
    /** attention/mla_swa_sm90/device/softmax.cuh:89 */
    public static final String SOFTMAX_TWO_ROWS_HALFWARP = "softmax_two_rows_halfwarp";
    /** attention/sparse_mla_sm120/compute/online_softmax.cuh:44 */
    public static final String SOFTMAX_WARP_MAX = "softmax_warp_max";
    /** attention/sparse_mla_sm120/compute/online_softmax.cuh:54 */
    public static final String SOFTMAX_WARP_SUM = "softmax_warp_sum";
    /** mamba/common.cuh:84 */
    public static final String SOFTPLUS = "softplus";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/prefill_sg.cuh:100 */
    public static final String SPARSE_MLA_PREFILL_MATH_PC = "sparse_mla_prefill_math_pc";
    /** norm/ln_silu_headers.cuh:621 */
    public static final String SPIN_WAIT_ = "spin_wait_";
    /** comm/moe_alltoall_sentinel.cuh:227 */
    public static final String SPLAT = "splat";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:611 */
    public static final String SPLIT_RANGE = "split_range";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:635 */
    public static final String SPLITK_FLAT_PUSH_REDUCE = "splitk_flat_push_reduce";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:720 */
    public static final String SPLITK_FLAT_PUSH_REDUCE_M12_S16 = "splitk_flat_push_reduce_m12_s16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:813 */
    public static final String SPLITK_FLAT_PUSH_REDUCE_M4_S16 = "splitk_flat_push_reduce_m4_s16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:940 */
    public static final String SPLITK_PUSH_REDUCE_M2_KU = "splitk_push_reduce_m2_ku";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:878 */
    public static final String SPLITK_PUSH_REDUCE_M2_S8 = "splitk_push_reduce_m2_s8";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:447 */
    public static final String SPREAD4 = "spread4";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:58 */
    public static final String SPTR = "sptr";
    /** fused_moe/hash_topk.cuh:52 */
    public static final String SQRTF = "sqrtf";
    /** mamba/kernel_checkpointing_ssu.cuh:1229 */
    public static final String SSU_CHECKPOINT = "ssu_checkpoint";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1273 */
    public static final String SSU_CHECKPOINT_8BIT = "ssu_checkpoint_8bit";
    /** mamba/kernel_checkpointing_ssu.cuh:1268 */
    public static final String SSU_NOCHECKPOINT = "ssu_nocheckpoint";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:1251 */
    public static final String SSU_NOCHECKPOINT_8BIT = "ssu_nocheckpoint_8bit";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/fx103.cuh:53 */
    public static final String ST2 = "st2";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:73 */
    public static final String STONE = "stOne";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/xp.cuh:63 */
    public static final String STPAIR = "stPair";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/g5.cuh:66 */
    public static final String STY = "stY";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:150 */
    public static final String ST_ASYNC_F4 = "st_async_f4";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:111 */
    public static final String ST_ASYNC_U32 = "st_async_u32";
    /** attention/msa_sparse_decode_fp8kv_sm103/f16core.cuh:117 */
    public static final String ST_ASYNC_U64 = "st_async_u64";
    /** comm/allreduce_fusion_ws2_specialized.cuh:184 */
    public static final String ST_B32 = "st_b32";
    /** mhc/mhc_pre_glm/compact_t256.cuh:147 */
    public static final String ST_CLUSTER = "st_cluster";
    /** comm/allreduce_fusion_ws2_specialized.cuh:194 */
    public static final String ST_CS = "st_cs";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:87 */
    public static final String ST_CS_V4 = "st_cs_v4";
    /** comm/trtllm_allreduce_fusion.cuh:1214 */
    public static final String ST_FLAG = "st_flag";
    /** comm/trtllm_allreduce_fusion.cuh:1217 */
    public static final String ST_FLAG_RELAXED = "st_flag_relaxed";
    /** comm/vllm_custom_all_reduce.cuh:157 */
    public static final String ST_FLAG_RELEASE = "st_flag_release";
    /** comm/vllm_custom_all_reduce.cuh:175 */
    public static final String ST_FLAG_VOLATILE = "st_flag_volatile";
    /** vec_dtypes.cuh:41 */
    public static final String ST_GLOBAL_RELEASE = "st_global_release";
    /** vec_dtypes.cuh:54 */
    public static final String ST_GLOBAL_VOLATILE = "st_global_volatile";
    /** colonels/fused_moe_helpers.cuh:1234 */
    public static final String ST_MATRIX_X1_TRANS = "st_matrix_x1_trans";
    /** colonels/fused_moe_helpers.cuh:1227 */
    public static final String ST_MATRIX_X2_TRANS = "st_matrix_x2_trans";
    /** colonels/fused_moe_helpers.cuh:1202 */
    public static final String ST_MATRIX_X4 = "st_matrix_x4";
    /** colonels/fused_moe_helpers.cuh:1209 */
    public static final String ST_MATRIX_X4_TRANS = "st_matrix_x4_trans";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:145 */
    public static final String ST_NA_GLOBAL = "st_na_global";
    /** utils.cuh:548 */
    public static final String ST_NA_GLOBAL_S16 = "st_na_global_s16";
    /** utils.cuh:573 */
    public static final String ST_NA_GLOBAL_V1 = "st_na_global_v1";
    /** utils.cuh:580 */
    public static final String ST_NA_GLOBAL_V2 = "st_na_global_v2";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:71 */
    public static final String ST_RANK_F4 = "st_rank_f4";
    /** topk.cuh:109 */
    public static final String ST_RELEASE = "st_release";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1662 */
    public static final String ST_RELEASE_CTA_S = "st_release_cta_s";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:294 */
    public static final String ST_RELEASE_GPU = "st_release_gpu";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:291 */
    public static final String ST_RELEASE_SYS = "st_release_sys";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:51 */
    public static final String ST_RELEASE_SYS_GLOBAL = "st_release_sys_global";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device.cuh:108 */
    public static final String ST_SCORE_V4 = "st_score_v4";
    /** megamoe/detail/ptx.cuh:184 */
    public static final String ST_SHARED = "st_shared";
    /** megamoe/detail/ptx.cuh:188 */
    public static final String ST_SHARED_CLUSTER_ASYNC = "st_shared_cluster_async";
    /** comm/allreduce_fusion_ws2_specialized.cuh:188 */
    public static final String ST_V2 = "st_v2";
    /** comm/allreduce_fusion_ws2_specialized.cuh:178 */
    public static final String ST_V4 = "st_v4";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:511 */
    public static final String STAGE_BUFS = "stage_bufs";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:523 */
    public static final String STAGE_BYTES = "stage_bytes";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:825 */
    public static final String STAGE_BYTES4 = "stage_bytes4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:68 */
    public static final String STAGE_FP8X16_AS_BF16 = "stage_fp8x16_as_bf16";
    /** comm/pcie_ipc_all_gather.cuh:231 */
    public static final String STAGING_BASE = "staging_base";
    /** mamba/kernel_checkpointing_ssu_8bit.cuh:111 */
    public static final String STATE_BYTE_OF = "state_byte_of";
    /** attention/state.cuh:28 */
    public static final String STATE_T = "state_t";
    /** norm/ln_fwd_silu_kernel.cuh:126 */
    public static final String STATS_2 = "stats";
    /** attention/mla_swa_sm90/device/pv.cuh:78 */
    public static final String STEP = "step";
    /** mma.cuh:183 */
    public static final String STMATRIX_M8N8X4 = "stmatrix_m8n8x4";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:126 */
    public static final String STMATRIX_X4_TRANS_B8 = "stmatrix_x4_trans_b8";
    /** mamba/kernel_checkpointing_ssu.cuh:193 */
    public static final String STOCHASTIC_ROUND_PAIR_WITH_PHILOX_REFRESH = "stochastic_round_pair_with_philox_refresh";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:84 */
    public static final String STORE = "store";
    /** gemm/specialized_gemm_fp8_blockwise_sm120/table_kernel.cuh:63 */
    public static final String STORE2 = "store2";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:434 */
    public static final String STORE4 = "store4";
    /** permuted_smem.cuh:182 */
    public static final String STORE_128B = "store_128b";
    /** attention/sparse_mla_sm120/arch/cp_async.cuh:119 */
    public static final String STORE_8F_EVICT_LAST = "store_8f_evict_last";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:500 */
    public static final String STORE_DOWN_PAIR = "store_down_pair";
    /** vec_dtypes.cuh:735 */
    public static final String STORE_GLOBAL_RELEASE = "store_global_release";
    /** comm/pcie_ipc_common.cuh:85 */
    public static final String STORE_GLOBAL_U32 = "store_global_u32";
    /** comm/pcie_ipc_common.cuh:157 */
    public static final String STORE_GLOBAL_U4 = "store_global_u4";
    /** vec_dtypes.cuh:737 */
    public static final String STORE_GLOBAL_VOLATILE = "store_global_volatile";
    /** comm/pcie_ipc_common.cuh:151 */
    public static final String STORE_GLOBAL_VOLATILE_U4 = "store_global_volatile_u4";
    /** concat_mla.cuh:57 */
    public static final String STORE_NOPE = "store_nope";
    /** mamba/kernel_checkpointing_ssu_common.cuh:2110 */
    public static final String STORE_OLD_B = "store_old_B";
    /** mamba/kernel_checkpointing_ssu_common.cuh:2022 */
    public static final String STORE_OLD_X = "store_old_x";
    /** comm/pcie_ipc_all_reduce.cuh:448 */
    public static final String STORE_PACK_VOLATILE = "store_pack_volatile";
    /** comm/moe_alltoall_sentinel.cuh:436 */
    public static final String STORE_RECEIVED_VECTOR = "store_received_vector";
    /** comm/pcie_ipc_all_reduce.cuh:163 */
    public static final String STORE_RELEASE_I32 = "store_release_i32";
    /** comm/dcp_lse_reduce.cuh:92 */
    public static final String STORE_RELEASE_SYS = "store_release_sys";
    /** comm/pcie_ipc_common.cuh:109 */
    public static final String STORE_RELEASE_SYSTEM_U32 = "store_release_system_u32";
    /** concat_mla.cuh:60 */
    public static final String STORE_ROPE = "store_rope";
    /** attention/mla_swa_sm90/device/memory.cuh:144 */
    public static final String STORE_SCORE_FRAGMENT = "store_score_fragment";
    /** mamba/kernel_checkpointing_ssu_common.cuh:1981 */
    public static final String STORE_STATE = "store_state";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:177 */
    public static final String STORE_TAIL = "store_tail";
    /** norm/ln_silu_headers.cuh:368 */
    public static final String STORE_TO = "store_to";
    /** comm/moe_alltoall_sentinel.cuh:294 */
    public static final String STORE_TOPK_WORDS = "store_topk_words";
    /** comm/pcie_ipc_all_reduce.cuh:523 */
    public static final String STORE_U4_VOLATILE = "store_u4_volatile";
    /** comm/moe_alltoall_sentinel.cuh:211 */
    public static final String STORE_VOLATILE = "store_volatile";
    /** comm/pcie_ipc_all_reduce.cuh:265 */
    public static final String STORE_VOLATILE_I32 = "store_volatile_i32";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:113 */
    public static final String STORE_ZERO = "store_zero";
    /** utils.cuh:519 */
    public static final String SUB_IF_GREATER_OR_ZERO = "sub_if_greater_or_zero";
    /** comm/moe_alltoall_sentinel.cuh:783 */
    public static final String SUM_GROUP = "sum_group";
    /** trtllm/fmha/fmhaKernels.cuh:258 */
    public static final String SUPPORTSGQAGROUPINGTOKENSHEADSQ = "supportsGqaGroupingTokensHeadsQ";
    /** utils.cuh:591 */
    public static final String SWAP = "swap";
    /** colonels/fused_moe_helpers.cuh:57 */
    public static final String SWIGLU_MUL = "swiglu_mul";
    /** colonels/fused_moe_helpers.cuh:65 */
    public static final String SWIZZLE = "swizzle";
    /** attention/mla_swa_sm90/device/memory.cuh:6 */
    public static final String SWIZZLED_SHARED_BF16_ADDRESS = "swizzled_shared_bf16_address";
    /** comm/trtllm_allreduce_fusion.cuh:1183 */
    public static final String SYNC = "sync";
    /** trtllm/common/cudaUtils.h:142 */
    public static final String SYNCANDCHECK = "syncAndCheck";
    /** trtllm/fmha/fmhaKernels.cuh:1248 */
    public static final String SYNCGQAGENERATIONTRAITSFORKERNELHASH = "syncGqaGenerationTraitsForKernelHash";
    /** megamoe/detail/ptx.cuh:18 */
    public static final String SYNC_ALIGNED = "sync_aligned";
    /** attention/decode.cuh:157 */
    public static final String SYNC_STATE = "sync_state";
    /** megamoe/detail/ptx.cuh:22 */
    public static final String SYNC_UNALIGNED = "sync_unaligned";
    /** trtllm/common.h:97 */
    public static final String SYSINFO = "sysinfo";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:384 */
    public static final String T1_CLUSTER_BARRIER = "t1_cluster_barrier";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:372 */
    public static final String T1_CP_ASYNC16 = "t1_cp_async16";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:475 */
    public static final String T1_DOT16_NATIVE = "t1_dot16_native";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:492 */
    public static final String T1_DOT16_NATIVE_PAIR = "t1_dot16_native_pair";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:451 */
    public static final String T1_DOT16_PACKED = "t1_dot16_packed";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:422 */
    public static final String T1_GRID_BARRIER = "t1_grid_barrier";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1083 */
    public static final String T1_TAIL = "t1_tail";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:94 */
    public static final String T1_U32_AS_HALF2_F2 = "t1_u32_as_half2_f2";
    /** attention/mla_swa_sm90/device/entries.cuh:37 */
    public static final String TACTIC_KERNEL_POINTER = "tactic_kernel_pointer";
    /** top_p_renorm_specialized.cuh:195 */
    public static final String TAIL_FIX = "tail_fix";
    /** math.cuh:253 */
    public static final String TANH = "tanh";
    /** megamoe/scheduler.cuh:496 */
    public static final String TASK_INFO_T = "task_info_t";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:333 */
    public static final String TC_COMMIT = "tc_commit";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:338 */
    public static final String TC_COMMIT2 = "tc_commit2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:329 */
    public static final String TC_FENCE_AFTER = "tc_fence_after";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:330 */
    public static final String TC_FENCE_BEFORE = "tc_fence_before";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:331 */
    public static final String TC_WAIT_LD = "tc_wait_ld";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:332 */
    public static final String TC_WAIT_ST = "tc_wait_st";
    /** colonels/fused_moe_helpers.cuh:1354 */
    public static final String TCGEN05_COMMIT = "tcgen05_commit";
    /** colonels/fused_moe_helpers.cuh:1331 */
    public static final String TCGEN05_MMA_F16 = "tcgen05_mma_f16";
    /** colonels/fused_moe_helpers.cuh:1342 */
    public static final String TCGEN05_MMA_F16_TMEM = "tcgen05_mma_f16_tmem";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:1474 */
    public static final String TEMP = "temp";
    /** layout.cuh:49 */
    public static final String TENSOR_INFO_T = "tensor_info_t";
    /** gemm/tgv_gemm.cuh:191 */
    public static final String TENSOR_SA = "tensor_sA";
    /** gemm/tgv_gemm.cuh:195 */
    public static final String TENSOR_SB = "tensor_sB";
    /** gemm/mm_mxfp8_smallm_sm107.cuh:340 */
    public static final String TERM_REBALANCED = "term_rebalanced";
    /** gemm/tgv_gemm.cuh:877 */
    public static final String TGV_GEMM_DEVICE = "tgv_gemm_device";
    /** gemm/tgv_gemm.cuh:1000 */
    public static final String TGV_GEMM_HOST = "tgv_gemm_host";
    /** attention/sm120/nvfp4_attention_sm120/common/cute_extension.h:455 */
    public static final String THR_TENSOR = "thr_tensor";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:48 */
    public static final String THREAD_ID_IN_GROUP = "thread_id_in_group";
    /** attention/hopper/attention_updater.cuh:54 */
    public static final String THREAD_REDUCE_ = "thread_reduce_";
    /** attention/cascade.cuh:166 */
    public static final String THREADBLOCK_SUM = "threadblock_sum";
    /** attention/prefill.cuh:2367 */
    public static final String THREADBLOCK_SYNC_MDO_STATES = "threadblock_sync_mdo_states";
    /** attention/cascade.cuh:123 */
    public static final String THREADBLOCK_SYNC_STATE = "threadblock_sync_state";
    /** mamba/common.cuh:86 */
    public static final String THRESHOLDED_SOFTPLUS = "thresholded_softplus";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:261 */
    public static final String THRFRG_SFA = "thrfrg_SFA";
    /** attention/sm120/nvfp4_attention_sm120/compute/mainloop.cuh:288 */
    public static final String THRFRG_SFB = "thrfrg_SFB";
    /** comm/pcie_ipc_all_reduce.cuh:243 */
    public static final String TICK = "tick";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:67 */
    public static final String TILE64 = "tile64";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:62 */
    public static final String TILE_ATOM_TO_SHAPE_SFQKV = "tile_atom_to_shape_SFQKV";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:68 */
    public static final String TILE_ATOM_TO_SHAPE_SFVT = "tile_atom_to_shape_SFVt";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:477 */
    public static final String TILE_SCHEDULER = "tile_scheduler";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1253 */
    public static final String TILE_SMEM_BYTES = "tile_smem_bytes";
    /** attention/sm120/nvfp4_attention_sm120/quantization/fp4_layout.h:66 */
    public static final String TILE_TO_SHAPE = "tile_to_shape";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:214 */
    public static final String TM_FENCE_BEFORE_LD = "tm_fence_before_ld";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:211 */
    public static final String TM_FENCE_BEFORE_SYNC = "tm_fence_before_sync";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:198 */
    public static final String TM_LD16 = "tm_ld16";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:208 */
    public static final String TM_WAIT_LD = "tm_wait_ld";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:290 */
    public static final String TMA3D = "tma3d";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:297 */
    public static final String TMA3D_PF = "tma3d_pf";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:110 */
    public static final String TMA_BAR_EXPECT = "tma_bar_expect";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:105 */
    public static final String TMA_BAR_INIT = "tma_bar_init";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:116 */
    public static final String TMA_BAR_WAIT = "tma_bar_wait";
    /** colonels/fused_moe_helpers.cuh:949 */
    public static final String TMA_BARRIER_ADDRESS = "tma_barrier_address";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:25 */
    public static final String TMA_LOAD = "tma_load";
    /** megamoe/detail/ptx.cuh:363 */
    public static final String TMA_LOAD_1D = "tma_load_1d";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:130 */
    public static final String TMA_LOAD_2D = "tma_load_2d";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:131 */
    public static final String TMA_LOAD_V = "tma_load_v";
    /** attention/msa_sparse_decode_fp8kv_sm103/dkf16.cuh:142 */
    public static final String TMA_LOAD_V_HALF = "tma_load_v_half";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:32 */
    public static final String TMA_STORE = "tma_store";
    /** megamoe/detail/ptx.cuh:376 */
    public static final String TMA_STORE_1D = "tma_store_1d";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:38 */
    public static final String TMA_STORE_ARRIVE = "tma_store_arrive";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:42 */
    public static final String TMA_STORE_WAIT = "tma_store_wait";
    /** fused_moe/bf16_moe_decode_sm103.cuh:154 */
    public static final String TMA_W1_G2S = "tma_w1_g2s";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1638 */
    public static final String TMA_X6_G2S = "tma_x6_g2s";
    /** fused_moe/bf16_moe_decode_sm103.cuh:163 */
    public static final String TMA_X_G2S = "tma_x_g2s";
    /** fused_moe/bf16_moe_decode_sm103.cuh:183 */
    public static final String TMA_X_GATHER4_CACHED_G2S = "tma_x_gather4_cached_g2s";
    /** fused_moe/bf16_moe_decode_sm103.cuh:172 */
    public static final String TMA_X_GATHER4_G2S = "tma_x_gather4_g2s";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:305 */
    public static final String TMEM_ALLOC = "tmem_alloc";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:317 */
    public static final String TMEM_ALLOC2 = "tmem_alloc2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:314 */
    public static final String TMEM_DEALLOC = "tmem_dealloc";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:326 */
    public static final String TMEM_DEALLOC2 = "tmem_dealloc2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:500 */
    public static final String TMEM_LD128 = "tmem_ld128";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:487 */
    public static final String TMEM_LD32 = "tmem_ld32";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:455 */
    public static final String TMEM_LD_RED128 = "tmem_ld_red128";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:423 */
    public static final String TMEM_LD_RED32 = "tmem_ld_red32";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:436 */
    public static final String TMEM_LD_RED64 = "tmem_ld_red64";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:311 */
    public static final String TMEM_RELINQUISH = "tmem_relinquish";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:323 */
    public static final String TMEM_RELINQUISH2 = "tmem_relinquish2";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:547 */
    public static final String TMEM_ST128 = "tmem_st128";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:531 */
    public static final String TMEM_ST32 = "tmem_st32";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:543 */
    public static final String TMEM_ST4 = "tmem_st4";
    /** norm/ln_silu_headers.cuh:348 */
    public static final String TO = "to";
    /** comm/trtllm_mnnvl_allreduce.cuh:148 */
    public static final String TOFLOAT = "toFloat";
    /** mamba/conversion.cuh:33 */
    public static final String TOFLOAT2 = "toFloat2";
    /** trtllm/common.h:221 */
    public static final String TOSTR = "toStr";
    /** attention/sparse_mla_sm120/arch/common.cuh:48 */
    public static final String TO_BF16 = "to_bf16";
    /** comm/dcp_lse_reduce.cuh:113 */
    public static final String TO_F32 = "to_f32";
    /** top_p_renorm_specialized.cuh:98 */
    public static final String TO_FIX = "to_fix";
    /** comm/pcie_ipc_all_reduce.cuh:275 */
    public static final String TO_FLOAT = "to_float";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill.cuh:32 */
    public static final String TO_FP8 = "to_fp8";
    /** attention/blackwell/device/sm100_mla.hpp:94 */
    public static final String TO_REDUCTION_ARGS = "to_reduction_args";
    /** attention/blackwell/collective/fmha_common.hpp:96 */
    public static final String TO_TILED_MMA_SM100_TS = "to_tiled_mma_sm100_ts";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:85 */
    public static final String TO_UE8M0 = "to_ue8m0";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:122 */
    public static final String TO_UNDERLYING_ARGUMENTS = "to_underlying_arguments";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1176 */
    public static final String TOKEN_SRC = "token_src";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:144 */
    public static final String TOPKCOMPARESWAP = "topkCompareSwap";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:158 */
    public static final String TOPKMERGEPAIRS = "topkMergePairs";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:169 */
    public static final String TOPKOEM = "topkOEM";
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:185 */
    public static final String TOPKSORTBATCHER = "topkSortBatcher";
    /** comm/moe_alltoall_sentinel.cuh:99 */
    public static final String TOPK_ROW_VECTORS = "topk_row_vectors";
    /** top_p_renorm_specialized.cuh:804 */
    public static final String TOPP_RENORM_LAUNCH = "topp_renorm_launch";
    /** mamba/kernel_checkpointing_ssu_common.cuh:72 */
    public static final String TRACKER_OFFSET = "tracker_offset";
    /** topk.cuh:1037 */
    public static final String TRANSFORM_INDEX = "transform_index";
    /** attention/blackwell/kernel/gather_tensor.hpp:153 */
    public static final String TRANSFORM_LAYOUT = "transform_layout";
    /** attention/blackwell/collective/fmha_fusion.hpp:171 */
    public static final String TRANSFORM_LEAF = "transform_leaf";
    /** attention/prefill.cuh:2325 */
    public static final String TRANSFORM_OUTPUT = "transform_output";
    /** attention/blackwell/collective/sm100_fmha_load_cpasync_warpspecialized.hpp:80 */
    public static final String TRANSPOSE = "transpose";
    /** attention/sparse_mla_sm120/compute/nvfp4_vt.cuh:46 */
    public static final String TRANSPOSE_E2M1_16X16 = "transpose_e2m1_16x16";
    /** attention/sparse_mla_sm120/compute/nvfp4_vt.cuh:30 */
    public static final String TRANSPOSE_E2M1_16X16_STAGE = "transpose_e2m1_16x16_stage";
    /** mamba/kernel_checkpointing_ssu_common.cuh:612 */
    public static final String TREE_PATH_SCAN = "tree_path_scan";
    /** norm/ln_silu_headers.cuh:37 */
    public static final String TRUE_TYPE = "true_type";
    /** trtllm/fmha/fmhaKernels.cuh:440 */
    public static final String TRYRUN = "tryRun";
    /** comm/pcie_ipc_all_gather.cuh:93 */
    public static final String TRY_COMPUTE_WORKSPACE_LAYOUT = "try_compute_workspace_layout";
    /** gemm/tgv_gemm.cuh:67 */
    public static final String TRY_WAIT_BARRIER = "try_wait_barrier";
    /** air_top_p.cuh:96 */
    public static final String TWIDDLEOUT = "twiddleOut";
    /** comm/trtllm_mnnvl_allreduce.cuh:1799 */
    public static final String TWOSHOTALLREDUCEFUSIONDISPATCH = "twoshotAllreduceFusionDispatch";
    /** experimental/resserve/quant_utils.cuh:158 */
    public static final String U32X2 = "u32x2";
    /** fused_moe/bf16_moe_decode_sm103.cuh:281 */
    public static final String U4GET = "u4get";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/common.cuh:88 */
    public static final String UE8 = "ue8";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:89 */
    public static final String UE8M0 = "ue8m0";
    /** norm/ln_silu_headers.cuh:142 */
    public static final String UINT16 = "uint16";
    /** math.cuh:44 */
    public static final String UINT32_AS_HALF2 = "uint32_as_half2";
    /** attention/mla_swa_sm90/device/memory.cuh:14 */
    public static final String UINT32_T = "uint32_t";
    /** megamoe/sm90_nvfp4_mega_moe_mode2_dequant.cuh:61 */
    public static final String UINT4 = "uint4";
    /** norm/ln_silu_headers.cuh:148 */
    public static final String UINT8 = "uint8";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1096 */
    public static final String UINT8_T = "uint8_t";
    /** attention/sparse_mla_sm120/model/scale_convert.cuh:52 */
    public static final String UINT_AS_FLOAT = "uint_as_float";
    /** fastdiv.cuh:26 */
    public static final String UINT_FASTDIV = "uint_fastdiv";
    /** comm/ulysses_all_to_all.cuh:131 */
    public static final String ULYSSES_A2A_ALIGNED_PEER = "ulysses_a2a_aligned_peer";
    /** comm/ulysses_all_to_all.cuh:222 */
    public static final String ULYSSES_A2A_MOVE = "ulysses_a2a_move";
    /** comm/ulysses_all_to_all.cuh:168 */
    public static final String ULYSSES_A2A_PAIRED_8B = "ulysses_a2a_paired_8b";
    /** comm/ulysses_all_to_all.cuh:67 */
    public static final String ULYSSES_BARRIER = "ulysses_barrier";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:346 */
    public static final String UMMA = "umma";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:355 */
    public static final String UMMA2 = "umma2";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1022 */
    public static final String UMMA2_CLOSE_B3 = "umma2_close_b3";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1006 */
    public static final String UMMA2_OPEN_B3 = "umma2_open_b3";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:366 */
    public static final String UMMA2_TS = "umma2_ts";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:172 */
    public static final String UMMA_COMMIT = "umma_commit";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:657 */
    public static final String UMMA_WS_B3 = "umma_ws_b3";
    /** norm/ln_silu_headers.cuh:1331 */
    public static final String UMULHI = "umulhi";
    /** comm/mixed_comm.cuh:80 */
    public static final String UNICAST_STORE = "unicast_store";
    /** fused_qk_norm_rope.cuh:53 */
    public static final String UNPACK_2 = "unpack";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/decode_kernel.cuh:47 */
    public static final String UNPACK16 = "unpack16";
    /** comm/rdma_moe_alltoall/kernels/utils.cuh:191 */
    public static final String UNPACK2 = "unpack2";
    /** attention/msa_sparse_decode_fp8kv_sm103/c12.cuh:219 */
    public static final String UNPACK4 = "unpack4";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:739 */
    public static final String UNPACK8_BF = "unpack8_bf";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:182 */
    public static final String UNPACK_BF = "unpack_bf";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/gemv.cuh:45 */
    public static final String UNPACK_BF16X16 = "unpack_bf16x16";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:203 */
    public static final String UNPACK_H = "unpack_h";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:172 */
    public static final String UNSTAGESMEMLAYOUT = "unstageSmemLayout";
    /** comm/vllm_custom_all_reduce.cuh:129 */
    public static final String UPCAST = "upcast";
    /** comm/vllm_custom_all_reduce.cuh:91 */
    public static final String UPCAST_S = "upcast_s";
    /** permuted_smem.cuh:42 */
    public static final String UPCAST_SIZE = "upcast_size";
    /** comm/trtllm_moe_allreduce_fusion.cuh:746 */
    public static final String UPDATE = "update";
    /** trtllm/fused_moe/IntFastDiv.h:63 */
    public static final String UPDATEMAGICNUMBERS = "updateMagicNumbers";
    /** comm/mixed_comm_decl.cuh:262 */
    public static final String UPDATE_BUFFER_INDEX = "update_buffer_index";
    /** attention/decode.cuh:133 */
    public static final String UPDATE_LOCAL_STATE = "update_local_state";
    /** attention/variant_helper.cuh:60 */
    public static final String UPDATE_M_D = "update_m_d";
    /** attention/mla_hopper.cuh:584 */
    public static final String UPDATE_MD_ = "update_md_";
    /** attention/prefill.cuh:2083 */
    public static final String UPDATE_MDO_STATES = "update_mdo_states";
    /** attention/mla.cuh:489 */
    public static final String UPDATE_MDO_STATES_ = "update_mdo_states_";
    /** norm/ln_silu_headers.cuh:942 */
    public static final String UPDATE_NORM_STATS = "update_norm_stats";
    /** comm/mixed_comm_decl.cuh:273 */
    public static final String UPDATE_NS_RESET_SIZE = "update_ns_reset_size";
    /** mamba/kernel_selective_state_update_mtp_async_horizontal.cuh:141 */
    public static final String UPDATE_STATE_ASYNC_HORIZONTAL = "update_state_async_horizontal";
    /** mamba/kernel_selective_state_update_mtp_simple.cuh:273 */
    public static final String UPDATE_STATE_SIMPLE = "update_state_simple";
    /** comm/mixed_comm_decl.cuh:269 */
    public static final String UPDATE_VM_RESET_SIZE = "update_vm_reset_size";
    /** trtllm/fmha/fmhaKernels.cuh:674 */
    public static final String USEDYNAMICNUMTOKENSPERPAGE = "useDynamicNumTokensPerPage";
    /** trtllm/fmha/fmhaKernels.cuh:1021 */
    public static final String USESWAPSMMAABMLAGENKERNEL = "useSwapsMmaAbMlaGenKernel";
    /** comm/trtllm_mnnvl_allreduce.cuh:122 */
    public static final String USEWARPGROUPREDUCTION = "useWarpGroupReduction";
    /** trtllm/fused_moe/RoutingKernel.cuh:106 */
    public static final String USEWIDECOOPKERNEL = "useWideCoopKernel";
    /** attention/prefill.cuh:167 */
    public static final String USE_KV_REPACK = "use_kv_repack";
    /** comm/trtllm_moe_allreduce_fusion.cuh:941 */
    public static final String USE_ONESHOT = "use_oneshot";
    /** trtllm/fmha/fmhaKernels.cuh:1142 */
    public static final String USESGROUPEDMLAGENERATIONKERNEL = "usesGroupedMlaGenerationKernel";
    /** attention/mla_swa_sm90/device/sync.cuh:66 */
    public static final String V0_HELPER_DONE = "v0_helper_done";
    /** attention/mla_swa_sm90/device/sync.cuh:70 */
    public static final String V0_PV_WARPGROUPS_BARRIER = "v0_pv_warpgroups_barrier";
    /** attention/mla_swa_sm90/device/sync.cuh:15 */
    public static final String V0_SCORE_READY = "v0_score_ready";
    /** attention/mla_swa_sm90/device/sync.cuh:19 */
    public static final String V0_WAIT_HELPER_DONE = "v0_wait_helper_done";
    /** attention/mla_swa_sm90/device/sync.cuh:62 */
    public static final String V0_WAIT_SCORE_READY = "v0_wait_score_ready";
    /** attention/sparse_mla_sm120/kernels/cute_prefill/prefill_fp8.cuh:78 */
    public static final String V_PIPELINE = "v_pipeline";
    /** attention/prefill.cuh:303 */
    public static final String V_SCALE_SMEM_PTR = "v_scale_smem_ptr";
    /** attention/prefill.cuh:278 */
    public static final String V_SF_SMEM_PTR = "v_sf_smem_ptr";
    /** attention/prefill.cuh:4024 */
    public static final String V_SMEM = "v_smem";
    /** comm/pcie_ipc_common.cuh:45 */
    public static final String VALID_ELEMENT_SIZE = "valid_element_size";
    /** attention/sparse_mla_sm120/execution/launch_validation.cuh:8 */
    public static final String VALIDATE_MIXED_SMEM = "validate_mixed_smem";
    /** attention/persistent.cuh:244 */
    public static final String VARIANT_2 = "variant";
    /** vec_dtypes.cuh:2365 */
    public static final String VEC2_DTYPE = "vec2_dtype";
    /** norm/ln_silu_headers.cuh:1505 */
    public static final String VECDIVIDEANDCAST = "vecDivideAndCast";
    /** comm/trtllm_moe_allreduce_fusion.cuh:765 */
    public static final String VEC_ADD = "vec_add";
    /** pos_enc.cuh:109 */
    public static final String VEC_APPLY_LLAMA_ROPE = "vec_apply_llama_rope";
    /** pos_enc.cuh:132 */
    public static final String VEC_APPLY_LLAMA_ROPE_COS_SIN = "vec_apply_llama_rope_cos_sin";
    /** pos_enc.cuh:184 */
    public static final String VEC_APPLY_LLAMA_ROPE_COS_SIN_INTERLEAVE = "vec_apply_llama_rope_cos_sin_interleave";
    /** pos_enc.cuh:221 */
    public static final String VEC_APPLY_LLAMA_ROPE_COS_SIN_INTERLEAVE_REUSE_HALF = "vec_apply_llama_rope_cos_sin_interleave_reuse_half";
    /** pos_enc.cuh:165 */
    public static final String VEC_APPLY_LLAMA_ROPE_INTERLEAVE = "vec_apply_llama_rope_interleave";
    /** vec_dtypes.cuh:114 */
    public static final String VEC_CAST = "vec_cast";
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:22 */
    public static final String VEC_FMA_BF16_BF16 = "vec_fma_bf16_bf16";
    /** colonels/fused_moe_bf16_up_down_acc_gemv.cuh:43 */
    public static final String VEC_FMA_FP32_BF16 = "vec_fma_fp32_bf16";
    /** vec_dtypes.cuh:726 */
    public static final String VEC_T = "vec_t";
    /** air_top_p.cuh:214 */
    public static final String VECTORIZEDPROCESS = "vectorizedProcess";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:83 */
    public static final String VISIT_DECODE_HEADS = "visit_decode_heads";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:74 */
    public static final String VISIT_EXTRA_PAGE = "visit_extra_page";
    /** attention/sparse_mla_sm120/execution/attention_plan.h:25 */
    public static final String VISIT_PREFILL_HEADS = "visit_prefill_heads";
    /** comm/mixed_comm_decl.cuh:225 */
    public static final String VM_BUFFER_INDEX = "vm_buffer_index";
    /** comm/mixed_comm_decl.cuh:239 */
    public static final String VM_OFST_BUFFER = "vm_ofst_buffer";
    /** comm/mixed_comm_decl.cuh:243 */
    public static final String VM_OFST_BUFFER_PREV = "vm_ofst_buffer_prev";
    /** comm/mixed_comm.cuh:140 */
    public static final String VM_RECEIVE_DATA = "vm_receive_data";
    /** comm/mixed_comm.cuh:147 */
    public static final String VM_REDUCE_DATA = "vm_reduce_data";
    /** comm/mixed_comm_decl.cuh:237 */
    public static final String VM_RESET_SIZE = "vm_reset_size";
    /** mhc/mhc_pre_glm/compact_t256.cuh:55 */
    public static final String CPPVOLATILE = "volatile";
    /** attention/prefill.cuh:2597 */
    public static final String VOSPLIT_COMPUTE_PV = "vosplit_compute_pv";
    /** attention/prefill.cuh:4159 */
    public static final String VOSPLIT_COMPUTE_PV_FP8 = "vosplit_compute_pv_fp8";
    /** attention/prefill.cuh:320 */
    public static final String VOSPLIT_MD_SMEM_PTR = "vosplit_md_smem_ptr";
    /** attention/prefill.cuh:2589 */
    public static final String VOSPLIT_SOFTMAX_STORE_P = "vosplit_softmax_store_p";
    /** attention/prefill.cuh:2603 */
    public static final String VOSPLIT_WRITE_O = "vosplit_write_o";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:133 */
    public static final String VT_DATA = "vt_data";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:136 */
    public static final String VT_SC = "vt_sc";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:743 */
    public static final String W0_PARTIAL_TASK = "w0_partial_task";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:865 */
    public static final String W0_SPARE_TILES = "w0_spare_tiles";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:748 */
    public static final String W0_TASK = "w0_task";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:846 */
    public static final String W0_TILE_PREFIX = "w0_tile_prefix";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:852 */
    public static final String W0_TILE_ROW = "w0_tile_row";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:260 */
    public static final String W13_OF = "w13_of";
    /** fused_moe/bf16_moe_decode_sm103.cuh:1051 */
    public static final String W1_RUN = "w1_run";
    /** fused_moe/bf16_moe_decode_sm103.cuh:358 */
    public static final String W1_SEGMENT = "w1_segment";
    /** fused_moe/bf16_moe_decode_sm103.cuh:519 */
    public static final String W2_JSTART = "w2_jstart";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:267 */
    public static final String W2_OF = "w2_of";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:85 */
    public static final String W_FP8 = "w_fp8";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:82 */
    public static final String W_HEAD_SC = "w_head_sc";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/smem_layout.cuh:224 */
    public static final String W_HEAD_SC_ALL = "w_head_sc_all";
    /** attention/sparse_mla_sm120/kernels/dsv4_nvfp4/resources.cuh:127 */
    public static final String W_SC = "w_sc";
    /** attention/sm120/nvfp4_attention_sm120/primitives/tma.cuh:91 */
    public static final String WAIT = "wait";
    /** comm/trtllm_mnnvl_allreduce.cuh:327 */
    public static final String WAITANDUPDATE = "waitAndUpdate";
    /** comm/trtllm_mnnvl_allreduce.cuh:536 */
    public static final String WAITONESHOTREMOTERANKS = "waitOneshotRemoteRanks";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:111 */
    public static final String WAIT_ALL_STORES = "wait_all_stores";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:1191 */
    public static final String WAIT_CHUNK = "wait_chunk";
    /** fused_moe/bf16_moe_decode_sm103.cuh:259 */
    public static final String WAIT_DEVICE_STATE = "wait_device_state";
    /** gemm/nvfp4_svdquant_gemm_collective_sm120.h:989 */
    public static final String WAIT_FOR_INLINE_LORA_DOWN = "wait_for_inline_lora_down";
    /** comm/moe_alltoall_sentinel.cuh:220 */
    public static final String WAIT_FOR_PREVIOUS_KERNEL = "wait_for_previous_kernel";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:299 */
    public static final String WAIT_GE = "wait_ge";
    /** cp_async.cuh:57 */
    public static final String WAIT_GROUP = "wait_group";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:365 */
    public static final String WAIT_PEERS = "wait_peers";
    /** megamoe/scheduler.cuh:498 */
    public static final String WAIT_TASK_SLOT_EMPTY = "wait_task_slot_empty";
    /** gemm/nvfp4_smooth_quantize_lora_down_sm120.cuh:517 */
    public static final String WAIT_X_TILE_ASYNC = "wait_x_tile_async";
    /** attention/sparse_mla_sm120/arch/common.cuh:85 */
    public static final String WARP8_REDUCE_MAX = "warp8_reduce_max";
    /** attention/sparse_mla_sm120/arch/common.cuh:91 */
    public static final String WARP8_REDUCE_SUM = "warp8_reduce_sum";
    /** comm/ulysses_lowp.cuh:107 */
    public static final String WARPREDUCEMAX = "warpReduceMax";
    /** comm/trtllm_mnnvl_allreduce.cuh:646 */
    public static final String WARPREDUCEMAXFULL = "warpReduceMaxFull";
    /** comm/trtllm_mnnvl_allreduce.cuh:655 */
    public static final String WARPREDUCEMAXPARTIAL = "warpReduceMaxPartial";
    /** comm/trtllm_allreduce_fusion.cuh:518 */
    public static final String WARPREDUCEMAXPARTIALV2 = "warpReduceMaxPartialV2";
    /** comm/trtllm_allreduce_fusion.cuh:506 */
    public static final String WARPREDUCEMAXV2 = "warpReduceMaxV2";
    /** trtllm/common/reduceKernelUtils.cuh:79 */
    public static final String WARPREDUCESUM_2 = "warpReduceSum";
    /** comm/trtllm_mnnvl_allreduce.cuh:637 */
    public static final String WARPREDUCESUMFULL = "warpReduceSumFull";
    /** comm/trtllm_mnnvl_allreduce.cuh:670 */
    public static final String WARPREDUCESUMPARTIAL = "warpReduceSumPartial";
    /** comm/trtllm_allreduce_fusion.cuh:452 */
    public static final String WARPREDUCESUMPARTIALV2 = "warpReduceSumPartialV2";
    /** comm/trtllm_moe_allreduce_fusion.cuh:388 */
    public static final String WARPREDUCESUMV2 = "warpReduceSumV2";
    /** norm/ln_silu_headers.cuh:961 */
    public static final String WARP_CHAN_UPD_DYNAMIC = "warp_chan_upd_dynamic";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1425 */
    public static final String WARP_EXCL = "warp_excl";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:44 */
    public static final String WARP_GROUP_ID = "warp_group_id";
    /** experimental/resserve/kext_utils.cuh:26 */
    public static final String WARP_GROUP_MAX = "warp_group_max";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:36 */
    public static final String WARP_ID = "warp_id";
    /** attention/sm120/nvfp4_attention_sm120/primitives/warpgroup.cuh:40 */
    public static final String WARP_ID_IN_GROUP = "warp_id_in_group";
    /** attention/blackwell/kernel/sm100_fmha_gen_kernel_warpspecialized.hpp:49 */
    public static final String WARP_IDX_TO_WARPROLE = "warp_idx_to_WarpRole";
    /** attention/blackwell/kernel/sm100_fmha_mla_tma_warpspecialized.hpp:104 */
    public static final String WARP_IDX_TO_ROLE = "warp_idx_to_role";
    /** megamoe/detail/common.cuh:273 */
    public static final String WARP_INCLUSIVE_SUM = "warp_inclusive_sum";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:80 */
    public static final String WARP_MAX = "warp_max";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:87 */
    public static final String WARP_MAX_U32 = "warp_max_u32";
    /** megamoe/detail/common.cuh:305 */
    public static final String WARP_REDUCE = "warp_reduce";
    /** attention/sparse_mla_sm120/arch/common.cuh:70 */
    public static final String WARP_REDUCE_MAX = "warp_reduce_max";
    /** comm/trtllm_allreduce.cuh:338 */
    public static final String WARP_REDUCE_SUM = "warp_reduce_sum";
    /** mamba/kernel_checkpointing_ssu_main.cuh:269 */
    public static final String WARP_SCAN_OLD_CUMADT = "warp_scan_old_cumAdt";
    /** norm/ln_silu_headers.cuh:432 */
    public static final String WARP_SHUFFLE_DOWN = "warp_shuffle_down";
    /** norm/ln_silu_headers.cuh:423 */
    public static final String WARP_SHUFFLE_XOR = "warp_shuffle_xor";
    /** attention/sparse_mla_sm120/kernels/dsv32_fp8/resources.cuh:81 */
    public static final String WARP_SUM = "warp_sum";
    /** attention/cascade.cuh:145 */
    public static final String WARP_SYNC_STATE = "warp_sync_state";
    /** attention/blackwell/collective/fmha_common.hpp:91 */
    public static final String WARP_UNIFORM = "warp_uniform";
    /** attention/hopper.cuh:258 */
    public static final String WARPGROUP_ARRIVE = "warpgroup_arrive";
    /** attention/hopper.cuh:265 */
    public static final String WARPGROUP_COMMIT_BATCH = "warpgroup_commit_batch";
    /** attention/hopper.cuh:267 */
    public static final String WARPGROUP_FENCE_FRAG = "warpgroup_fence_frag";
    /** megamoe/detail/ptx.cuh:400 */
    public static final String WARPGROUP_FENCE_OPERAND = "warpgroup_fence_operand";
    /** attention/blackwell/collective/fmha_common.hpp:122 */
    public static final String WARPGROUP_REG_SET = "warpgroup_reg_set";
    /** attention/hopper.cuh:260 */
    public static final String WARPGROUP_WAIT = "warpgroup_wait";
    /** attention/fp8_paged_mqa_topk_indexer_sm103/device_legacy.cuh:1768 */
    public static final String WCH8_SLOT = "wch8_slot";
    /** attention/sparse_mla_sm120/arch/matrix_memory.cuh:76 */
    public static final String WFP8_ROW_XOR = "wfp8_row_xor";
    /** megamoe/detail/mma_sm90.cuh:21 */
    public static final String WGMMA = "wgmma";
    /** colonels/fused_moe_helpers.cuh:365 */
    public static final String WGMMA104 = "wgmma104";
    /** colonels/fused_moe_helpers.cuh:790 */
    public static final String WGMMA104_BF16 = "wgmma104_bf16";
    /** colonels/fused_moe_helpers.cuh:393 */
    public static final String WGMMA112 = "wgmma112";
    /** colonels/fused_moe_helpers.cuh:819 */
    public static final String WGMMA112_BF16 = "wgmma112_bf16";
    /** colonels/fused_moe_helpers.cuh:422 */
    public static final String WGMMA120 = "wgmma120";
    /** colonels/fused_moe_helpers.cuh:849 */
    public static final String WGMMA120_BF16 = "wgmma120_bf16";
    /** colonels/fused_moe_helpers.cuh:453 */
    public static final String WGMMA128 = "wgmma128";
    /** colonels/fused_moe_helpers.cuh:881 */
    public static final String WGMMA128_BF16 = "wgmma128_bf16";
    /** colonels/fused_moe_helpers.cuh:123 */
    public static final String WGMMA16 = "wgmma16";
    /** colonels/fused_moe_helpers.cuh:537 */
    public static final String WGMMA16_BF16 = "wgmma16_bf16";
    /** colonels/fused_moe_helpers.cuh:140 */
    public static final String WGMMA24 = "wgmma24";
    /** colonels/fused_moe_helpers.cuh:555 */
    public static final String WGMMA24_BF16 = "wgmma24_bf16";
    /** colonels/fused_moe_helpers.cuh:157 */
    public static final String WGMMA32 = "wgmma32";
    /** colonels/fused_moe_helpers.cuh:573 */
    public static final String WGMMA32_BF16 = "wgmma32_bf16";
    /** colonels/fused_moe_helpers.cuh:176 */
    public static final String WGMMA40 = "wgmma40";
    /** colonels/fused_moe_helpers.cuh:593 */
    public static final String WGMMA40_BF16 = "wgmma40_bf16";
    /** colonels/fused_moe_helpers.cuh:196 */
    public static final String WGMMA48 = "wgmma48";
    /** colonels/fused_moe_helpers.cuh:614 */
    public static final String WGMMA48_BF16 = "wgmma48_bf16";
    /** colonels/fused_moe_helpers.cuh:216 */
    public static final String WGMMA56 = "wgmma56";
    /** colonels/fused_moe_helpers.cuh:635 */
    public static final String WGMMA56_BF16 = "wgmma56_bf16";
    /** colonels/fused_moe_helpers.cuh:238 */
    public static final String WGMMA64 = "wgmma64";
    /** colonels/fused_moe_helpers.cuh:658 */
    public static final String WGMMA64_BF16 = "wgmma64_bf16";
    /** colonels/fused_moe_helpers.cuh:262 */
    public static final String WGMMA72 = "wgmma72";
    /** colonels/fused_moe_helpers.cuh:683 */
    public static final String WGMMA72_BF16 = "wgmma72_bf16";
    /** colonels/fused_moe_helpers.cuh:107 */
    public static final String WGMMA8 = "wgmma8";
    /** colonels/fused_moe_helpers.cuh:286 */
    public static final String WGMMA80 = "wgmma80";
    /** colonels/fused_moe_helpers.cuh:708 */
    public static final String WGMMA80_BF16 = "wgmma80_bf16";
    /** colonels/fused_moe_helpers.cuh:311 */
    public static final String WGMMA88 = "wgmma88";
    /** colonels/fused_moe_helpers.cuh:734 */
    public static final String WGMMA88_BF16 = "wgmma88_bf16";
    /** colonels/fused_moe_helpers.cuh:520 */
    public static final String WGMMA8_BF16 = "wgmma8_bf16";
    /** colonels/fused_moe_helpers.cuh:337 */
    public static final String WGMMA96 = "wgmma96";
    /** colonels/fused_moe_helpers.cuh:761 */
    public static final String WGMMA96_BF16 = "wgmma96_bf16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:171 */
    public static final String WGMMA_B_DESC = "wgmma_b_desc";
    /** colonels/fused_moe_helpers.cuh:913 */
    public static final String WGMMA_BF16 = "wgmma_bf16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:559 */
    public static final String WGMMA_CLUSTER_ARRIVE_RELAXED = "wgmma_cluster_arrive_relaxed";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:567 */
    public static final String WGMMA_CLUSTER_ARRIVE_RELEASE = "wgmma_cluster_arrive_release";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:563 */
    public static final String WGMMA_CLUSTER_WAIT_ACQUIRE = "wgmma_cluster_wait_acquire";
    /** gemm/fp8bs_gemm_decodem_sm90/mwg.cuh:35 */
    public static final String WGMMA_DESC = "wgmma_desc";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:186 */
    public static final String WGMMA_M64N16 = "wgmma_m64n16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:196 */
    public static final String WGMMA_M64N24 = "wgmma_m64n24";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:177 */
    public static final String WGMMA_M64N8 = "wgmma_m64n8";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:216 */
    public static final String WGMMA_SS_M64N16 = "wgmma_ss_m64n16";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:226 */
    public static final String WGMMA_SS_M64N24 = "wgmma_ss_m64n24";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:207 */
    public static final String WGMMA_SS_M64N8 = "wgmma_ss_m64n8";
    /** gemm/fp8bs_gemm_decodem_sm90/decodem.cuh:236 */
    public static final String WGMMA_WAIT_N = "wgmma_wait_n";
    /** comm/rdma_moe_alltoall/kernels/exception.cuh:27 */
    public static final String WHAT = "what";
    /** fused_moe/specialized_fused_moe_fp8_blockscale_sm120/prefill_flat.cuh:72 */
    public static final String WIDEN_FP8X16 = "widen_fp8x16";
    /** attention/mla_swa_sm90/launch.cuh:21 */
    public static final String WORKSPACE_BYTES = "workspace_bytes";
    /** comm/pcie_ipc_all_reduce.cuh:2202 */
    public static final String WORKSPACE_SIZE = "workspace_size";
    /** gemm/nvfp4_svdquant_gemm_template_sm100.h:223 */
    public static final String WORKSPACE_SIZE_FOR_TACTIC = "workspace_size_for_tactic";
    /** attention/hopper/epilogue.cuh:54 */
    public static final String WRITE_O = "write_O";
    /** attention/mla.cuh:816 */
    public static final String WRITE_EMPTY_O = "write_empty_o";
    /** attention/mla_ragged_prefill_dsr1_sm103/device.cuh:585 */
    public static final String WRITE_EMPTY_SPLIT = "write_empty_split";
    /** comm/mixed_comm_decl.cuh:219 */
    public static final String WRITE_GMEM = "write_gmem";
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/lse_writer.cuh:44 */
    public static final String WRITE_LSE = "write_lse";
    /** attention/mla_hopper.cuh:656 */
    public static final String WRITE_O_2 = "write_o";
    /** attention/persistent.cuh:71 */
    public static final String WRITE_O_ = "write_o_";
    /** attention/prefill.cuh:2499 */
    public static final String WRITE_O_REG_GMEM = "write_o_reg_gmem";
    /** attention/mla_hopper.cuh:784 */
    public static final String WRITE_O_SCALE_SMEM = "write_o_scale_smem";
    /** attention/mla_swa_sm90/device/memory.cuh:35 */
    public static final String WRITE_OUTPUT_SLICES = "write_output_slices";
    /** attention/mla_hopper.cuh:622 */
    public static final String WRITE_P_RMEM_SMEM = "write_p_rmem_smem";
    /** comm/trtllm_allreduce_fusion.cuh:52 */
    public static final String WRITE_PACKED_UE8M0_SCALE = "write_packed_ue8m0_scale";
    /** attention/hopper/epilogue.cuh:21 */
    public static final String WRITE_TILED = "write_tiled";
    /** exception.h:26 */
    public static final String WRITE_TO_STREAM = "write_to_stream";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:264 */
    public static final String WS13_OF = "ws13_of";
    /** megamoe/sm120_mxfp4_mega_moe.cuh:270 */
    public static final String WS2_OF = "ws2_of";
    /** colonels/fused_moe_bf16_up_down_acc_sm100_gmem_persistent.cuh:158 */
    public static final String X_TILE_CURSOR = "x_tile_cursor";
    /** mamba/ssu_mtp_common.cuh:54 */
    public static final String XOR_SWIZZLE = "xor_swizzle";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:144 */
    public static final String XSWZ = "xswz";
    /** fused_moe/fused_moe_w4a16_mxfp4_latent_sm90/kernels.cuh:755 */
    public static final String XSWZ4 = "xswz4";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/xv_rope_mma.cuh:51 */
    public static final String XV_ROPE_MMA = "xv_rope_mma";
    /** attention/sparse_mla_sm120/kernels/fp8_prefill/xv_rope_mma.cuh:127 */
    public static final String XV_ROPE_MMA_MG = "xv_rope_mma_mg";
    /** attention/sparse_mla_sm120/arch/common.cuh:55 */
    public static final String Y = "y";
    /** comm/pcie_ipc_reduce_scatter.cuh:132 */
    public static final String ZERO_ACCUMULATOR = "zero_accumulator";
    /** attention/mla_swa_sm90/device/memory.cuh:2 */
    public static final String ZERO_SHARED128 = "zero_shared128";
    /** megamoe/detail/common.cuh:165 */
    public static final String ZEROS_2 = "zeros";
}
