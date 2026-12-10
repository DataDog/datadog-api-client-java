/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** The deployment's workers of one role. A field is omitted when no source reported it. */
@JsonPropertyOrder({
  GpuBenchmarkConfigGroup.JSON_PROPERTY_BLOCK_SIZE,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_DATA_PARALLEL,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_EXPERT_PARALLEL,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_GPU_MEMORY_UTILIZATION,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_GPU_MODEL,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_GPUS_PER_REPLICA,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_IMAGE,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_INSTANCE_TYPE,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_KV_CACHE_DTYPE,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_KV_CACHE_SIZE_TOKENS,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_KV_OFFLOADING,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_MAX_BATCHED_TOKENS,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_MAX_MODEL_LEN,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_MAX_NUM_SEQS,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_PIPELINE_PARALLEL,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_PREFIX_CACHING,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_QUANTIZATION,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_REPLICAS,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_ROLE,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_SETTINGS,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_SPECULATIVE_DECODING,
  GpuBenchmarkConfigGroup.JSON_PROPERTY_TENSOR_PARALLEL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkConfigGroup {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BLOCK_SIZE = "block_size";
  private Integer blockSize;

  public static final String JSON_PROPERTY_DATA_PARALLEL = "data_parallel";
  private Integer dataParallel;

  public static final String JSON_PROPERTY_EXPERT_PARALLEL = "expert_parallel";
  private Integer expertParallel;

  public static final String JSON_PROPERTY_GPU_MEMORY_UTILIZATION = "gpu_memory_utilization";
  private Double gpuMemoryUtilization;

  public static final String JSON_PROPERTY_GPU_MODEL = "gpu_model";
  private String gpuModel;

  public static final String JSON_PROPERTY_GPUS_PER_REPLICA = "gpus_per_replica";
  private Integer gpusPerReplica;

  public static final String JSON_PROPERTY_IMAGE = "image";
  private String image;

  public static final String JSON_PROPERTY_INSTANCE_TYPE = "instance_type";
  private String instanceType;

  public static final String JSON_PROPERTY_KV_CACHE_DTYPE = "kv_cache_dtype";
  private String kvCacheDtype;

  public static final String JSON_PROPERTY_KV_CACHE_SIZE_TOKENS = "kv_cache_size_tokens";
  private Long kvCacheSizeTokens;

  public static final String JSON_PROPERTY_KV_OFFLOADING = "kv_offloading";
  private String kvOffloading;

  public static final String JSON_PROPERTY_MAX_BATCHED_TOKENS = "max_batched_tokens";
  private Integer maxBatchedTokens;

  public static final String JSON_PROPERTY_MAX_MODEL_LEN = "max_model_len";
  private Integer maxModelLen;

  public static final String JSON_PROPERTY_MAX_NUM_SEQS = "max_num_seqs";
  private Integer maxNumSeqs;

  public static final String JSON_PROPERTY_PIPELINE_PARALLEL = "pipeline_parallel";
  private Integer pipelineParallel;

  public static final String JSON_PROPERTY_PREFIX_CACHING = "prefix_caching";
  private Boolean prefixCaching;

  public static final String JSON_PROPERTY_QUANTIZATION = "quantization";
  private String quantization;

  public static final String JSON_PROPERTY_REPLICAS = "replicas";
  private Integer replicas;

  public static final String JSON_PROPERTY_ROLE = "role";
  private GpuBenchmarkConfigGroupRole role;

  public static final String JSON_PROPERTY_SETTINGS = "settings";
  private List<GpuBenchmarkConfigSetting> settings = new ArrayList<>();

  public static final String JSON_PROPERTY_SPECULATIVE_DECODING = "speculative_decoding";
  private String speculativeDecoding;

  public static final String JSON_PROPERTY_TENSOR_PARALLEL = "tensor_parallel";
  private Integer tensorParallel;

  public GpuBenchmarkConfigGroup() {}

  @JsonCreator
  public GpuBenchmarkConfigGroup(
      @JsonProperty(required = true, value = JSON_PROPERTY_ROLE) GpuBenchmarkConfigGroupRole role,
      @JsonProperty(required = true, value = JSON_PROPERTY_SETTINGS)
          List<GpuBenchmarkConfigSetting> settings) {
    this.role = role;
    this.unparsed |= !role.isValid();
    this.settings = settings;
    for (GpuBenchmarkConfigSetting item : settings) {
      this.unparsed |= item.unparsed;
    }
  }

  public GpuBenchmarkConfigGroup blockSize(Integer blockSize) {
    this.blockSize = blockSize;
    return this;
  }

  /**
   * KV cache block size, in tokens. maximum: 2147483647
   *
   * @return blockSize
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BLOCK_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getBlockSize() {
    return blockSize;
  }

  public void setBlockSize(Integer blockSize) {
    this.blockSize = blockSize;
  }

  public GpuBenchmarkConfigGroup dataParallel(Integer dataParallel) {
    this.dataParallel = dataParallel;
    return this;
  }

  /**
   * Data parallel size. maximum: 2147483647
   *
   * @return dataParallel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATA_PARALLEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getDataParallel() {
    return dataParallel;
  }

  public void setDataParallel(Integer dataParallel) {
    this.dataParallel = dataParallel;
  }

  public GpuBenchmarkConfigGroup expertParallel(Integer expertParallel) {
    this.expertParallel = expertParallel;
    return this;
  }

  /**
   * Expert parallel size. maximum: 2147483647
   *
   * @return expertParallel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPERT_PARALLEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getExpertParallel() {
    return expertParallel;
  }

  public void setExpertParallel(Integer expertParallel) {
    this.expertParallel = expertParallel;
  }

  public GpuBenchmarkConfigGroup gpuMemoryUtilization(Double gpuMemoryUtilization) {
    this.gpuMemoryUtilization = gpuMemoryUtilization;
    return this;
  }

  /**
   * Share of GPU memory the engine may use, from 0 to 1.
   *
   * @return gpuMemoryUtilization
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GPU_MEMORY_UTILIZATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getGpuMemoryUtilization() {
    return gpuMemoryUtilization;
  }

  public void setGpuMemoryUtilization(Double gpuMemoryUtilization) {
    this.gpuMemoryUtilization = gpuMemoryUtilization;
  }

  public GpuBenchmarkConfigGroup gpuModel(String gpuModel) {
    this.gpuModel = gpuModel;
    return this;
  }

  /**
   * GPU model.
   *
   * @return gpuModel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GPU_MODEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getGpuModel() {
    return gpuModel;
  }

  public void setGpuModel(String gpuModel) {
    this.gpuModel = gpuModel;
  }

  public GpuBenchmarkConfigGroup gpusPerReplica(Integer gpusPerReplica) {
    this.gpusPerReplica = gpusPerReplica;
    return this;
  }

  /**
   * GPUs per replica. maximum: 2147483647
   *
   * @return gpusPerReplica
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GPUS_PER_REPLICA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getGpusPerReplica() {
    return gpusPerReplica;
  }

  public void setGpusPerReplica(Integer gpusPerReplica) {
    this.gpusPerReplica = gpusPerReplica;
  }

  public GpuBenchmarkConfigGroup image(String image) {
    this.image = image;
    return this;
  }

  /**
   * Container image of the engine.
   *
   * @return image
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IMAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getImage() {
    return image;
  }

  public void setImage(String image) {
    this.image = image;
  }

  public GpuBenchmarkConfigGroup instanceType(String instanceType) {
    this.instanceType = instanceType;
    return this;
  }

  /**
   * Cloud instance type.
   *
   * @return instanceType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INSTANCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getInstanceType() {
    return instanceType;
  }

  public void setInstanceType(String instanceType) {
    this.instanceType = instanceType;
  }

  public GpuBenchmarkConfigGroup kvCacheDtype(String kvCacheDtype) {
    this.kvCacheDtype = kvCacheDtype;
    return this;
  }

  /**
   * Data type of the KV cache.
   *
   * @return kvCacheDtype
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KV_CACHE_DTYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKvCacheDtype() {
    return kvCacheDtype;
  }

  public void setKvCacheDtype(String kvCacheDtype) {
    this.kvCacheDtype = kvCacheDtype;
  }

  public GpuBenchmarkConfigGroup kvCacheSizeTokens(Long kvCacheSizeTokens) {
    this.kvCacheSizeTokens = kvCacheSizeTokens;
    return this;
  }

  /**
   * KV cache capacity, in tokens.
   *
   * @return kvCacheSizeTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KV_CACHE_SIZE_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getKvCacheSizeTokens() {
    return kvCacheSizeTokens;
  }

  public void setKvCacheSizeTokens(Long kvCacheSizeTokens) {
    this.kvCacheSizeTokens = kvCacheSizeTokens;
  }

  public GpuBenchmarkConfigGroup kvOffloading(String kvOffloading) {
    this.kvOffloading = kvOffloading;
    return this;
  }

  /**
   * KV cache offloading.
   *
   * @return kvOffloading
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KV_OFFLOADING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKvOffloading() {
    return kvOffloading;
  }

  public void setKvOffloading(String kvOffloading) {
    this.kvOffloading = kvOffloading;
  }

  public GpuBenchmarkConfigGroup maxBatchedTokens(Integer maxBatchedTokens) {
    this.maxBatchedTokens = maxBatchedTokens;
    return this;
  }

  /**
   * Maximum number of tokens per batch. maximum: 2147483647
   *
   * @return maxBatchedTokens
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_BATCHED_TOKENS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getMaxBatchedTokens() {
    return maxBatchedTokens;
  }

  public void setMaxBatchedTokens(Integer maxBatchedTokens) {
    this.maxBatchedTokens = maxBatchedTokens;
  }

  public GpuBenchmarkConfigGroup maxModelLen(Integer maxModelLen) {
    this.maxModelLen = maxModelLen;
    return this;
  }

  /**
   * Maximum model context length, in tokens. maximum: 2147483647
   *
   * @return maxModelLen
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_MODEL_LEN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getMaxModelLen() {
    return maxModelLen;
  }

  public void setMaxModelLen(Integer maxModelLen) {
    this.maxModelLen = maxModelLen;
  }

  public GpuBenchmarkConfigGroup maxNumSeqs(Integer maxNumSeqs) {
    this.maxNumSeqs = maxNumSeqs;
    return this;
  }

  /**
   * Maximum number of sequences per batch. maximum: 2147483647
   *
   * @return maxNumSeqs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_NUM_SEQS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getMaxNumSeqs() {
    return maxNumSeqs;
  }

  public void setMaxNumSeqs(Integer maxNumSeqs) {
    this.maxNumSeqs = maxNumSeqs;
  }

  public GpuBenchmarkConfigGroup pipelineParallel(Integer pipelineParallel) {
    this.pipelineParallel = pipelineParallel;
    return this;
  }

  /**
   * Pipeline parallel size. maximum: 2147483647
   *
   * @return pipelineParallel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PIPELINE_PARALLEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getPipelineParallel() {
    return pipelineParallel;
  }

  public void setPipelineParallel(Integer pipelineParallel) {
    this.pipelineParallel = pipelineParallel;
  }

  public GpuBenchmarkConfigGroup prefixCaching(Boolean prefixCaching) {
    this.prefixCaching = prefixCaching;
    return this;
  }

  /**
   * Whether prefix caching is on.
   *
   * @return prefixCaching
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PREFIX_CACHING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPrefixCaching() {
    return prefixCaching;
  }

  public void setPrefixCaching(Boolean prefixCaching) {
    this.prefixCaching = prefixCaching;
  }

  public GpuBenchmarkConfigGroup quantization(String quantization) {
    this.quantization = quantization;
    return this;
  }

  /**
   * Quantization of the weights.
   *
   * @return quantization
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUANTIZATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuantization() {
    return quantization;
  }

  public void setQuantization(String quantization) {
    this.quantization = quantization;
  }

  public GpuBenchmarkConfigGroup replicas(Integer replicas) {
    this.replicas = replicas;
    return this;
  }

  /**
   * Number of replicas. maximum: 2147483647
   *
   * @return replicas
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REPLICAS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getReplicas() {
    return replicas;
  }

  public void setReplicas(Integer replicas) {
    this.replicas = replicas;
  }

  public GpuBenchmarkConfigGroup role(GpuBenchmarkConfigGroupRole role) {
    this.role = role;
    this.unparsed |= !role.isValid();
    return this;
  }

  /**
   * Role of a group of workers of the deployment.
   *
   * @return role
   */
  @JsonProperty(JSON_PROPERTY_ROLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkConfigGroupRole getRole() {
    return role;
  }

  public void setRole(GpuBenchmarkConfigGroupRole role) {
    if (!role.isValid()) {
      this.unparsed = true;
    }
    this.role = role;
  }

  public GpuBenchmarkConfigGroup settings(List<GpuBenchmarkConfigSetting> settings) {
    this.settings = settings;
    for (GpuBenchmarkConfigSetting item : settings) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkConfigGroup addSettingsItem(GpuBenchmarkConfigSetting settingsItem) {
    this.settings.add(settingsItem);
    this.unparsed |= settingsItem.unparsed;
    return this;
  }

  /**
   * Other settings of the engine.
   *
   * @return settings
   */
  @JsonProperty(JSON_PROPERTY_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkConfigSetting> getSettings() {
    return settings;
  }

  public void setSettings(List<GpuBenchmarkConfigSetting> settings) {
    this.settings = settings;
    if (settings != null) {
      for (GpuBenchmarkConfigSetting item : settings) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkConfigGroup speculativeDecoding(String speculativeDecoding) {
    this.speculativeDecoding = speculativeDecoding;
    return this;
  }

  /**
   * Speculative decoding method.
   *
   * @return speculativeDecoding
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPECULATIVE_DECODING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSpeculativeDecoding() {
    return speculativeDecoding;
  }

  public void setSpeculativeDecoding(String speculativeDecoding) {
    this.speculativeDecoding = speculativeDecoding;
  }

  public GpuBenchmarkConfigGroup tensorParallel(Integer tensorParallel) {
    this.tensorParallel = tensorParallel;
    return this;
  }

  /**
   * Tensor parallel size. maximum: 2147483647
   *
   * @return tensorParallel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TENSOR_PARALLEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getTensorParallel() {
    return tensorParallel;
  }

  public void setTensorParallel(Integer tensorParallel) {
    this.tensorParallel = tensorParallel;
  }

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value. If the property
   * does not already exist, create it otherwise replace it.
   *
   * @param key The arbitrary key to set
   * @param value The associated value
   * @return GpuBenchmarkConfigGroup
   */
  @JsonAnySetter
  public GpuBenchmarkConfigGroup putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
      this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return The additional properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key The arbitrary key to get
   * @return The specific additional property for the given key
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
      return null;
    }
    return this.additionalProperties.get(key);
  }

  /** Return true if this GpuBenchmarkConfigGroup object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkConfigGroup gpuBenchmarkConfigGroup = (GpuBenchmarkConfigGroup) o;
    return Objects.equals(this.blockSize, gpuBenchmarkConfigGroup.blockSize)
        && Objects.equals(this.dataParallel, gpuBenchmarkConfigGroup.dataParallel)
        && Objects.equals(this.expertParallel, gpuBenchmarkConfigGroup.expertParallel)
        && Objects.equals(this.gpuMemoryUtilization, gpuBenchmarkConfigGroup.gpuMemoryUtilization)
        && Objects.equals(this.gpuModel, gpuBenchmarkConfigGroup.gpuModel)
        && Objects.equals(this.gpusPerReplica, gpuBenchmarkConfigGroup.gpusPerReplica)
        && Objects.equals(this.image, gpuBenchmarkConfigGroup.image)
        && Objects.equals(this.instanceType, gpuBenchmarkConfigGroup.instanceType)
        && Objects.equals(this.kvCacheDtype, gpuBenchmarkConfigGroup.kvCacheDtype)
        && Objects.equals(this.kvCacheSizeTokens, gpuBenchmarkConfigGroup.kvCacheSizeTokens)
        && Objects.equals(this.kvOffloading, gpuBenchmarkConfigGroup.kvOffloading)
        && Objects.equals(this.maxBatchedTokens, gpuBenchmarkConfigGroup.maxBatchedTokens)
        && Objects.equals(this.maxModelLen, gpuBenchmarkConfigGroup.maxModelLen)
        && Objects.equals(this.maxNumSeqs, gpuBenchmarkConfigGroup.maxNumSeqs)
        && Objects.equals(this.pipelineParallel, gpuBenchmarkConfigGroup.pipelineParallel)
        && Objects.equals(this.prefixCaching, gpuBenchmarkConfigGroup.prefixCaching)
        && Objects.equals(this.quantization, gpuBenchmarkConfigGroup.quantization)
        && Objects.equals(this.replicas, gpuBenchmarkConfigGroup.replicas)
        && Objects.equals(this.role, gpuBenchmarkConfigGroup.role)
        && Objects.equals(this.settings, gpuBenchmarkConfigGroup.settings)
        && Objects.equals(this.speculativeDecoding, gpuBenchmarkConfigGroup.speculativeDecoding)
        && Objects.equals(this.tensorParallel, gpuBenchmarkConfigGroup.tensorParallel)
        && Objects.equals(this.additionalProperties, gpuBenchmarkConfigGroup.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        blockSize,
        dataParallel,
        expertParallel,
        gpuMemoryUtilization,
        gpuModel,
        gpusPerReplica,
        image,
        instanceType,
        kvCacheDtype,
        kvCacheSizeTokens,
        kvOffloading,
        maxBatchedTokens,
        maxModelLen,
        maxNumSeqs,
        pipelineParallel,
        prefixCaching,
        quantization,
        replicas,
        role,
        settings,
        speculativeDecoding,
        tensorParallel,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkConfigGroup {\n");
    sb.append("    blockSize: ").append(toIndentedString(blockSize)).append("\n");
    sb.append("    dataParallel: ").append(toIndentedString(dataParallel)).append("\n");
    sb.append("    expertParallel: ").append(toIndentedString(expertParallel)).append("\n");
    sb.append("    gpuMemoryUtilization: ")
        .append(toIndentedString(gpuMemoryUtilization))
        .append("\n");
    sb.append("    gpuModel: ").append(toIndentedString(gpuModel)).append("\n");
    sb.append("    gpusPerReplica: ").append(toIndentedString(gpusPerReplica)).append("\n");
    sb.append("    image: ").append(toIndentedString(image)).append("\n");
    sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
    sb.append("    kvCacheDtype: ").append(toIndentedString(kvCacheDtype)).append("\n");
    sb.append("    kvCacheSizeTokens: ").append(toIndentedString(kvCacheSizeTokens)).append("\n");
    sb.append("    kvOffloading: ").append(toIndentedString(kvOffloading)).append("\n");
    sb.append("    maxBatchedTokens: ").append(toIndentedString(maxBatchedTokens)).append("\n");
    sb.append("    maxModelLen: ").append(toIndentedString(maxModelLen)).append("\n");
    sb.append("    maxNumSeqs: ").append(toIndentedString(maxNumSeqs)).append("\n");
    sb.append("    pipelineParallel: ").append(toIndentedString(pipelineParallel)).append("\n");
    sb.append("    prefixCaching: ").append(toIndentedString(prefixCaching)).append("\n");
    sb.append("    quantization: ").append(toIndentedString(quantization)).append("\n");
    sb.append("    replicas: ").append(toIndentedString(replicas)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    settings: ").append(toIndentedString(settings)).append("\n");
    sb.append("    speculativeDecoding: ")
        .append(toIndentedString(speculativeDecoding))
        .append("\n");
    sb.append("    tensorParallel: ").append(toIndentedString(tensorParallel)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
        .append("\n");
    sb.append('}');
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
