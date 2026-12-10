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

/** Attributes of a GPU benchmark. */
@JsonPropertyOrder({
  GpuBenchmarkAttributes.JSON_PROPERTY_BASELINE_RUN_ID,
  GpuBenchmarkAttributes.JSON_PROPERTY_CREATED_AT,
  GpuBenchmarkAttributes.JSON_PROPERTY_CREATED_BY,
  GpuBenchmarkAttributes.JSON_PROPERTY_DEFINITION_VERSION,
  GpuBenchmarkAttributes.JSON_PROPERTY_DEPLOYMENT,
  GpuBenchmarkAttributes.JSON_PROPERTY_ENDPOINT,
  GpuBenchmarkAttributes.JSON_PROPERTY_GPU,
  GpuBenchmarkAttributes.JSON_PROPERTY_LOCATION,
  GpuBenchmarkAttributes.JSON_PROPERTY_MAX_DURATION_SECONDS,
  GpuBenchmarkAttributes.JSON_PROPERTY_NAME,
  GpuBenchmarkAttributes.JSON_PROPERTY_SCHEDULE,
  GpuBenchmarkAttributes.JSON_PROPERTY_TAGS,
  GpuBenchmarkAttributes.JSON_PROPERTY_TARGETS,
  GpuBenchmarkAttributes.JSON_PROPERTY_UPDATED_AT,
  GpuBenchmarkAttributes.JSON_PROPERTY_WORKLOAD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BASELINE_RUN_ID = "baseline_run_id";
  private UUID baselineRunId;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DEFINITION_VERSION = "definition_version";
  private Long definitionVersion;

  public static final String JSON_PROPERTY_DEPLOYMENT = "deployment";
  private GpuBenchmarkDeployment deployment;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";
  private GpuBenchmarkEndpoint endpoint;

  public static final String JSON_PROPERTY_GPU = "gpu";
  private GpuBenchmarkGpu gpu;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private GpuBenchmarkLocation location;

  public static final String JSON_PROPERTY_MAX_DURATION_SECONDS = "max_duration_seconds";
  private Long maxDurationSeconds;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCHEDULE = "schedule";
  private GpuBenchmarkSchedule schedule;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private GpuBenchmarkTargets targets;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_WORKLOAD = "workload";
  private GpuBenchmarkWorkload workload;

  public GpuBenchmarkAttributes() {}

  @JsonCreator
  public GpuBenchmarkAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEFINITION_VERSION)
          Long definitionVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENDPOINT) GpuBenchmarkEndpoint endpoint,
      @JsonProperty(required = true, value = JSON_PROPERTY_LOCATION) GpuBenchmarkLocation location,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_DURATION_SECONDS)
          Long maxDurationSeconds,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_WORKLOAD)
          GpuBenchmarkWorkload workload) {
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.definitionVersion = definitionVersion;
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    this.location = location;
    this.unparsed |= location.unparsed;
    this.maxDurationSeconds = maxDurationSeconds;
    this.name = name;
    this.updatedAt = updatedAt;
    this.workload = workload;
    this.unparsed |= workload.unparsed;
  }

  public GpuBenchmarkAttributes baselineRunId(UUID baselineRunId) {
    this.baselineRunId = baselineRunId;
    return this;
  }

  /**
   * The run this benchmark's runs are compared with by default: a completed run of the
   * organization, possibly of another benchmark. Not part of the run definition.
   *
   * @return baselineRunId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BASELINE_RUN_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getBaselineRunId() {
    return baselineRunId;
  }

  public void setBaselineRunId(UUID baselineRunId) {
    this.baselineRunId = baselineRunId;
  }

  public GpuBenchmarkAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation time.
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

  public GpuBenchmarkAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * UUID of the user who created the benchmark.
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

  public GpuBenchmarkAttributes definitionVersion(Long definitionVersion) {
    this.definitionVersion = definitionVersion;
    return this;
  }

  /**
   * Version of the run definition: the endpoint, the location and the workload. It increments when
   * one of them changes.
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

  public GpuBenchmarkAttributes deployment(GpuBenchmarkDeployment deployment) {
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

  public GpuBenchmarkAttributes endpoint(GpuBenchmarkEndpoint endpoint) {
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

  public GpuBenchmarkAttributes gpu(GpuBenchmarkGpu gpu) {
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

  public GpuBenchmarkAttributes location(GpuBenchmarkLocation location) {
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

  public GpuBenchmarkAttributes maxDurationSeconds(Long maxDurationSeconds) {
    this.maxDurationSeconds = maxDurationSeconds;
    return this;
  }

  /**
   * A run that lasts longer is stopped. Not part of the run definition.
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

  public GpuBenchmarkAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the benchmark.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public GpuBenchmarkAttributes schedule(GpuBenchmarkSchedule schedule) {
    this.schedule = schedule;
    this.unparsed |= schedule.unparsed;
    return this;
  }

  /**
   * Starts a run of the benchmark on a cron, evaluated in UTC, at most once an hour. Runs start
   * within a few minutes of each firing, as the user who last set the schedule, and a firing is
   * skipped while the benchmark already has an active run or sweep. Not part of the run definition.
   *
   * @return schedule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCHEDULE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkSchedule getSchedule() {
    return schedule;
  }

  public void setSchedule(GpuBenchmarkSchedule schedule) {
    this.schedule = schedule;
    if (schedule != null) {
      this.unparsed |= schedule.unparsed;
    }
  }

  public GpuBenchmarkAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public GpuBenchmarkAttributes addTagsItem(String tagsItem) {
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

  public GpuBenchmarkAttributes targets(GpuBenchmarkTargets targets) {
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

  public GpuBenchmarkAttributes updatedAt(OffsetDateTime updatedAt) {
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

  public GpuBenchmarkAttributes workload(GpuBenchmarkWorkload workload) {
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
   * @return GpuBenchmarkAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkAttributes gpuBenchmarkAttributes = (GpuBenchmarkAttributes) o;
    return Objects.equals(this.baselineRunId, gpuBenchmarkAttributes.baselineRunId)
        && Objects.equals(this.createdAt, gpuBenchmarkAttributes.createdAt)
        && Objects.equals(this.createdBy, gpuBenchmarkAttributes.createdBy)
        && Objects.equals(this.definitionVersion, gpuBenchmarkAttributes.definitionVersion)
        && Objects.equals(this.deployment, gpuBenchmarkAttributes.deployment)
        && Objects.equals(this.endpoint, gpuBenchmarkAttributes.endpoint)
        && Objects.equals(this.gpu, gpuBenchmarkAttributes.gpu)
        && Objects.equals(this.location, gpuBenchmarkAttributes.location)
        && Objects.equals(this.maxDurationSeconds, gpuBenchmarkAttributes.maxDurationSeconds)
        && Objects.equals(this.name, gpuBenchmarkAttributes.name)
        && Objects.equals(this.schedule, gpuBenchmarkAttributes.schedule)
        && Objects.equals(this.tags, gpuBenchmarkAttributes.tags)
        && Objects.equals(this.targets, gpuBenchmarkAttributes.targets)
        && Objects.equals(this.updatedAt, gpuBenchmarkAttributes.updatedAt)
        && Objects.equals(this.workload, gpuBenchmarkAttributes.workload)
        && Objects.equals(this.additionalProperties, gpuBenchmarkAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        baselineRunId,
        createdAt,
        createdBy,
        definitionVersion,
        deployment,
        endpoint,
        gpu,
        location,
        maxDurationSeconds,
        name,
        schedule,
        tags,
        targets,
        updatedAt,
        workload,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkAttributes {\n");
    sb.append("    baselineRunId: ").append(toIndentedString(baselineRunId)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    definitionVersion: ").append(toIndentedString(definitionVersion)).append("\n");
    sb.append("    deployment: ").append(toIndentedString(deployment)).append("\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    maxDurationSeconds: ").append(toIndentedString(maxDurationSeconds)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
