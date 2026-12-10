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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Latency targets. A request within all of them counts as a good request. Zero or omitted means no
 * target.
 */
@JsonPropertyOrder({
  GpuBenchmarkTargets.JSON_PROPERTY_ITL_MS,
  GpuBenchmarkTargets.JSON_PROPERTY_TTFT_MS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkTargets {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ITL_MS = "itl_ms";
  private Double itlMs;

  public static final String JSON_PROPERTY_TTFT_MS = "ttft_ms";
  private Double ttftMs;

  public GpuBenchmarkTargets itlMs(Double itlMs) {
    this.itlMs = itlMs;
    return this;
  }

  /**
   * Target inter-token latency (time per output token), in milliseconds. minimum: 0
   *
   * @return itlMs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ITL_MS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getItlMs() {
    return itlMs;
  }

  public void setItlMs(Double itlMs) {
    this.itlMs = itlMs;
  }

  public GpuBenchmarkTargets ttftMs(Double ttftMs) {
    this.ttftMs = ttftMs;
    return this;
  }

  /**
   * Target time to first token, in milliseconds. minimum: 0
   *
   * @return ttftMs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TTFT_MS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getTtftMs() {
    return ttftMs;
  }

  public void setTtftMs(Double ttftMs) {
    this.ttftMs = ttftMs;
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
   * @return GpuBenchmarkTargets
   */
  @JsonAnySetter
  public GpuBenchmarkTargets putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkTargets object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkTargets gpuBenchmarkTargets = (GpuBenchmarkTargets) o;
    return Objects.equals(this.itlMs, gpuBenchmarkTargets.itlMs)
        && Objects.equals(this.ttftMs, gpuBenchmarkTargets.ttftMs)
        && Objects.equals(this.additionalProperties, gpuBenchmarkTargets.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(itlMs, ttftMs, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkTargets {\n");
    sb.append("    itlMs: ").append(toIndentedString(itlMs)).append("\n");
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
