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

/** A normal distribution of a count, such as tokens or turns. */
@JsonPropertyOrder({
  GpuBenchmarkDistribution.JSON_PROPERTY_MEAN,
  GpuBenchmarkDistribution.JSON_PROPERTY_STDDEV
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDistribution {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MEAN = "mean";
  private Long mean;

  public static final String JSON_PROPERTY_STDDEV = "stddev";
  private Long stddev = 0l;

  public GpuBenchmarkDistribution() {}

  @JsonCreator
  public GpuBenchmarkDistribution(
      @JsonProperty(required = true, value = JSON_PROPERTY_MEAN) Long mean) {
    this.mean = mean;
  }

  public GpuBenchmarkDistribution mean(Long mean) {
    this.mean = mean;
    return this;
  }

  /**
   * Mean of the distribution.
   *
   * @return mean
   */
  @JsonProperty(JSON_PROPERTY_MEAN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMean() {
    return mean;
  }

  public void setMean(Long mean) {
    this.mean = mean;
  }

  public GpuBenchmarkDistribution stddev(Long stddev) {
    this.stddev = stddev;
    return this;
  }

  /**
   * Standard deviation of the distribution. minimum: 0
   *
   * @return stddev
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STDDEV)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getStddev() {
    return stddev;
  }

  public void setStddev(Long stddev) {
    this.stddev = stddev;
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
   * @return GpuBenchmarkDistribution
   */
  @JsonAnySetter
  public GpuBenchmarkDistribution putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDistribution object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDistribution gpuBenchmarkDistribution = (GpuBenchmarkDistribution) o;
    return Objects.equals(this.mean, gpuBenchmarkDistribution.mean)
        && Objects.equals(this.stddev, gpuBenchmarkDistribution.stddev)
        && Objects.equals(this.additionalProperties, gpuBenchmarkDistribution.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mean, stddev, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDistribution {\n");
    sb.append("    mean: ").append(toIndentedString(mean)).append("\n");
    sb.append("    stddev: ").append(toIndentedString(stddev)).append("\n");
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
