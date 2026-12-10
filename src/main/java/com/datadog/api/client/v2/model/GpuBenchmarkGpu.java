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
 * The GPUs behind the endpoint, as the benchmark declares them, for endpoints whose deployment
 * configuration GPU Monitoring can't read, such as a hosted API. Sweep steps count GPUs from <code>
 * count</code> when a run has no captured configuration, and runs are tagged <code>gpu_type</code>
 * with <code>type</code>. Not part of the run definition. On update, it replaces the declared GPUs
 * as a whole, and <code>{}</code> clears them.
 */
@JsonPropertyOrder({
  GpuBenchmarkGpu.JSON_PROPERTY_COUNT,
  GpuBenchmarkGpu.JSON_PROPERTY_HOUR_PRICE_USD,
  GpuBenchmarkGpu.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkGpu {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_HOUR_PRICE_USD = "hour_price_usd";
  private Double hourPriceUsd;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public GpuBenchmarkGpu count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of GPUs that serve the endpoint. minimum: 1 maximum: 4096
   *
   * @return count
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public GpuBenchmarkGpu hourPriceUsd(Double hourPriceUsd) {
    this.hourPriceUsd = hourPriceUsd;
    return this;
  }

  /**
   * Price of one GPU per hour, in US dollars. minimum: 0 maximum: 1000
   *
   * @return hourPriceUsd
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HOUR_PRICE_USD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getHourPriceUsd() {
    return hourPriceUsd;
  }

  public void setHourPriceUsd(Double hourPriceUsd) {
    this.hourPriceUsd = hourPriceUsd;
  }

  public GpuBenchmarkGpu type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The GPU model.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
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
   * @return GpuBenchmarkGpu
   */
  @JsonAnySetter
  public GpuBenchmarkGpu putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkGpu object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkGpu gpuBenchmarkGpu = (GpuBenchmarkGpu) o;
    return Objects.equals(this.count, gpuBenchmarkGpu.count)
        && Objects.equals(this.hourPriceUsd, gpuBenchmarkGpu.hourPriceUsd)
        && Objects.equals(this.type, gpuBenchmarkGpu.type)
        && Objects.equals(this.additionalProperties, gpuBenchmarkGpu.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(count, hourPriceUsd, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkGpu {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    hourPriceUsd: ").append(toIndentedString(hourPriceUsd)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
