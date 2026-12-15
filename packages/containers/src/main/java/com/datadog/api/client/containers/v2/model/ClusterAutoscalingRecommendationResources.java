/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.containers.v2.model;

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

/** Cost, utilization, and capacity values for a node pool configuration. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_COST_PER_HOUR,
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_CPU_MILLICORES,
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_CPU_USAGE_PERCENT,
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_IDLE_COST_PER_HOUR,
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_MEMORY_BYTES,
  ClusterAutoscalingRecommendationResources.JSON_PROPERTY_MEMORY_USAGE_PERCENT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationResources {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COST_PER_HOUR = "cost_per_hour";
  private Double costPerHour;

  public static final String JSON_PROPERTY_CPU_MILLICORES = "cpu_millicores";
  private Long cpuMillicores;

  public static final String JSON_PROPERTY_CPU_USAGE_PERCENT = "cpu_usage_percent";
  private Double cpuUsagePercent;

  public static final String JSON_PROPERTY_IDLE_COST_PER_HOUR = "idle_cost_per_hour";
  private Double idleCostPerHour;

  public static final String JSON_PROPERTY_MEMORY_BYTES = "memory_bytes";
  private Long memoryBytes;

  public static final String JSON_PROPERTY_MEMORY_USAGE_PERCENT = "memory_usage_percent";
  private Double memoryUsagePercent;

  public ClusterAutoscalingRecommendationResources() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationResources(
      @JsonProperty(required = true, value = JSON_PROPERTY_COST_PER_HOUR) Double costPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_CPU_MILLICORES) Long cpuMillicores,
      @JsonProperty(required = true, value = JSON_PROPERTY_CPU_USAGE_PERCENT)
          Double cpuUsagePercent,
      @JsonProperty(required = true, value = JSON_PROPERTY_IDLE_COST_PER_HOUR)
          Double idleCostPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_MEMORY_BYTES) Long memoryBytes,
      @JsonProperty(required = true, value = JSON_PROPERTY_MEMORY_USAGE_PERCENT)
          Double memoryUsagePercent) {
    this.costPerHour = costPerHour;
    this.cpuMillicores = cpuMillicores;
    this.cpuUsagePercent = cpuUsagePercent;
    this.idleCostPerHour = idleCostPerHour;
    this.memoryBytes = memoryBytes;
    this.memoryUsagePercent = memoryUsagePercent;
  }

  public ClusterAutoscalingRecommendationResources costPerHour(Double costPerHour) {
    this.costPerHour = costPerHour;
    return this;
  }

  /**
   * Estimated hourly cost in US dollars.
   *
   * @return costPerHour
   */
  @JsonProperty(JSON_PROPERTY_COST_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCostPerHour() {
    return costPerHour;
  }

  public void setCostPerHour(Double costPerHour) {
    this.costPerHour = costPerHour;
  }

  public ClusterAutoscalingRecommendationResources cpuMillicores(Long cpuMillicores) {
    this.cpuMillicores = cpuMillicores;
    return this;
  }

  /**
   * Total CPU capacity in millicores.
   *
   * @return cpuMillicores
   */
  @JsonProperty(JSON_PROPERTY_CPU_MILLICORES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCpuMillicores() {
    return cpuMillicores;
  }

  public void setCpuMillicores(Long cpuMillicores) {
    this.cpuMillicores = cpuMillicores;
  }

  public ClusterAutoscalingRecommendationResources cpuUsagePercent(Double cpuUsagePercent) {
    this.cpuUsagePercent = cpuUsagePercent;
    return this;
  }

  /**
   * CPU utilization as a fraction between 0 and 1.
   *
   * @return cpuUsagePercent
   */
  @JsonProperty(JSON_PROPERTY_CPU_USAGE_PERCENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCpuUsagePercent() {
    return cpuUsagePercent;
  }

  public void setCpuUsagePercent(Double cpuUsagePercent) {
    this.cpuUsagePercent = cpuUsagePercent;
  }

  public ClusterAutoscalingRecommendationResources idleCostPerHour(Double idleCostPerHour) {
    this.idleCostPerHour = idleCostPerHour;
    return this;
  }

  /**
   * Estimated hourly cost of idle capacity in US dollars.
   *
   * @return idleCostPerHour
   */
  @JsonProperty(JSON_PROPERTY_IDLE_COST_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getIdleCostPerHour() {
    return idleCostPerHour;
  }

  public void setIdleCostPerHour(Double idleCostPerHour) {
    this.idleCostPerHour = idleCostPerHour;
  }

  public ClusterAutoscalingRecommendationResources memoryBytes(Long memoryBytes) {
    this.memoryBytes = memoryBytes;
    return this;
  }

  /**
   * Total memory capacity in bytes.
   *
   * @return memoryBytes
   */
  @JsonProperty(JSON_PROPERTY_MEMORY_BYTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMemoryBytes() {
    return memoryBytes;
  }

  public void setMemoryBytes(Long memoryBytes) {
    this.memoryBytes = memoryBytes;
  }

  public ClusterAutoscalingRecommendationResources memoryUsagePercent(Double memoryUsagePercent) {
    this.memoryUsagePercent = memoryUsagePercent;
    return this;
  }

  /**
   * Memory utilization as a fraction between 0 and 1.
   *
   * @return memoryUsagePercent
   */
  @JsonProperty(JSON_PROPERTY_MEMORY_USAGE_PERCENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getMemoryUsagePercent() {
    return memoryUsagePercent;
  }

  public void setMemoryUsagePercent(Double memoryUsagePercent) {
    this.memoryUsagePercent = memoryUsagePercent;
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
   * @return ClusterAutoscalingRecommendationResources
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationResources putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ClusterAutoscalingRecommendationResources object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationResources clusterAutoscalingRecommendationResources =
        (ClusterAutoscalingRecommendationResources) o;
    return Objects.equals(this.costPerHour, clusterAutoscalingRecommendationResources.costPerHour)
        && Objects.equals(
            this.cpuMillicores, clusterAutoscalingRecommendationResources.cpuMillicores)
        && Objects.equals(
            this.cpuUsagePercent, clusterAutoscalingRecommendationResources.cpuUsagePercent)
        && Objects.equals(
            this.idleCostPerHour, clusterAutoscalingRecommendationResources.idleCostPerHour)
        && Objects.equals(this.memoryBytes, clusterAutoscalingRecommendationResources.memoryBytes)
        && Objects.equals(
            this.memoryUsagePercent, clusterAutoscalingRecommendationResources.memoryUsagePercent)
        && Objects.equals(
            this.additionalProperties,
            clusterAutoscalingRecommendationResources.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        costPerHour,
        cpuMillicores,
        cpuUsagePercent,
        idleCostPerHour,
        memoryBytes,
        memoryUsagePercent,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationResources {\n");
    sb.append("    costPerHour: ").append(toIndentedString(costPerHour)).append("\n");
    sb.append("    cpuMillicores: ").append(toIndentedString(cpuMillicores)).append("\n");
    sb.append("    cpuUsagePercent: ").append(toIndentedString(cpuUsagePercent)).append("\n");
    sb.append("    idleCostPerHour: ").append(toIndentedString(idleCostPerHour)).append("\n");
    sb.append("    memoryBytes: ").append(toIndentedString(memoryBytes)).append("\n");
    sb.append("    memoryUsagePercent: ").append(toIndentedString(memoryUsagePercent)).append("\n");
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
