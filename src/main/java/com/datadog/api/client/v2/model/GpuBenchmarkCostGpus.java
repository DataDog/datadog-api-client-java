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

/** One role's GPUs and their price. */
@JsonPropertyOrder({
  GpuBenchmarkCostGpus.JSON_PROPERTY_COUNT,
  GpuBenchmarkCostGpus.JSON_PROPERTY_INSTANCE_TYPE,
  GpuBenchmarkCostGpus.JSON_PROPERTY_MODEL,
  GpuBenchmarkCostGpus.JSON_PROPERTY_REGION,
  GpuBenchmarkCostGpus.JSON_PROPERTY_ROLE,
  GpuBenchmarkCostGpus.JSON_PROPERTY_USD_PER_GPU_HOUR
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkCostGpus {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_INSTANCE_TYPE = "instance_type";
  private String instanceType;

  public static final String JSON_PROPERTY_MODEL = "model";
  private String model;

  public static final String JSON_PROPERTY_REGION = "region";
  private String region;

  public static final String JSON_PROPERTY_ROLE = "role";
  private String role;

  public static final String JSON_PROPERTY_USD_PER_GPU_HOUR = "usd_per_gpu_hour";
  private Double usdPerGpuHour;

  public GpuBenchmarkCostGpus() {}

  @JsonCreator
  public GpuBenchmarkCostGpus(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_USD_PER_GPU_HOUR) Double usdPerGpuHour) {
    this.count = count;
    this.usdPerGpuHour = usdPerGpuHour;
  }

  public GpuBenchmarkCostGpus count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of GPUs.
   *
   * @return count
   */
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public GpuBenchmarkCostGpus instanceType(String instanceType) {
    this.instanceType = instanceType;
    return this;
  }

  /**
   * Cloud instance type that Cloud Cost Management's catalog priced. Unset for other prices.
   *
   * @return instanceType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INSTANCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getInstanceType() {
    return instanceType;
  }

  public void setInstanceType(String instanceType) {
    this.instanceType = instanceType;
  }

  public GpuBenchmarkCostGpus model(String model) {
    this.model = model;
    return this;
  }

  /**
   * GPU model. Unset when nothing names it.
   *
   * @return model
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public GpuBenchmarkCostGpus region(String region) {
    this.region = region;
    return this;
  }

  /**
   * Cloud region that Cloud Cost Management's catalog priced the instance in. Unset for other
   * prices.
   *
   * @return region
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REGION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public GpuBenchmarkCostGpus role(String role) {
    this.role = role;
    return this;
  }

  /**
   * Role of the workers. Unset for the GPUs the benchmark declares.
   *
   * @return role
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public GpuBenchmarkCostGpus usdPerGpuHour(Double usdPerGpuHour) {
    this.usdPerGpuHour = usdPerGpuHour;
    return this;
  }

  /**
   * Price of one GPU per hour, in US dollars.
   *
   * @return usdPerGpuHour
   */
  @JsonProperty(JSON_PROPERTY_USD_PER_GPU_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getUsdPerGpuHour() {
    return usdPerGpuHour;
  }

  public void setUsdPerGpuHour(Double usdPerGpuHour) {
    this.usdPerGpuHour = usdPerGpuHour;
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
   * @return GpuBenchmarkCostGpus
   */
  @JsonAnySetter
  public GpuBenchmarkCostGpus putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkCostGpus object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkCostGpus gpuBenchmarkCostGpus = (GpuBenchmarkCostGpus) o;
    return Objects.equals(this.count, gpuBenchmarkCostGpus.count)
        && Objects.equals(this.instanceType, gpuBenchmarkCostGpus.instanceType)
        && Objects.equals(this.model, gpuBenchmarkCostGpus.model)
        && Objects.equals(this.region, gpuBenchmarkCostGpus.region)
        && Objects.equals(this.role, gpuBenchmarkCostGpus.role)
        && Objects.equals(this.usdPerGpuHour, gpuBenchmarkCostGpus.usdPerGpuHour)
        && Objects.equals(this.additionalProperties, gpuBenchmarkCostGpus.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        count, instanceType, model, region, role, usdPerGpuHour, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkCostGpus {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    usdPerGpuHour: ").append(toIndentedString(usdPerGpuHour)).append("\n");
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
