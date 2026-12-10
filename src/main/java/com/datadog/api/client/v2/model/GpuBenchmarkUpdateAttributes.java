/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Changes to a GPU benchmark. Omitted fields are left unchanged; <code>targets: {}</code> clears
 * the targets, <code>deployment: {}</code> removes the link to a deployment, <code>tags: []</code>
 * removes the tags and <code>gpu: {}</code> clears the declared GPUs.
 */
@JsonPropertyOrder({
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_BASELINE_RUN_ID,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_DEPLOYMENT,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_ENDPOINT,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_GPU,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_LOCATION,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_MAX_DURATION_SECONDS,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_NAME,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_SCHEDULE,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_TAGS,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_TARGETS,
  GpuBenchmarkUpdateAttributes.JSON_PROPERTY_WORKLOAD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BASELINE_RUN_ID = "baseline_run_id";
  private String baselineRunId;

  public static final String JSON_PROPERTY_DEPLOYMENT = "deployment";
  private GpuBenchmarkDeploymentUpdate deployment;

  public static final String JSON_PROPERTY_ENDPOINT = "endpoint";
  private GpuBenchmarkEndpointUpdate endpoint;

  public static final String JSON_PROPERTY_GPU = "gpu";
  private GpuBenchmarkGpu gpu;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private GpuBenchmarkLocation location;

  public static final String JSON_PROPERTY_MAX_DURATION_SECONDS = "max_duration_seconds";
  private Long maxDurationSeconds;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCHEDULE = "schedule";
  private GpuBenchmarkScheduleInput schedule;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private GpuBenchmarkTargets targets;

  public static final String JSON_PROPERTY_WORKLOAD = "workload";
  private GpuBenchmarkWorkload workload;

  public GpuBenchmarkUpdateAttributes baselineRunId(String baselineRunId) {
    this.baselineRunId = baselineRunId;
    return this;
  }

  /**
   * Pin a completed run of the organization, possibly of another benchmark, as the baseline. An
   * empty string unpins it.
   *
   * @return baselineRunId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BASELINE_RUN_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBaselineRunId() {
    return baselineRunId;
  }

  public void setBaselineRunId(String baselineRunId) {
    this.baselineRunId = baselineRunId;
  }

  public GpuBenchmarkUpdateAttributes deployment(GpuBenchmarkDeploymentUpdate deployment) {
    this.deployment = deployment;
    this.unparsed |= deployment.unparsed;
    return this;
  }

  /**
   * The model deployment to link the benchmark to, replaced whole. <code>{}</code> removes the
   * link. Otherwise <code>source</code>, <code>tag_key</code> and <code>name</code> are required,
   * as on creation.
   *
   * @return deployment
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDeploymentUpdate getDeployment() {
    return deployment;
  }

  public void setDeployment(GpuBenchmarkDeploymentUpdate deployment) {
    this.deployment = deployment;
    if (deployment != null) {
      this.unparsed |= deployment.unparsed;
    }
  }

  public GpuBenchmarkUpdateAttributes endpoint(GpuBenchmarkEndpointUpdate endpoint) {
    this.endpoint = endpoint;
    this.unparsed |= endpoint.unparsed;
    return this;
  }

  /**
   * Changes to the endpoint. Omitted fields are left unchanged; <code>extra_body: {}</code> removes
   * the extra body and <code>server_metrics_urls: []</code> removes the server metrics URLs.
   *
   * @return endpoint
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDPOINT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkEndpointUpdate getEndpoint() {
    return endpoint;
  }

  public void setEndpoint(GpuBenchmarkEndpointUpdate endpoint) {
    this.endpoint = endpoint;
    if (endpoint != null) {
      this.unparsed |= endpoint.unparsed;
    }
  }

  public GpuBenchmarkUpdateAttributes gpu(GpuBenchmarkGpu gpu) {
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

  public GpuBenchmarkUpdateAttributes location(GpuBenchmarkLocation location) {
    this.location = location;
    this.unparsed |= location.unparsed;
    return this;
  }

  /**
   * Where runs execute. Part of the run definition.
   *
   * @return location
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOCATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkLocation getLocation() {
    return location;
  }

  public void setLocation(GpuBenchmarkLocation location) {
    this.location = location;
    if (location != null) {
      this.unparsed |= location.unparsed;
    }
  }

  public GpuBenchmarkUpdateAttributes maxDurationSeconds(Long maxDurationSeconds) {
    this.maxDurationSeconds = maxDurationSeconds;
    return this;
  }

  /**
   * A run that lasts longer is stopped. minimum: 60 maximum: 86400
   *
   * @return maxDurationSeconds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMaxDurationSeconds() {
    return maxDurationSeconds;
  }

  public void setMaxDurationSeconds(Long maxDurationSeconds) {
    this.maxDurationSeconds = maxDurationSeconds;
  }

  public GpuBenchmarkUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the benchmark.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public GpuBenchmarkUpdateAttributes schedule(GpuBenchmarkScheduleInput schedule) {
    this.schedule = schedule;
    this.unparsed |= schedule.unparsed;
    return this;
  }

  /**
   * Sets the benchmark's schedule, as the caller. On update, it replaces the schedule as a whole,
   * and <code>{}</code> removes it.
   *
   * @return schedule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCHEDULE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkScheduleInput getSchedule() {
    return schedule;
  }

  public void setSchedule(GpuBenchmarkScheduleInput schedule) {
    this.schedule = schedule;
    if (schedule != null) {
      this.unparsed |= schedule.unparsed;
    }
  }

  public GpuBenchmarkUpdateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public GpuBenchmarkUpdateAttributes addTagsItem(String tagsItem) {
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

  public GpuBenchmarkUpdateAttributes targets(GpuBenchmarkTargets targets) {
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

  public GpuBenchmarkUpdateAttributes workload(GpuBenchmarkWorkload workload) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WORKLOAD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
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
   * @return GpuBenchmarkUpdateAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkUpdateAttributes gpuBenchmarkUpdateAttributes = (GpuBenchmarkUpdateAttributes) o;
    return Objects.equals(this.baselineRunId, gpuBenchmarkUpdateAttributes.baselineRunId)
        && Objects.equals(this.deployment, gpuBenchmarkUpdateAttributes.deployment)
        && Objects.equals(this.endpoint, gpuBenchmarkUpdateAttributes.endpoint)
        && Objects.equals(this.gpu, gpuBenchmarkUpdateAttributes.gpu)
        && Objects.equals(this.location, gpuBenchmarkUpdateAttributes.location)
        && Objects.equals(this.maxDurationSeconds, gpuBenchmarkUpdateAttributes.maxDurationSeconds)
        && Objects.equals(this.name, gpuBenchmarkUpdateAttributes.name)
        && Objects.equals(this.schedule, gpuBenchmarkUpdateAttributes.schedule)
        && Objects.equals(this.tags, gpuBenchmarkUpdateAttributes.tags)
        && Objects.equals(this.targets, gpuBenchmarkUpdateAttributes.targets)
        && Objects.equals(this.workload, gpuBenchmarkUpdateAttributes.workload)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        baselineRunId,
        deployment,
        endpoint,
        gpu,
        location,
        maxDurationSeconds,
        name,
        schedule,
        tags,
        targets,
        workload,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkUpdateAttributes {\n");
    sb.append("    baselineRunId: ").append(toIndentedString(baselineRunId)).append("\n");
    sb.append("    deployment: ").append(toIndentedString(deployment)).append("\n");
    sb.append("    endpoint: ").append(toIndentedString(endpoint)).append("\n");
    sb.append("    gpu: ").append(toIndentedString(gpu)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    maxDurationSeconds: ").append(toIndentedString(maxDurationSeconds)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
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
