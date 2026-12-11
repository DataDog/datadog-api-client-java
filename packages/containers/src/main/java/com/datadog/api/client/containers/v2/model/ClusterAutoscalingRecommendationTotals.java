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

/** Hourly cost totals across all returned node pools. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationTotals.JSON_PROPERTY_CURRENT_COST_PER_HOUR,
  ClusterAutoscalingRecommendationTotals.JSON_PROPERTY_RECOMMENDED_COST_PER_HOUR,
  ClusterAutoscalingRecommendationTotals.JSON_PROPERTY_SAVINGS_PER_HOUR
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationTotals {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CURRENT_COST_PER_HOUR = "current_cost_per_hour";
  private Double currentCostPerHour;

  public static final String JSON_PROPERTY_RECOMMENDED_COST_PER_HOUR = "recommended_cost_per_hour";
  private Double recommendedCostPerHour;

  public static final String JSON_PROPERTY_SAVINGS_PER_HOUR = "savings_per_hour";
  private Double savingsPerHour;

  public ClusterAutoscalingRecommendationTotals() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationTotals(
      @JsonProperty(required = true, value = JSON_PROPERTY_CURRENT_COST_PER_HOUR)
          Double currentCostPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECOMMENDED_COST_PER_HOUR)
          Double recommendedCostPerHour,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAVINGS_PER_HOUR)
          Double savingsPerHour) {
    this.currentCostPerHour = currentCostPerHour;
    this.recommendedCostPerHour = recommendedCostPerHour;
    this.savingsPerHour = savingsPerHour;
  }

  public ClusterAutoscalingRecommendationTotals currentCostPerHour(Double currentCostPerHour) {
    this.currentCostPerHour = currentCostPerHour;
    return this;
  }

  /**
   * Estimated hourly cost of the current configuration in US dollars.
   *
   * @return currentCostPerHour
   */
  @JsonProperty(JSON_PROPERTY_CURRENT_COST_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getCurrentCostPerHour() {
    return currentCostPerHour;
  }

  public void setCurrentCostPerHour(Double currentCostPerHour) {
    this.currentCostPerHour = currentCostPerHour;
  }

  public ClusterAutoscalingRecommendationTotals recommendedCostPerHour(
      Double recommendedCostPerHour) {
    this.recommendedCostPerHour = recommendedCostPerHour;
    return this;
  }

  /**
   * Estimated hourly cost of the recommended configuration in US dollars.
   *
   * @return recommendedCostPerHour
   */
  @JsonProperty(JSON_PROPERTY_RECOMMENDED_COST_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRecommendedCostPerHour() {
    return recommendedCostPerHour;
  }

  public void setRecommendedCostPerHour(Double recommendedCostPerHour) {
    this.recommendedCostPerHour = recommendedCostPerHour;
  }

  public ClusterAutoscalingRecommendationTotals savingsPerHour(Double savingsPerHour) {
    this.savingsPerHour = savingsPerHour;
    return this;
  }

  /**
   * Estimated hourly savings in US dollars.
   *
   * @return savingsPerHour
   */
  @JsonProperty(JSON_PROPERTY_SAVINGS_PER_HOUR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getSavingsPerHour() {
    return savingsPerHour;
  }

  public void setSavingsPerHour(Double savingsPerHour) {
    this.savingsPerHour = savingsPerHour;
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
   * @return ClusterAutoscalingRecommendationTotals
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationTotals putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ClusterAutoscalingRecommendationTotals object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationTotals clusterAutoscalingRecommendationTotals =
        (ClusterAutoscalingRecommendationTotals) o;
    return Objects.equals(
            this.currentCostPerHour, clusterAutoscalingRecommendationTotals.currentCostPerHour)
        && Objects.equals(
            this.recommendedCostPerHour,
            clusterAutoscalingRecommendationTotals.recommendedCostPerHour)
        && Objects.equals(
            this.savingsPerHour, clusterAutoscalingRecommendationTotals.savingsPerHour)
        && Objects.equals(
            this.additionalProperties, clusterAutoscalingRecommendationTotals.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        currentCostPerHour, recommendedCostPerHour, savingsPerHour, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationTotals {\n");
    sb.append("    currentCostPerHour: ").append(toIndentedString(currentCostPerHour)).append("\n");
    sb.append("    recommendedCostPerHour: ")
        .append(toIndentedString(recommendedCostPerHour))
        .append("\n");
    sb.append("    savingsPerHour: ").append(toIndentedString(savingsPerHour)).append("\n");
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
