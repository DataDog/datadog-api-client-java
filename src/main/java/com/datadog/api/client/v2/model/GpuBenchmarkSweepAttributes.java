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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Attributes of a load sweep. The targets are the benchmark's when the sweep started. */
@JsonPropertyOrder({
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_BENCHMARK_ID,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_CANCEL_REQUESTED_AT,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_CONCURRENCY_LEVELS,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_CREATED_AT,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_CREATED_BY,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_DEFINITION_VERSION,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_FINISHED_AT,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_GOODPUT_THRESHOLD,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_KIND,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_MAX_CONCURRENCY,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_MIN_CONCURRENCY,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_REASON,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_RESULT,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_STATUS,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_STEPS,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_TARGETS,
  GpuBenchmarkSweepAttributes.JSON_PROPERTY_UPDATED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSweepAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BENCHMARK_ID = "benchmark_id";
  private UUID benchmarkId;

  public static final String JSON_PROPERTY_CANCEL_REQUESTED_AT = "cancel_requested_at";
  private OffsetDateTime cancelRequestedAt;

  public static final String JSON_PROPERTY_CONCURRENCY_LEVELS = "concurrency_levels";
  private List<Long> concurrencyLevels = null;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DEFINITION_VERSION = "definition_version";
  private Long definitionVersion;

  public static final String JSON_PROPERTY_FINISHED_AT = "finished_at";
  private OffsetDateTime finishedAt;

  public static final String JSON_PROPERTY_GOODPUT_THRESHOLD = "goodput_threshold";
  private Double goodputThreshold;

  public static final String JSON_PROPERTY_KIND = "kind";
  private GpuBenchmarkSweepKind kind;

  public static final String JSON_PROPERTY_MAX_CONCURRENCY = "max_concurrency";
  private Long maxConcurrency;

  public static final String JSON_PROPERTY_MIN_CONCURRENCY = "min_concurrency";
  private Long minConcurrency;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_RESULT = "result";
  private GpuBenchmarkSweepResult result;

  public static final String JSON_PROPERTY_STATUS = "status";
  private GpuBenchmarkSweepStatus status;

  public static final String JSON_PROPERTY_STEPS = "steps";
  private List<GpuBenchmarkSweepStep> steps = null;

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private GpuBenchmarkTargets targets;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public GpuBenchmarkSweepAttributes() {}

  @JsonCreator
  public GpuBenchmarkSweepAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_BENCHMARK_ID) UUID benchmarkId,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEFINITION_VERSION)
          Long definitionVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_GOODPUT_THRESHOLD)
          Double goodputThreshold,
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) GpuBenchmarkSweepKind kind,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) GpuBenchmarkSweepStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt) {
    this.benchmarkId = benchmarkId;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.definitionVersion = definitionVersion;
    this.goodputThreshold = goodputThreshold;
    this.kind = kind;
    this.unparsed |= !kind.isValid();
    this.status = status;
    this.unparsed |= !status.isValid();
    this.updatedAt = updatedAt;
  }

  public GpuBenchmarkSweepAttributes benchmarkId(UUID benchmarkId) {
    this.benchmarkId = benchmarkId;
    return this;
  }

  /**
   * ID of the benchmark.
   *
   * @return benchmarkId
   */
  @JsonProperty(JSON_PROPERTY_BENCHMARK_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getBenchmarkId() {
    return benchmarkId;
  }

  public void setBenchmarkId(UUID benchmarkId) {
    this.benchmarkId = benchmarkId;
  }

  public GpuBenchmarkSweepAttributes cancelRequestedAt(OffsetDateTime cancelRequestedAt) {
    this.cancelRequestedAt = cancelRequestedAt;
    return this;
  }

  /**
   * When a cancel of the sweep was requested.
   *
   * @return cancelRequestedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CANCEL_REQUESTED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCancelRequestedAt() {
    return cancelRequestedAt;
  }

  public void setCancelRequestedAt(OffsetDateTime cancelRequestedAt) {
    this.cancelRequestedAt = cancelRequestedAt;
  }

  public GpuBenchmarkSweepAttributes concurrencyLevels(List<Long> concurrencyLevels) {
    this.concurrencyLevels = concurrencyLevels;
    return this;
  }

  public GpuBenchmarkSweepAttributes addConcurrencyLevelsItem(Long concurrencyLevelsItem) {
    if (this.concurrencyLevels == null) {
      this.concurrencyLevels = new ArrayList<>();
    }
    this.concurrencyLevels.add(concurrencyLevelsItem);
    return this;
  }

  /**
   * Concurrency levels, ascending and without repeats.
   *
   * @return concurrencyLevels
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONCURRENCY_LEVELS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getConcurrencyLevels() {
    return concurrencyLevels;
  }

  public void setConcurrencyLevels(List<Long> concurrencyLevels) {
    this.concurrencyLevels = concurrencyLevels;
  }

  public GpuBenchmarkSweepAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the sweep started.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public GpuBenchmarkSweepAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * UUID of the user who started the sweep.
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public GpuBenchmarkSweepAttributes definitionVersion(Long definitionVersion) {
    this.definitionVersion = definitionVersion;
    return this;
  }

  /**
   * Version of the benchmark's run definition the sweep used.
   *
   * @return definitionVersion
   */
  @JsonProperty(JSON_PROPERTY_DEFINITION_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getDefinitionVersion() {
    return definitionVersion;
  }

  public void setDefinitionVersion(Long definitionVersion) {
    this.definitionVersion = definitionVersion;
  }

  public GpuBenchmarkSweepAttributes finishedAt(OffsetDateTime finishedAt) {
    this.finishedAt = finishedAt;
    return this;
  }

  /**
   * When the sweep reached a final status.
   *
   * @return finishedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FINISHED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getFinishedAt() {
    return finishedAt;
  }

  public void setFinishedAt(OffsetDateTime finishedAt) {
    this.finishedAt = finishedAt;
  }

  public GpuBenchmarkSweepAttributes goodputThreshold(Double goodputThreshold) {
    this.goodputThreshold = goodputThreshold;
    return this;
  }

  /**
   * Share of requests within the targets a step needs to pass.
   *
   * @return goodputThreshold
   */
  @JsonProperty(JSON_PROPERTY_GOODPUT_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getGoodputThreshold() {
    return goodputThreshold;
  }

  public void setGoodputThreshold(Double goodputThreshold) {
    this.goodputThreshold = goodputThreshold;
  }

  public GpuBenchmarkSweepAttributes kind(GpuBenchmarkSweepKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
    return this;
  }

  /**
   * Kind of sweep. <code>search</code> finds the highest concurrency whose share of requests within
   * the targets reaches <code>goodput_threshold</code>, and needs targets; <code>curve</code> runs
   * every concurrency in <code>concurrency_levels</code>.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkSweepKind getKind() {
    return kind;
  }

  public void setKind(GpuBenchmarkSweepKind kind) {
    if (!kind.isValid()) {
      this.unparsed = true;
    }
    this.kind = kind;
  }

  public GpuBenchmarkSweepAttributes maxConcurrency(Long maxConcurrency) {
    this.maxConcurrency = maxConcurrency;
    return this;
  }

  /**
   * Highest concurrency of a search.
   *
   * @return maxConcurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMaxConcurrency() {
    return maxConcurrency;
  }

  public void setMaxConcurrency(Long maxConcurrency) {
    this.maxConcurrency = maxConcurrency;
  }

  public GpuBenchmarkSweepAttributes minConcurrency(Long minConcurrency) {
    this.minConcurrency = minConcurrency;
    return this;
  }

  /**
   * Lowest concurrency of a search.
   *
   * @return minConcurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIN_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMinConcurrency() {
    return minConcurrency;
  }

  public void setMinConcurrency(Long minConcurrency) {
    this.minConcurrency = minConcurrency;
  }

  public GpuBenchmarkSweepAttributes reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Why the sweep failed.
   *
   * @return reason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public GpuBenchmarkSweepAttributes result(GpuBenchmarkSweepResult result) {
    this.result = result;
    this.unparsed |= result.unparsed;
    return this;
  }

  /**
   * The highest concurrency within the targets.
   *
   * @return result
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESULT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkSweepResult getResult() {
    return result;
  }

  public void setResult(GpuBenchmarkSweepResult result) {
    this.result = result;
    if (result != null) {
      this.unparsed |= result.unparsed;
    }
  }

  public GpuBenchmarkSweepAttributes status(GpuBenchmarkSweepStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Status of a sweep.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkSweepStatus getStatus() {
    return status;
  }

  public void setStatus(GpuBenchmarkSweepStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public GpuBenchmarkSweepAttributes steps(List<GpuBenchmarkSweepStep> steps) {
    this.steps = steps;
    if (steps != null) {
      for (GpuBenchmarkSweepStep item : steps) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public GpuBenchmarkSweepAttributes addStepsItem(GpuBenchmarkSweepStep stepsItem) {
    if (this.steps == null) {
      this.steps = new ArrayList<>();
    }
    this.steps.add(stepsItem);
    this.unparsed |= stepsItem.unparsed;
    return this;
  }

  /**
   * Steps of the sweep. Only returned when getting a single sweep.
   *
   * @return steps
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STEPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<GpuBenchmarkSweepStep> getSteps() {
    return steps;
  }

  public void setSteps(List<GpuBenchmarkSweepStep> steps) {
    this.steps = steps;
    if (steps != null) {
      for (GpuBenchmarkSweepStep item : steps) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkSweepAttributes targets(GpuBenchmarkTargets targets) {
    this.targets = targets;
    this.unparsed |= targets.unparsed;
    return this;
  }

  /**
   * Latency targets. A request within all of them counts as a good request. Zero or omitted means
   * no target.
   *
   * @return targets
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TARGETS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkTargets getTargets() {
    return targets;
  }

  public void setTargets(GpuBenchmarkTargets targets) {
    this.targets = targets;
    if (targets != null) {
      this.unparsed |= targets.unparsed;
    }
  }

  public GpuBenchmarkSweepAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Last update time.
   *
   * @return updatedAt
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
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
   * @return GpuBenchmarkSweepAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkSweepAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSweepAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSweepAttributes gpuBenchmarkSweepAttributes = (GpuBenchmarkSweepAttributes) o;
    return Objects.equals(this.benchmarkId, gpuBenchmarkSweepAttributes.benchmarkId)
        && Objects.equals(this.cancelRequestedAt, gpuBenchmarkSweepAttributes.cancelRequestedAt)
        && Objects.equals(this.concurrencyLevels, gpuBenchmarkSweepAttributes.concurrencyLevels)
        && Objects.equals(this.createdAt, gpuBenchmarkSweepAttributes.createdAt)
        && Objects.equals(this.createdBy, gpuBenchmarkSweepAttributes.createdBy)
        && Objects.equals(this.definitionVersion, gpuBenchmarkSweepAttributes.definitionVersion)
        && Objects.equals(this.finishedAt, gpuBenchmarkSweepAttributes.finishedAt)
        && Objects.equals(this.goodputThreshold, gpuBenchmarkSweepAttributes.goodputThreshold)
        && Objects.equals(this.kind, gpuBenchmarkSweepAttributes.kind)
        && Objects.equals(this.maxConcurrency, gpuBenchmarkSweepAttributes.maxConcurrency)
        && Objects.equals(this.minConcurrency, gpuBenchmarkSweepAttributes.minConcurrency)
        && Objects.equals(this.reason, gpuBenchmarkSweepAttributes.reason)
        && Objects.equals(this.result, gpuBenchmarkSweepAttributes.result)
        && Objects.equals(this.status, gpuBenchmarkSweepAttributes.status)
        && Objects.equals(this.steps, gpuBenchmarkSweepAttributes.steps)
        && Objects.equals(this.targets, gpuBenchmarkSweepAttributes.targets)
        && Objects.equals(this.updatedAt, gpuBenchmarkSweepAttributes.updatedAt)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkSweepAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        benchmarkId,
        cancelRequestedAt,
        concurrencyLevels,
        createdAt,
        createdBy,
        definitionVersion,
        finishedAt,
        goodputThreshold,
        kind,
        maxConcurrency,
        minConcurrency,
        reason,
        result,
        status,
        steps,
        targets,
        updatedAt,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSweepAttributes {\n");
    sb.append("    benchmarkId: ").append(toIndentedString(benchmarkId)).append("\n");
    sb.append("    cancelRequestedAt: ").append(toIndentedString(cancelRequestedAt)).append("\n");
    sb.append("    concurrencyLevels: ").append(toIndentedString(concurrencyLevels)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    definitionVersion: ").append(toIndentedString(definitionVersion)).append("\n");
    sb.append("    finishedAt: ").append(toIndentedString(finishedAt)).append("\n");
    sb.append("    goodputThreshold: ").append(toIndentedString(goodputThreshold)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    maxConcurrency: ").append(toIndentedString(maxConcurrency)).append("\n");
    sb.append("    minConcurrency: ").append(toIndentedString(minConcurrency)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    steps: ").append(toIndentedString(steps)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
