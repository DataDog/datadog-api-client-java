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

/**
 * The sessions replayed during the run's profiling phase, end to end. Only for runs that replay
 * traces, with a scenario or a dataset. A session is a root session and the subagents it spawned,
 * such as one agentic investigation. Only the completed sessions, those the end of a fixed-duration
 * phase didn't cut, count in the durations and the rate.
 */
@JsonPropertyOrder({
  GpuBenchmarkSessionSummary.JSON_PROPERTY_COMPLETED,
  GpuBenchmarkSessionSummary.JSON_PROPERTY_E2E_S,
  GpuBenchmarkSessionSummary.JSON_PROPERTY_PER_HOUR,
  GpuBenchmarkSessionSummary.JSON_PROPERTY_STARTED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSessionSummary {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPLETED = "completed";
  private Long completed;

  public static final String JSON_PROPERTY_E2E_S = "e2e_s";
  private GpuBenchmarkSessionDurationStats e2eS;

  public static final String JSON_PROPERTY_PER_HOUR = "per_hour";
  private Double perHour;

  public static final String JSON_PROPERTY_STARTED = "started";
  private Long started;

  public GpuBenchmarkSessionSummary() {}

  @JsonCreator
  public GpuBenchmarkSessionSummary(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPLETED) Long completed,
      @JsonProperty(required = true, value = JSON_PROPERTY_E2E_S)
          GpuBenchmarkSessionDurationStats e2eS,
      @JsonProperty(required = true, value = JSON_PROPERTY_STARTED) Long started) {
    this.completed = completed;
    this.e2eS = e2eS;
    this.unparsed |= e2eS.unparsed;
    this.started = started;
  }

  public GpuBenchmarkSessionSummary completed(Long completed) {
    this.completed = completed;
    return this;
  }

  /**
   * Number of sessions completed.
   *
   * @return completed
   */
  @JsonProperty(JSON_PROPERTY_COMPLETED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCompleted() {
    return completed;
  }

  public void setCompleted(Long completed) {
    this.completed = completed;
  }

  public GpuBenchmarkSessionSummary e2eS(GpuBenchmarkSessionDurationStats e2eS) {
    this.e2eS = e2eS;
    this.unparsed |= e2eS.unparsed;
    return this;
  }

  /**
   * Percentiles and mean of the end-to-end duration of the completed sessions, in seconds.
   *
   * @return e2eS
   */
  @JsonProperty(JSON_PROPERTY_E2E_S)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkSessionDurationStats getE2eS() {
    return e2eS;
  }

  public void setE2eS(GpuBenchmarkSessionDurationStats e2eS) {
    this.e2eS = e2eS;
    if (e2eS != null) {
      this.unparsed |= e2eS.unparsed;
    }
  }

  public GpuBenchmarkSessionSummary perHour(Double perHour) {
    this.perHour = perHour;
    return this;
  }

  /**
   * Sessions completed per hour.
   *
   * @return perHour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPerHour() {
    return perHour;
  }

  public void setPerHour(Double perHour) {
    this.perHour = perHour;
  }

  public GpuBenchmarkSessionSummary started(Long started) {
    this.started = started;
    return this;
  }

  /**
   * Number of sessions started.
   *
   * @return started
   */
  @JsonProperty(JSON_PROPERTY_STARTED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getStarted() {
    return started;
  }

  public void setStarted(Long started) {
    this.started = started;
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
   * @return GpuBenchmarkSessionSummary
   */
  @JsonAnySetter
  public GpuBenchmarkSessionSummary putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSessionSummary object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSessionSummary gpuBenchmarkSessionSummary = (GpuBenchmarkSessionSummary) o;
    return Objects.equals(this.completed, gpuBenchmarkSessionSummary.completed)
        && Objects.equals(this.e2eS, gpuBenchmarkSessionSummary.e2eS)
        && Objects.equals(this.perHour, gpuBenchmarkSessionSummary.perHour)
        && Objects.equals(this.started, gpuBenchmarkSessionSummary.started)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkSessionSummary.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(completed, e2eS, perHour, started, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSessionSummary {\n");
    sb.append("    completed: ").append(toIndentedString(completed)).append("\n");
    sb.append("    e2eS: ").append(toIndentedString(e2eS)).append("\n");
    sb.append("    perHour: ").append(toIndentedString(perHour)).append("\n");
    sb.append("    started: ").append(toIndentedString(started)).append("\n");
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
