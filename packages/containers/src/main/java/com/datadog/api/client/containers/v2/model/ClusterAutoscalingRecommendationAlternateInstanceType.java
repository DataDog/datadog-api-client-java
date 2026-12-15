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

/** A scheduling-equivalent alternative instance type. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationAlternateInstanceType.JSON_PROPERTY_COST_PER_HOUR,
  ClusterAutoscalingRecommendationAlternateInstanceType.JSON_PROPERTY_INSTANCE_TYPE,
  ClusterAutoscalingRecommendationAlternateInstanceType
      .JSON_PROPERTY_PERFORMANCE_ADJUSTED_COST_PER_HOUR
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationAlternateInstanceType {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COST_PER_HOUR = "cost_per_hour";
  private Double costPerHour;

  public static final String JSON_PROPERTY_INSTANCE_TYPE = "instance_type";
  private String instanceType;

  public static final String JSON_PROPERTY_PERFORMANCE_ADJUSTED_COST_PER_HOUR =
      "performance_adjusted_cost_per_hour";
  private Double performanceAdjustedCostPerHour;

  public ClusterAutoscalingRecommendationAlternateInstanceType() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationAlternateInstanceType(
      @JsonProperty(required = true, value = JSON_PROPERTY_COST_PER_HOUR) Double costPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_INSTANCE_TYPE) String instanceType) {
    this.costPerHour = costPerHour;
    this.instanceType = instanceType;
  }

  public ClusterAutoscalingRecommendationAlternateInstanceType costPerHour(Double costPerHour) {
    this.costPerHour = costPerHour;
    return this;
  }

  /**
   * The estimated hourly cost in US dollars.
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

  public ClusterAutoscalingRecommendationAlternateInstanceType instanceType(String instanceType) {
    this.instanceType = instanceType;
    return this;
  }

  /**
   * The alternative cloud instance type.
   *
   * @return instanceType
   */
  @JsonProperty(JSON_PROPERTY_INSTANCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getInstanceType() {
    return instanceType;
  }

  public void setInstanceType(String instanceType) {
    this.instanceType = instanceType;
  }

  public ClusterAutoscalingRecommendationAlternateInstanceType performanceAdjustedCostPerHour(
      Double performanceAdjustedCostPerHour) {
    this.performanceAdjustedCostPerHour = performanceAdjustedCostPerHour;
    return this;
  }

  /**
   * The performance-adjusted hourly cost in US dollars, when available.
   *
   * @return performanceAdjustedCostPerHour
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PERFORMANCE_ADJUSTED_COST_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPerformanceAdjustedCostPerHour() {
    return performanceAdjustedCostPerHour;
  }

  public void setPerformanceAdjustedCostPerHour(Double performanceAdjustedCostPerHour) {
    this.performanceAdjustedCostPerHour = performanceAdjustedCostPerHour;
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
   * @return ClusterAutoscalingRecommendationAlternateInstanceType
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationAlternateInstanceType putAdditionalProperty(
      String key, Object value) {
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

  /**
   * Return true if this ClusterAutoscalingRecommendationAlternateInstanceType object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationAlternateInstanceType
        clusterAutoscalingRecommendationAlternateInstanceType =
            (ClusterAutoscalingRecommendationAlternateInstanceType) o;
    return Objects.equals(
            this.costPerHour, clusterAutoscalingRecommendationAlternateInstanceType.costPerHour)
        && Objects.equals(
            this.instanceType, clusterAutoscalingRecommendationAlternateInstanceType.instanceType)
        && Objects.equals(
            this.performanceAdjustedCostPerHour,
            clusterAutoscalingRecommendationAlternateInstanceType.performanceAdjustedCostPerHour)
        && Objects.equals(
            this.additionalProperties,
            clusterAutoscalingRecommendationAlternateInstanceType.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        costPerHour, instanceType, performanceAdjustedCostPerHour, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationAlternateInstanceType {\n");
    sb.append("    costPerHour: ").append(toIndentedString(costPerHour)).append("\n");
    sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
    sb.append("    performanceAdjustedCostPerHour: ")
        .append(toIndentedString(performanceAdjustedCostPerHour))
        .append("\n");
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
