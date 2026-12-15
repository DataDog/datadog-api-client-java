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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** An instance type allocation in a recommendation. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_ALTERNATE_INSTANCE_TYPES,
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_CAPACITY_TYPE,
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_COST_PER_HOUR,
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_INSTANCE_TYPE,
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_NODE_COUNT,
  ClusterAutoscalingRecommendationAllocation.JSON_PROPERTY_PERFORMANCE_ADJUSTED_COST_PER_HOUR
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationAllocation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALTERNATE_INSTANCE_TYPES = "alternate_instance_types";
  private List<ClusterAutoscalingRecommendationAlternateInstanceType> alternateInstanceTypes = null;

  public static final String JSON_PROPERTY_CAPACITY_TYPE = "capacity_type";
  private String capacityType;

  public static final String JSON_PROPERTY_COST_PER_HOUR = "cost_per_hour";
  private Double costPerHour;

  public static final String JSON_PROPERTY_INSTANCE_TYPE = "instance_type";
  private String instanceType;

  public static final String JSON_PROPERTY_NODE_COUNT = "node_count";
  private Long nodeCount;

  public static final String JSON_PROPERTY_PERFORMANCE_ADJUSTED_COST_PER_HOUR =
      "performance_adjusted_cost_per_hour";
  private Double performanceAdjustedCostPerHour;

  public ClusterAutoscalingRecommendationAllocation() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationAllocation(
      @JsonProperty(required = true, value = JSON_PROPERTY_CAPACITY_TYPE) String capacityType,
      @JsonProperty(required = true, value = JSON_PROPERTY_COST_PER_HOUR) Double costPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_INSTANCE_TYPE) String instanceType,
      @JsonProperty(required = true, value = JSON_PROPERTY_NODE_COUNT) Long nodeCount) {
    this.capacityType = capacityType;
    this.costPerHour = costPerHour;
    this.instanceType = instanceType;
    this.nodeCount = nodeCount;
  }

  public ClusterAutoscalingRecommendationAllocation alternateInstanceTypes(
      List<ClusterAutoscalingRecommendationAlternateInstanceType> alternateInstanceTypes) {
    this.alternateInstanceTypes = alternateInstanceTypes;
    if (alternateInstanceTypes != null) {
      for (ClusterAutoscalingRecommendationAlternateInstanceType item : alternateInstanceTypes) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ClusterAutoscalingRecommendationAllocation addAlternateInstanceTypesItem(
      ClusterAutoscalingRecommendationAlternateInstanceType alternateInstanceTypesItem) {
    if (this.alternateInstanceTypes == null) {
      this.alternateInstanceTypes = new ArrayList<>();
    }
    this.alternateInstanceTypes.add(alternateInstanceTypesItem);
    this.unparsed |= alternateInstanceTypesItem.unparsed;
    return this;
  }

  /**
   * Scheduling-equivalent alternative instance types.
   *
   * @return alternateInstanceTypes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ALTERNATE_INSTANCE_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ClusterAutoscalingRecommendationAlternateInstanceType> getAlternateInstanceTypes() {
    return alternateInstanceTypes;
  }

  public void setAlternateInstanceTypes(
      List<ClusterAutoscalingRecommendationAlternateInstanceType> alternateInstanceTypes) {
    this.alternateInstanceTypes = alternateInstanceTypes;
    if (alternateInstanceTypes != null) {
      for (ClusterAutoscalingRecommendationAlternateInstanceType item : alternateInstanceTypes) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ClusterAutoscalingRecommendationAllocation capacityType(String capacityType) {
    this.capacityType = capacityType;
    return this;
  }

  /**
   * The instance purchasing model.
   *
   * @return capacityType
   */
  @JsonProperty(JSON_PROPERTY_CAPACITY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCapacityType() {
    return capacityType;
  }

  public void setCapacityType(String capacityType) {
    this.capacityType = capacityType;
  }

  public ClusterAutoscalingRecommendationAllocation costPerHour(Double costPerHour) {
    this.costPerHour = costPerHour;
    return this;
  }

  /**
   * The estimated hourly cost of this allocation in US dollars.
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

  public ClusterAutoscalingRecommendationAllocation instanceType(String instanceType) {
    this.instanceType = instanceType;
    return this;
  }

  /**
   * The cloud instance type.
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

  public ClusterAutoscalingRecommendationAllocation nodeCount(Long nodeCount) {
    this.nodeCount = nodeCount;
    return this;
  }

  /**
   * The number of nodes of this instance type.
   *
   * @return nodeCount
   */
  @JsonProperty(JSON_PROPERTY_NODE_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getNodeCount() {
    return nodeCount;
  }

  public void setNodeCount(Long nodeCount) {
    this.nodeCount = nodeCount;
  }

  public ClusterAutoscalingRecommendationAllocation performanceAdjustedCostPerHour(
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
   * @return ClusterAutoscalingRecommendationAllocation
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationAllocation putAdditionalProperty(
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

  /** Return true if this ClusterAutoscalingRecommendationAllocation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationAllocation clusterAutoscalingRecommendationAllocation =
        (ClusterAutoscalingRecommendationAllocation) o;
    return Objects.equals(
            this.alternateInstanceTypes,
            clusterAutoscalingRecommendationAllocation.alternateInstanceTypes)
        && Objects.equals(
            this.capacityType, clusterAutoscalingRecommendationAllocation.capacityType)
        && Objects.equals(this.costPerHour, clusterAutoscalingRecommendationAllocation.costPerHour)
        && Objects.equals(
            this.instanceType, clusterAutoscalingRecommendationAllocation.instanceType)
        && Objects.equals(this.nodeCount, clusterAutoscalingRecommendationAllocation.nodeCount)
        && Objects.equals(
            this.performanceAdjustedCostPerHour,
            clusterAutoscalingRecommendationAllocation.performanceAdjustedCostPerHour)
        && Objects.equals(
            this.additionalProperties,
            clusterAutoscalingRecommendationAllocation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        alternateInstanceTypes,
        capacityType,
        costPerHour,
        instanceType,
        nodeCount,
        performanceAdjustedCostPerHour,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationAllocation {\n");
    sb.append("    alternateInstanceTypes: ")
        .append(toIndentedString(alternateInstanceTypes))
        .append("\n");
    sb.append("    capacityType: ").append(toIndentedString(capacityType)).append("\n");
    sb.append("    costPerHour: ").append(toIndentedString(costPerHour)).append("\n");
    sb.append("    instanceType: ").append(toIndentedString(instanceType)).append("\n");
    sb.append("    nodeCount: ").append(toIndentedString(nodeCount)).append("\n");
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
