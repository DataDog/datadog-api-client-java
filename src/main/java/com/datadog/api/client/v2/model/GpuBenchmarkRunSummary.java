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

/** Results of a run, once recorded: latencies in milliseconds, throughput per second. */
@JsonPropertyOrder({
  GpuBenchmarkRunSummary.JSON_PROPERTY_GOOD_REQUEST_FRACTION,
  GpuBenchmarkRunSummary.JSON_PROPERTY_ITL_MS,
  GpuBenchmarkRunSummary.JSON_PROPERTY_OUTPUT_TOKEN_THROUGHPUT,
  GpuBenchmarkRunSummary.JSON_PROPERTY_REQUEST_THROUGHPUT,
  GpuBenchmarkRunSummary.JSON_PROPERTY_SESSIONS,
  GpuBenchmarkRunSummary.JSON_PROPERTY_SUCCESSFUL_REQUEST_COUNT,
  GpuBenchmarkRunSummary.JSON_PROPERTY_TOTAL_TOKEN_THROUGHPUT,
  GpuBenchmarkRunSummary.JSON_PROPERTY_TTFT_MS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkRunSummary {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GOOD_REQUEST_FRACTION = "good_request_fraction";
  private Double goodRequestFraction;

  public static final String JSON_PROPERTY_ITL_MS = "itl_ms";
  private GpuBenchmarkLatencyStats itlMs;

  public static final String JSON_PROPERTY_OUTPUT_TOKEN_THROUGHPUT = "output_token_throughput";
  private Double outputTokenThroughput;

  public static final String JSON_PROPERTY_REQUEST_THROUGHPUT = "request_throughput";
  private Double requestThroughput;

  public static final String JSON_PROPERTY_SESSIONS = "sessions";
  private GpuBenchmarkSessionSummary sessions;

  public static final String JSON_PROPERTY_SUCCESSFUL_REQUEST_COUNT = "successful_request_count";
  private Long successfulRequestCount;

  public static final String JSON_PROPERTY_TOTAL_TOKEN_THROUGHPUT = "total_token_throughput";
  private Double totalTokenThroughput;

  public static final String JSON_PROPERTY_TTFT_MS = "ttft_ms";
  private GpuBenchmarkLatencyStats ttftMs;

  public GpuBenchmarkRunSummary() {}

  @JsonCreator
  public GpuBenchmarkRunSummary(
      @JsonProperty(required = true, value = JSON_PROPERTY_ITL_MS) GpuBenchmarkLatencyStats itlMs,
      @JsonProperty(required = true, value = JSON_PROPERTY_OUTPUT_TOKEN_THROUGHPUT)
          Double outputTokenThroughput,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_THROUGHPUT)
          Double requestThroughput,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL_TOKEN_THROUGHPUT)
          Double totalTokenThroughput,
      @JsonProperty(required = true, value = JSON_PROPERTY_TTFT_MS)
          GpuBenchmarkLatencyStats ttftMs) {
    this.itlMs = itlMs;
    this.unparsed |= itlMs.unparsed;
    this.outputTokenThroughput = outputTokenThroughput;
    this.requestThroughput = requestThroughput;
    this.totalTokenThroughput = totalTokenThroughput;
    this.ttftMs = ttftMs;
    this.unparsed |= ttftMs.unparsed;
  }

  public GpuBenchmarkRunSummary goodRequestFraction(Double goodRequestFraction) {
    this.goodRequestFraction = goodRequestFraction;
    return this;
  }

  /**
   * Share of requests within the targets, from 0 to 1. Only set when the run has targets.
   *
   * @return goodRequestFraction
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GOOD_REQUEST_FRACTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getGoodRequestFraction() {
    return goodRequestFraction;
  }

  public void setGoodRequestFraction(Double goodRequestFraction) {
    this.goodRequestFraction = goodRequestFraction;
  }

  public GpuBenchmarkRunSummary itlMs(GpuBenchmarkLatencyStats itlMs) {
    this.itlMs = itlMs;
    this.unparsed |= itlMs.unparsed;
    return this;
  }

  /**
   * Percentiles, mean and standard deviation of a latency over the successful requests, in
   * milliseconds.
   *
   * @return itlMs
   */
  @JsonProperty(JSON_PROPERTY_ITL_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkLatencyStats getItlMs() {
    return itlMs;
  }

  public void setItlMs(GpuBenchmarkLatencyStats itlMs) {
    this.itlMs = itlMs;
    if (itlMs != null) {
      this.unparsed |= itlMs.unparsed;
    }
  }

  public GpuBenchmarkRunSummary outputTokenThroughput(Double outputTokenThroughput) {
    this.outputTokenThroughput = outputTokenThroughput;
    return this;
  }

  /**
   * Output tokens per second, across all requests.
   *
   * @return outputTokenThroughput
   */
  @JsonProperty(JSON_PROPERTY_OUTPUT_TOKEN_THROUGHPUT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getOutputTokenThroughput() {
    return outputTokenThroughput;
  }

  public void setOutputTokenThroughput(Double outputTokenThroughput) {
    this.outputTokenThroughput = outputTokenThroughput;
  }

  public GpuBenchmarkRunSummary requestThroughput(Double requestThroughput) {
    this.requestThroughput = requestThroughput;
    return this;
  }

  /**
   * Requests completed per second.
   *
   * @return requestThroughput
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_THROUGHPUT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRequestThroughput() {
    return requestThroughput;
  }

  public void setRequestThroughput(Double requestThroughput) {
    this.requestThroughput = requestThroughput;
  }

  public GpuBenchmarkRunSummary sessions(GpuBenchmarkSessionSummary sessions) {
    this.sessions = sessions;
    this.unparsed |= sessions.unparsed;
    return this;
  }

  /**
   * The sessions replayed during the run's profiling phase, end to end. Only for runs that replay
   * traces, with a scenario or a dataset. A session is a root session and the subagents it spawned,
   * such as one agentic investigation. Only the completed sessions, those the end of a
   * fixed-duration phase didn't cut, count in the durations and the rate.
   *
   * @return sessions
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SESSIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkSessionSummary getSessions() {
    return sessions;
  }

  public void setSessions(GpuBenchmarkSessionSummary sessions) {
    this.sessions = sessions;
    if (sessions != null) {
      this.unparsed |= sessions.unparsed;
    }
  }

  public GpuBenchmarkRunSummary successfulRequestCount(Long successfulRequestCount) {
    this.successfulRequestCount = successfulRequestCount;
    return this;
  }

  /**
   * Number of requests that succeeded, the samples behind the latency means and standard
   * deviations.
   *
   * @return successfulRequestCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUCCESSFUL_REQUEST_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getSuccessfulRequestCount() {
    return successfulRequestCount;
  }

  public void setSuccessfulRequestCount(Long successfulRequestCount) {
    this.successfulRequestCount = successfulRequestCount;
  }

  public GpuBenchmarkRunSummary totalTokenThroughput(Double totalTokenThroughput) {
    this.totalTokenThroughput = totalTokenThroughput;
    return this;
  }

  /**
   * Input and output tokens per second, across all requests.
   *
   * @return totalTokenThroughput
   */
  @JsonProperty(JSON_PROPERTY_TOTAL_TOKEN_THROUGHPUT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getTotalTokenThroughput() {
    return totalTokenThroughput;
  }

  public void setTotalTokenThroughput(Double totalTokenThroughput) {
    this.totalTokenThroughput = totalTokenThroughput;
  }

  public GpuBenchmarkRunSummary ttftMs(GpuBenchmarkLatencyStats ttftMs) {
    this.ttftMs = ttftMs;
    this.unparsed |= ttftMs.unparsed;
    return this;
  }

  /**
   * Percentiles, mean and standard deviation of a latency over the successful requests, in
   * milliseconds.
   *
   * @return ttftMs
   */
  @JsonProperty(JSON_PROPERTY_TTFT_MS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkLatencyStats getTtftMs() {
    return ttftMs;
  }

  public void setTtftMs(GpuBenchmarkLatencyStats ttftMs) {
    this.ttftMs = ttftMs;
    if (ttftMs != null) {
      this.unparsed |= ttftMs.unparsed;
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
   * @return GpuBenchmarkRunSummary
   */
  @JsonAnySetter
  public GpuBenchmarkRunSummary putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkRunSummary object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkRunSummary gpuBenchmarkRunSummary = (GpuBenchmarkRunSummary) o;
    return Objects.equals(this.goodRequestFraction, gpuBenchmarkRunSummary.goodRequestFraction)
        && Objects.equals(this.itlMs, gpuBenchmarkRunSummary.itlMs)
        && Objects.equals(this.outputTokenThroughput, gpuBenchmarkRunSummary.outputTokenThroughput)
        && Objects.equals(this.requestThroughput, gpuBenchmarkRunSummary.requestThroughput)
        && Objects.equals(this.sessions, gpuBenchmarkRunSummary.sessions)
        && Objects.equals(
            this.successfulRequestCount, gpuBenchmarkRunSummary.successfulRequestCount)
        && Objects.equals(this.totalTokenThroughput, gpuBenchmarkRunSummary.totalTokenThroughput)
        && Objects.equals(this.ttftMs, gpuBenchmarkRunSummary.ttftMs)
        && Objects.equals(this.additionalProperties, gpuBenchmarkRunSummary.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        goodRequestFraction,
        itlMs,
        outputTokenThroughput,
        requestThroughput,
        sessions,
        successfulRequestCount,
        totalTokenThroughput,
        ttftMs,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkRunSummary {\n");
    sb.append("    goodRequestFraction: ")
        .append(toIndentedString(goodRequestFraction))
        .append("\n");
    sb.append("    itlMs: ").append(toIndentedString(itlMs)).append("\n");
    sb.append("    outputTokenThroughput: ")
        .append(toIndentedString(outputTokenThroughput))
        .append("\n");
    sb.append("    requestThroughput: ").append(toIndentedString(requestThroughput)).append("\n");
    sb.append("    sessions: ").append(toIndentedString(sessions)).append("\n");
    sb.append("    successfulRequestCount: ")
        .append(toIndentedString(successfulRequestCount))
        .append("\n");
    sb.append("    totalTokenThroughput: ")
        .append(toIndentedString(totalTokenThroughput))
        .append("\n");
    sb.append("    ttftMs: ").append(toIndentedString(ttftMs)).append("\n");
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
