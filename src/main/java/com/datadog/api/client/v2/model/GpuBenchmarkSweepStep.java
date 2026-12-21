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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** One run of a sweep. */
@JsonPropertyOrder({
  GpuBenchmarkSweepStep.JSON_PROPERTY_CONCURRENCY,
  GpuBenchmarkSweepStep.JSON_PROPERTY_COST,
  GpuBenchmarkSweepStep.JSON_PROPERTY_GPU_COUNT,
  GpuBenchmarkSweepStep.JSON_PROPERTY_PASSED,
  GpuBenchmarkSweepStep.JSON_PROPERTY_RUN_ID,
  GpuBenchmarkSweepStep.JSON_PROPERTY_STATUS,
  GpuBenchmarkSweepStep.JSON_PROPERTY_SUMMARY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSweepStep {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONCURRENCY = "concurrency";
  private Long concurrency;

  public static final String JSON_PROPERTY_COST = "cost";
  private GpuBenchmarkCost cost;

  public static final String JSON_PROPERTY_GPU_COUNT = "gpu_count";
  private Long gpuCount;

  public static final String JSON_PROPERTY_PASSED = "passed";
  private Boolean passed;

  public static final String JSON_PROPERTY_RUN_ID = "run_id";
  private UUID runId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private GpuBenchmarkRunStatus status;

  public static final String JSON_PROPERTY_SUMMARY = "summary";
  private GpuBenchmarkRunSummary summary;

  public GpuBenchmarkSweepStep() {}

  @JsonCreator
  public GpuBenchmarkSweepStep(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONCURRENCY) Long concurrency,
      @JsonProperty(required = true, value = JSON_PROPERTY_RUN_ID) UUID runId,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) GpuBenchmarkRunStatus status) {
    this.concurrency = concurrency;
    this.runId = runId;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public GpuBenchmarkSweepStep concurrency(Long concurrency) {
    this.concurrency = concurrency;
    return this;
  }

  /**
   * Concurrency of the step.
   *
   * @return concurrency
   */
  @JsonProperty(JSON_PROPERTY_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getConcurrency() {
    return concurrency;
  }

  public void setConcurrency(Long concurrency) {
    this.concurrency = concurrency;
  }

  public GpuBenchmarkSweepStep cost(GpuBenchmarkCost cost) {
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

  public GpuBenchmarkSweepStep gpuCount(Long gpuCount) {
    this.gpuCount = gpuCount;
    return this;
  }

  /**
   * Number of GPUs of the deployment when the run started, from its configuration, or else from the
   * benchmark's declared <code>gpu.count</code> when the run has no captured configuration.
   *
   * @return gpuCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GPU_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getGpuCount() {
    return gpuCount;
  }

  public void setGpuCount(Long gpuCount) {
    this.gpuCount = gpuCount;
  }

  public GpuBenchmarkSweepStep passed(Boolean passed) {
    this.passed = passed;
    return this;
  }

  /**
   * Whether the step met the targets. Omitted until the run has a result, and on a sweep without
   * targets.
   *
   * @return passed
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PASSED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPassed() {
    return passed;
  }

  public void setPassed(Boolean passed) {
    this.passed = passed;
  }

  public GpuBenchmarkSweepStep runId(UUID runId) {
    this.runId = runId;
    return this;
  }

  /**
   * ID of the step's run.
   *
   * @return runId
   */
  @JsonProperty(JSON_PROPERTY_RUN_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRunId() {
    return runId;
  }

  public void setRunId(UUID runId) {
    this.runId = runId;
  }

  public GpuBenchmarkSweepStep status(GpuBenchmarkRunStatus status) {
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

  public GpuBenchmarkSweepStep summary(GpuBenchmarkRunSummary summary) {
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
   * @return GpuBenchmarkSweepStep
   */
  @JsonAnySetter
  public GpuBenchmarkSweepStep putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSweepStep object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSweepStep gpuBenchmarkSweepStep = (GpuBenchmarkSweepStep) o;
    return Objects.equals(this.concurrency, gpuBenchmarkSweepStep.concurrency)
        && Objects.equals(this.cost, gpuBenchmarkSweepStep.cost)
        && Objects.equals(this.gpuCount, gpuBenchmarkSweepStep.gpuCount)
        && Objects.equals(this.passed, gpuBenchmarkSweepStep.passed)
        && Objects.equals(this.runId, gpuBenchmarkSweepStep.runId)
        && Objects.equals(this.status, gpuBenchmarkSweepStep.status)
        && Objects.equals(this.summary, gpuBenchmarkSweepStep.summary)
        && Objects.equals(this.additionalProperties, gpuBenchmarkSweepStep.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        concurrency, cost, gpuCount, passed, runId, status, summary, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSweepStep {\n");
    sb.append("    concurrency: ").append(toIndentedString(concurrency)).append("\n");
    sb.append("    cost: ").append(toIndentedString(cost)).append("\n");
    sb.append("    gpuCount: ").append(toIndentedString(gpuCount)).append("\n");
    sb.append("    passed: ").append(toIndentedString(passed)).append("\n");
    sb.append("    runId: ").append(toIndentedString(runId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    summary: ").append(toIndentedString(summary)).append("\n");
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
