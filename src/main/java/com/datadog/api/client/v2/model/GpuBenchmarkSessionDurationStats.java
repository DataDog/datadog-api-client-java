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

/** Percentiles and mean of the end-to-end duration of the completed sessions, in seconds. */
@JsonPropertyOrder({
  GpuBenchmarkSessionDurationStats.JSON_PROPERTY_MEAN,
  GpuBenchmarkSessionDurationStats.JSON_PROPERTY_P50,
  GpuBenchmarkSessionDurationStats.JSON_PROPERTY_P90,
  GpuBenchmarkSessionDurationStats.JSON_PROPERTY_P99
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSessionDurationStats {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MEAN = "mean";
  private Double mean;

  public static final String JSON_PROPERTY_P50 = "p50";
  private Double p50;

  public static final String JSON_PROPERTY_P90 = "p90";
  private Double p90;

  public static final String JSON_PROPERTY_P99 = "p99";
  private Double p99;

  public GpuBenchmarkSessionDurationStats mean(Double mean) {
    this.mean = mean;
    return this;
  }

  /**
   * Mean.
   *
   * @return mean
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MEAN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getMean() {
    return mean;
  }

  public void setMean(Double mean) {
    this.mean = mean;
  }

  public GpuBenchmarkSessionDurationStats p50(Double p50) {
    this.p50 = p50;
    return this;
  }

  /**
   * Median.
   *
   * @return p50
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_P50)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getP50() {
    return p50;
  }

  public void setP50(Double p50) {
    this.p50 = p50;
  }

  public GpuBenchmarkSessionDurationStats p90(Double p90) {
    this.p90 = p90;
    return this;
  }

  /**
   * 90th percentile.
   *
   * @return p90
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_P90)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getP90() {
    return p90;
  }

  public void setP90(Double p90) {
    this.p90 = p90;
  }

  public GpuBenchmarkSessionDurationStats p99(Double p99) {
    this.p99 = p99;
    return this;
  }

  /**
   * 99th percentile.
   *
   * @return p99
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_P99)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getP99() {
    return p99;
  }

  public void setP99(Double p99) {
    this.p99 = p99;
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
   * @return GpuBenchmarkSessionDurationStats
   */
  @JsonAnySetter
  public GpuBenchmarkSessionDurationStats putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSessionDurationStats object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSessionDurationStats gpuBenchmarkSessionDurationStats =
        (GpuBenchmarkSessionDurationStats) o;
    return Objects.equals(this.mean, gpuBenchmarkSessionDurationStats.mean)
        && Objects.equals(this.p50, gpuBenchmarkSessionDurationStats.p50)
        && Objects.equals(this.p90, gpuBenchmarkSessionDurationStats.p90)
        && Objects.equals(this.p99, gpuBenchmarkSessionDurationStats.p99)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkSessionDurationStats.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mean, p50, p90, p99, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSessionDurationStats {\n");
    sb.append("    mean: ").append(toIndentedString(mean)).append("\n");
    sb.append("    p50: ").append(toIndentedString(p50)).append("\n");
    sb.append("    p90: ").append(toIndentedString(p90)).append("\n");
    sb.append("    p99: ").append(toIndentedString(p99)).append("\n");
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
