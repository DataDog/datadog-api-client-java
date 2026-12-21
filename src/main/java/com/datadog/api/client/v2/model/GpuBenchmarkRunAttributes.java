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

/**
 * Attributes of a GPU benchmark run. The endpoint, location, workload, deployment, tags and GPUs
 * are the benchmark's when the run started.
 */
@JsonPropertyOrder({
  GpuBenchmarkRunAttributes.JSON_PROPERTY_BENCHMARK_ID,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_CANCEL_REQUESTED_AT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_COST,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_CREATED_AT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_CREATED_BY,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_DEFINITION_VERSION,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_DEPLOYMENT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_DEPLOYMENT_CONFIG,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_ENDPOINT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_FINISHED_AT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_GPU,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_IMPORTED_AT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_LOCATION,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_MAX_DURATION_SECONDS,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_REASON,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_SOURCE,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_STATUS,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_SUMMARY,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_SWEEP_ID,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_TAGS,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_TARGETS,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_UPDATED_AT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_VERDICT,
  GpuBenchmarkRunAttributes.JSON_PROPERTY_WORKLOAD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkRunAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BENCHMARK_ID = "benchmark_id";
  private UUID benchmarkId;

  public static final String JSON_PROPERTY_CANCEL_REQUESTED_AT = "cancel_requested_at";
  private OffsetDateTime cancelRequestedAt;

  public static final String JSON_PROPERTY_COST = "cost";
  private GpuBenchmarkCost cost;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DEFINITION_VERSION = "definition_version";
  private Long definitionVersion;

  public static final String JSON_PROPERTY_DEPLOYMENT = "deployment";
  private GpuBenchmarkDeployment deployment;

  public static final String JSON_PROPERTY_DEPLOYMENT_CONFIG = "deployment_config";
  private GpuBenchmarkDeploymentConfig deploymentConfig;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";
  private GpuBenchmarkEndpoint endpoint;

  public static final String JSON_PROPERTY_FINISHED_AT = "finished_at";
  private OffsetDateTime finishedAt;

  public static final String JSON_PROPERTY_GPU = "gpu";
  private GpuBenchmarkGpu gpu;

  public static final String JSON_PROPERTY_IMPORTED_AT = "imported_at";
  private OffsetDateTime importedAt;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private GpuBenchmarkLocation location;

  public static final String JSON_PROPERTY_MAX_DURATION_SECONDS = "max_duration_seconds";
  private Long maxDurationSeconds;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkRunSource source;

  public static final String JSON_PROPERTY_STATUS = "status";
  private GpuBenchmarkRunStatus status;

  public static final String JSON_PROPERTY_SUMMARY = "summary";
  private GpuBenchmarkRunSummary summary;

  public static final String JSON_PROPERTY_SWEEP_ID = "sweep_id";
  private UUID sweepId;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private GpuBenchmarkTargets targets;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_VERDICT = "verdict";
  private GpuBenchmarkRunVerdict verdict;

  public static final String JSON_PROPERTY_WORKLOAD = "workload";
  private GpuBenchmarkWorkload workload;

  public GpuBenchmarkRunAttributes() {}

  @JsonCreator
  public GpuBenchmarkRunAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_BENCHMARK_ID) UUID benchmarkId,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEFINITION_VERSION)
          Long definitionVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENDPOINT) GpuBenchmarkEndpoint endpoint,
      @JsonProperty(required = true, value = JSON_PROPERTY_LOCATION) GpuBenchmarkLocation location,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_DURATION_SECONDS)
          Long maxDurationSeconds,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) GpuBenchmarkRunStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_WORKLOAD)
          GpuBenchmarkWorkload workload) {
    this.benchmarkId = benchmarkId;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.definitionVersion = definitionVersion;
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    this.location = location;
    this.unparsed |= location.unparsed;
    this.maxDurationSeconds = maxDurationSeconds;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.updatedAt = updatedAt;
    this.workload = workload;
    this.unparsed |= workload.unparsed;
  }

  public GpuBenchmarkRunAttributes benchmarkId(UUID benchmarkId) {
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

  public GpuBenchmarkRunAttributes cancelRequestedAt(OffsetDateTime cancelRequestedAt) {
    this.cancelRequestedAt = cancelRequestedAt;
    return this;
  }

  /**
   * When a cancel of the run was requested.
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

  public GpuBenchmarkRunAttributes cost(GpuBenchmarkCost cost) {
    this.cost = cost;
    this.unparsed |= cost.unparsed;
    return this;
  }

  /**
   * Estimated cost of the GPUs serving the run, at the run's load: every GPU of the deployment as
   * the run started (or else the benchmark's declared GPUs) counts for the whole time, and input
   * tokens, CPU, networking, storage and idle time are left out. Set only when every GPU has a
   * price: the benchmark's <code>gpu.hour_price_usd</code>, a Cloud Cost Management catalog price,
   * or a list price. Computed when the run is read, so price updates apply to past runs.
   *
   * @return cost
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COST)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkCost getCost() {
    return cost;
  }

  public void setCost(GpuBenchmarkCost cost) {
    this.cost = cost;
    if (cost != null) {
      this.unparsed |= cost.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the run started.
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

  public GpuBenchmarkRunAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * UUID of the user who started the run.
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

  public GpuBenchmarkRunAttributes definitionVersion(Long definitionVersion) {
    this.definitionVersion = definitionVersion;
    return this;
  }

  /**
   * Version of the benchmark's run definition the run used.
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

  public GpuBenchmarkRunAttributes deployment(GpuBenchmarkDeployment deployment) {
    this.deployment = deployment;
    this.unparsed |= deployment.unparsed;
    return this;
  }

  /**
   * The model deployment behind the endpoint, as GPU Monitoring identifies it. Runs record it, so
   * runs of different benchmarks can be compared by deployment. Not part of the run definition.
   *
   * @return deployment
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDeployment getDeployment() {
    return deployment;
  }

  public void setDeployment(GpuBenchmarkDeployment deployment) {
    this.deployment = deployment;
    if (deployment != null) {
      this.unparsed |= deployment.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes deploymentConfig(GpuBenchmarkDeploymentConfig deploymentConfig) {
    this.deploymentConfig = deploymentConfig;
    this.unparsed |= deploymentConfig.unparsed;
    return this;
  }

  /**
   * How the run's deployment was configured, read from your Datadog data when the run started and
   * when it ended. A phase is omitted until it is captured. Only returned when getting a single
   * run.
   *
   * @return deploymentConfig
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDeploymentConfig getDeploymentConfig() {
    return deploymentConfig;
  }

  public void setDeploymentConfig(GpuBenchmarkDeploymentConfig deploymentConfig) {
    this.deploymentConfig = deploymentConfig;
    if (deploymentConfig != null) {
      this.unparsed |= deploymentConfig.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes endpoint(GpuBenchmarkEndpoint endpoint) {
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    return this;
  }

  /**
   * The OpenAI-compatible chat completions endpoint under test.
   *
   * @return endpoint
   */
  @JsonProperty(JSON_PROPERTY_ENDPOINT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkEndpoint getEndpoint() {
    return endpoint;
  }

  public void setEndpoint(GpuBenchmarkEndpoint endpoint) {
    this.endpoint = endpoint;
    if (endpoint != null) {
      this.unparsed |= endpoint.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes finishedAt(OffsetDateTime finishedAt) {
    this.finishedAt = finishedAt;
    return this;
  }

  /**
   * When the run reached a final status.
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

  public GpuBenchmarkRunAttributes gpu(GpuBenchmarkGpu gpu) {
    this.gpu = gpu;
    this.unparsed |= gpu.unparsed;
    return this;
  }

  /**
   * The GPUs behind the endpoint, as the benchmark declares them, for endpoints whose deployment
   * configuration GPU Monitoring can't read, such as a hosted API. Sweep steps count GPUs from
   * <code>count</code> when a run has no captured configuration, and runs are tagged <code>gpu_type
   * </code> with <code>type</code>. Not part of the run definition. On update, it replaces the
   * declared GPUs as a whole, and <code>{}</code> clears them.
   *
   * @return gpu
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GPU)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkGpu getGpu() {
    return gpu;
  }

  public void setGpu(GpuBenchmarkGpu gpu) {
    this.gpu = gpu;
    if (gpu != null) {
      this.unparsed |= gpu.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes importedAt(OffsetDateTime importedAt) {
    this.importedAt = importedAt;
    return this;
  }

  /**
   * When an imported run was imported. Its <code>created_at</code> and <code>finished_at</code> are
   * when it ran.
   *
   * @return importedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IMPORTED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getImportedAt() {
    return importedAt;
  }

  public void setImportedAt(OffsetDateTime importedAt) {
    this.importedAt = importedAt;
  }

  public GpuBenchmarkRunAttributes location(GpuBenchmarkLocation location) {
    this.location = location;
    this.unparsed |= location.unparsed;
    return this;
  }

  /**
   * Where runs execute. Part of the run definition.
   *
   * @return location
   */
  @JsonProperty(JSON_PROPERTY_LOCATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkLocation getLocation() {
    return location;
  }

  public void setLocation(GpuBenchmarkLocation location) {
    this.location = location;
    if (location != null) {
      this.unparsed |= location.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes maxDurationSeconds(Long maxDurationSeconds) {
    this.maxDurationSeconds = maxDurationSeconds;
    return this;
  }

  /**
   * The run is stopped if it lasts longer.
   *
   * @return maxDurationSeconds
   */
  @JsonProperty(JSON_PROPERTY_MAX_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxDurationSeconds() {
    return maxDurationSeconds;
  }

  public void setMaxDurationSeconds(Long maxDurationSeconds) {
    this.maxDurationSeconds = maxDurationSeconds;
  }

  public GpuBenchmarkRunAttributes reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Why the run failed, was invalid or timed out.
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

  public GpuBenchmarkRunAttributes source(GpuBenchmarkRunSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Who ran the run: <code>datadog</code> from Datadog's infrastructure, <code>cluster</code> in
   * your cluster through its Private Action Runner, or <code>imported</code>: run by you and
   * imported from its AIPerf summary.
   *
   * @return source
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkRunSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkRunSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public GpuBenchmarkRunAttributes status(GpuBenchmarkRunStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Status of a run. <code>queued</code>, <code>applying</code>, <code>running</code> and <code>
   * collecting</code> are in progress; <code>completed</code>, <code>cancelled</code>, <code>failed
   * </code>, <code>invalid</code> and <code>timeout</code> are final.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkRunStatus getStatus() {
    return status;
  }

  public void setStatus(GpuBenchmarkRunStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public GpuBenchmarkRunAttributes summary(GpuBenchmarkRunSummary summary) {
    this.summary = summary;
    this.unparsed |= summary.unparsed;
    return this;
  }

  /**
   * Results of a run, once recorded: latencies in milliseconds, throughput per second.
   *
   * @return summary
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUMMARY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkRunSummary getSummary() {
    return summary;
  }

  public void setSummary(GpuBenchmarkRunSummary summary) {
    this.summary = summary;
    if (summary != null) {
      this.unparsed |= summary.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes sweepId(UUID sweepId) {
    this.sweepId = sweepId;
    return this;
  }

  /**
   * ID of the sweep the run is a step of.
   *
   * @return sweepId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SWEEP_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getSweepId() {
    return sweepId;
  }

  public void setSweepId(UUID sweepId) {
    this.sweepId = sweepId;
  }

  public GpuBenchmarkRunAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public GpuBenchmarkRunAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags added to the metrics of the benchmark's runs: at most 20 <code>key:value</code> tags, of
   * at most 200 characters each, with one tag per key. Keys start with a lowercase letter, followed
   * by lowercase letters, digits, <code>_</code>, <code>-</code>, <code>.</code> or <code>/</code>.
   * Keys that runs already carry are rejected: <code>run_id</code>, <code>benchmark</code>, <code>
   * benchmark_id</code>, <code>model</code>, <code>concurrency</code>, <code>streaming</code>,
   * <code>phase</code>, <code>sweep_id</code>, <code>org_id</code>, <code>dynamo_graph_deployment
   * </code>, <code>app</code>, <code>service</code>, <code>env</code>, <code>kube_namespace</code>,
   * <code>datacenter</code>, <code>inference_source</code> and <code>gpu_type</code>. Not part of
   * the run definition. On update, they replace the stored tags as a whole, and <code>[]</code>
   * removes them.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public GpuBenchmarkRunAttributes targets(GpuBenchmarkTargets targets) {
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

  public GpuBenchmarkRunAttributes updatedAt(OffsetDateTime updatedAt) {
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

  public GpuBenchmarkRunAttributes verdict(GpuBenchmarkRunVerdict verdict) {
    this.verdict = verdict;
    this.unparsed |= verdict.unparsed;
    return this;
  }

  /**
   * The run compared with its benchmark's baseline or previous run. Only returned with a single run
   * that has results.
   *
   * @return verdict
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERDICT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkRunVerdict getVerdict() {
    return verdict;
  }

  public void setVerdict(GpuBenchmarkRunVerdict verdict) {
    this.verdict = verdict;
    if (verdict != null) {
      this.unparsed |= verdict.unparsed;
    }
  }

  public GpuBenchmarkRunAttributes workload(GpuBenchmarkWorkload workload) {
    this.workload = workload;
    this.unparsed |= workload.unparsed;
    return this;
  }

  /**
   * The traffic of a run: synthetic prompts, a scenario, or the organization's own dataset. Part of
   * the run definition. On update, it replaces the stored workload as a whole.
   *
   * @return workload
   */
  @JsonProperty(JSON_PROPERTY_WORKLOAD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkWorkload getWorkload() {
    return workload;
  }

  public void setWorkload(GpuBenchmarkWorkload workload) {
    this.workload = workload;
    if (workload != null) {
      this.unparsed |= workload.unparsed;
    }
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
   * @return GpuBenchmarkRunAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkRunAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkRunAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkRunAttributes gpuBenchmarkRunAttributes = (GpuBenchmarkRunAttributes) o;
    return Objects.equals(this.benchmarkId, gpuBenchmarkRunAttributes.benchmarkId)
        && Objects.equals(this.cancelRequestedAt, gpuBenchmarkRunAttributes.cancelRequestedAt)
        && Objects.equals(this.cost, gpuBenchmarkRunAttributes.cost)
        && Objects.equals(this.createdAt, gpuBenchmarkRunAttributes.createdAt)
        && Objects.equals(this.createdBy, gpuBenchmarkRunAttributes.createdBy)
        && Objects.equals(this.definitionVersion, gpuBenchmarkRunAttributes.definitionVersion)
        && Objects.equals(this.deployment, gpuBenchmarkRunAttributes.deployment)
        && Objects.equals(this.deploymentConfig, gpuBenchmarkRunAttributes.deploymentConfig)
        && Objects.equals(this.endpoint, gpuBenchmarkRunAttributes.endpoint)
        && Objects.equals(this.finishedAt, gpuBenchmarkRunAttributes.finishedAt)
        && Objects.equals(this.gpu, gpuBenchmarkRunAttributes.gpu)
        && Objects.equals(this.importedAt, gpuBenchmarkRunAttributes.importedAt)
        && Objects.equals(this.location, gpuBenchmarkRunAttributes.location)
        && Objects.equals(this.maxDurationSeconds, gpuBenchmarkRunAttributes.maxDurationSeconds)
        && Objects.equals(this.reason, gpuBenchmarkRunAttributes.reason)
        && Objects.equals(this.source, gpuBenchmarkRunAttributes.source)
        && Objects.equals(this.status, gpuBenchmarkRunAttributes.status)
        && Objects.equals(this.summary, gpuBenchmarkRunAttributes.summary)
        && Objects.equals(this.sweepId, gpuBenchmarkRunAttributes.sweepId)
        && Objects.equals(this.tags, gpuBenchmarkRunAttributes.tags)
        && Objects.equals(this.targets, gpuBenchmarkRunAttributes.targets)
        && Objects.equals(this.updatedAt, gpuBenchmarkRunAttributes.updatedAt)
        && Objects.equals(this.verdict, gpuBenchmarkRunAttributes.verdict)
        && Objects.equals(this.workload, gpuBenchmarkRunAttributes.workload)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkRunAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        benchmarkId,
        cancelRequestedAt,
        cost,
        createdAt,
        createdBy,
        definitionVersion,
        deployment,
        deploymentConfig,
        endpoint,
        finishedAt,
        gpu,
        importedAt,
        location,
        maxDurationSeconds,
        reason,
        source,
        status,
        summary,
        sweepId,
        tags,
        targets,
        updatedAt,
        verdict,
        workload,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkRunAttributes {\n");
    sb.append("    benchmarkId: ").append(toIndentedString(benchmarkId)).append("\n");
    sb.append("    cancelRequestedAt: ").append(toIndentedString(cancelRequestedAt)).append("\n");
    sb.append("    cost: ").append(toIndentedString(cost)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    definitionVersion: ").append(toIndentedString(definitionVersion)).append("\n");
    sb.append("    deployment: ").append(toIndentedString(deployment)).append("\n");
    sb.append("    deploymentConfig: ").append(toIndentedString(deploymentConfig)).append("\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    finishedAt: ").append(toIndentedString(finishedAt)).append("\n");
    sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
    sb.append("    importedAt: ").append(toIndentedString(importedAt)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    maxDurationSeconds: ").append(toIndentedString(maxDurationSeconds)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    summary: ").append(toIndentedString(summary)).append("\n");
    sb.append("    sweepId: ").append(toIndentedString(sweepId)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    verdict: ").append(toIndentedString(verdict)).append("\n");
    sb.append("    workload: ").append(toIndentedString(workload)).append("\n");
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
