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

/** A named AIPerf scenario, which fixes everything but the load. */
@JsonPropertyOrder({
  GpuBenchmarkScenario.JSON_PROPERTY_CONTEXT,
  GpuBenchmarkScenario.JSON_PROPERTY_DURATION_SECONDS,
  GpuBenchmarkScenario.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkScenario {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTEXT = "context";
  private GpuBenchmarkScenarioContext context = GpuBenchmarkScenarioContext.CONTEXT_1M;

  public static final String JSON_PROPERTY_DURATION_SECONDS = "duration_seconds";
  private Long durationSeconds = 1800l;

  public static final String JSON_PROPERTY_NAME = "name";
  private GpuBenchmarkScenarioName name;

  public GpuBenchmarkScenario() {}

  @JsonCreator
  public GpuBenchmarkScenario(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) GpuBenchmarkScenarioName name) {
    this.name = name;
    this.unparsed |= !name.isValid();
  }

  public GpuBenchmarkScenario context(GpuBenchmarkScenarioContext context) {
    this.context = context;
    this.unparsed |= !context.isValid();
    return this;
  }

  /**
   * Context length of the replayed traces. Use <code>256k</code> for endpoints with a context
   * window of about 256k tokens.
   *
   * @return context
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONTEXT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkScenarioContext getContext() {
    return context;
  }

  public void setContext(GpuBenchmarkScenarioContext context) {
    if (!context.isValid()) {
      this.unparsed = true;
    }
    this.context = context;
  }

  public GpuBenchmarkScenario durationSeconds(Long durationSeconds) {
    this.durationSeconds = durationSeconds;
    return this;
  }

  /**
   * Length of the profiling phase, in seconds. minimum: 900 maximum: 3600
   *
   * @return durationSeconds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DURATION_SECONDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getDurationSeconds() {
    return durationSeconds;
  }

  public void setDurationSeconds(Long durationSeconds) {
    this.durationSeconds = durationSeconds;
  }

  public GpuBenchmarkScenario name(GpuBenchmarkScenarioName name) {
    this.name = name;
    this.unparsed |= !name.isValid();
    return this;
  }

  /**
   * A named AIPerf scenario. <code>agentx</code> replays the AgentX traces published by
   * SemiAnalysis: coding agent sessions, with their timing.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkScenarioName getName() {
    return name;
  }

  public void setName(GpuBenchmarkScenarioName name) {
    if (!name.isValid()) {
      this.unparsed = true;
    }
    this.name = name;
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
   * @return GpuBenchmarkScenario
   */
  @JsonAnySetter
  public GpuBenchmarkScenario putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkScenario object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkScenario gpuBenchmarkScenario = (GpuBenchmarkScenario) o;
    return Objects.equals(this.context, gpuBenchmarkScenario.context)
        && Objects.equals(this.durationSeconds, gpuBenchmarkScenario.durationSeconds)
        && Objects.equals(this.name, gpuBenchmarkScenario.name)
        && Objects.equals(this.additionalProperties, gpuBenchmarkScenario.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(context, durationSeconds, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkScenario {\n");
    sb.append("    context: ").append(toIndentedString(context)).append("\n");
    sb.append("    durationSeconds: ").append(toIndentedString(durationSeconds)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
