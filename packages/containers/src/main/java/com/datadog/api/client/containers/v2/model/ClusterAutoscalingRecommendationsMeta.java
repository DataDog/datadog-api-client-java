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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Metadata shared by all recommendations in the response. */
@JsonPropertyOrder({
  ClusterAutoscalingRecommendationsMeta.JSON_PROPERTY_GENERATED_AT,
  ClusterAutoscalingRecommendationsMeta.JSON_PROPERTY_RECOMMENDATION_VERSION,
  ClusterAutoscalingRecommendationsMeta.JSON_PROPERTY_STALE,
  ClusterAutoscalingRecommendationsMeta.JSON_PROPERTY_TOTALS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ClusterAutoscalingRecommendationsMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GENERATED_AT = "generated_at";
  private OffsetDateTime generatedAt;

  public static final String JSON_PROPERTY_RECOMMENDATION_VERSION = "recommendation_version";
  private UUID recommendationVersion;

  public static final String JSON_PROPERTY_STALE = "stale";
  private Boolean stale;

  public static final String JSON_PROPERTY_TOTALS = "totals";
  private ClusterAutoscalingRecommendationTotals totals;

  public ClusterAutoscalingRecommendationsMeta() {}

  @JsonCreator
  public ClusterAutoscalingRecommendationsMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_GENERATED_AT) OffsetDateTime generatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECOMMENDATION_VERSION)
          UUID recommendationVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_STALE) Boolean stale,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTALS)
          ClusterAutoscalingRecommendationTotals totals) {
    this.generatedAt = generatedAt;
    this.recommendationVersion = recommendationVersion;
    this.stale = stale;
    this.totals = totals;
    this.unparsed |= totals.unparsed;
  }

  public ClusterAutoscalingRecommendationsMeta generatedAt(OffsetDateTime generatedAt) {
    this.generatedAt = generatedAt;
    return this;
  }

  /**
   * The time at which the recommendations were generated.
   *
   * @return generatedAt
   */
  @JsonProperty(JSON_PROPERTY_GENERATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getGeneratedAt() {
    return generatedAt;
  }

  public void setGeneratedAt(OffsetDateTime generatedAt) {
    this.generatedAt = generatedAt;
  }

  public ClusterAutoscalingRecommendationsMeta recommendationVersion(UUID recommendationVersion) {
    this.recommendationVersion = recommendationVersion;
    return this;
  }

  /**
   * An opaque UUID identifying the recommendation run.
   *
   * @return recommendationVersion
   */
  @JsonProperty(JSON_PROPERTY_RECOMMENDATION_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRecommendationVersion() {
    return recommendationVersion;
  }

  public void setRecommendationVersion(UUID recommendationVersion) {
    this.recommendationVersion = recommendationVersion;
  }

  public ClusterAutoscalingRecommendationsMeta stale(Boolean stale) {
    this.stale = stale;
    return this;
  }

  /**
   * If <code>true</code>, the latest run failed and the response contains the most recent
   * successful recommendations.
   *
   * @return stale
   */
  @JsonProperty(JSON_PROPERTY_STALE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getStale() {
    return stale;
  }

  public void setStale(Boolean stale) {
    this.stale = stale;
  }

  public ClusterAutoscalingRecommendationsMeta totals(
      ClusterAutoscalingRecommendationTotals totals) {
    this.totals = totals;
    this.unparsed |= totals.unparsed;
    return this;
  }

  /**
   * Hourly cost totals across all returned node pools.
   *
   * @return totals
   */
  @JsonProperty(JSON_PROPERTY_TOTALS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ClusterAutoscalingRecommendationTotals getTotals() {
    return totals;
  }

  public void setTotals(ClusterAutoscalingRecommendationTotals totals) {
    this.totals = totals;
    if (totals != null) {
      this.unparsed |= totals.unparsed;
    }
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
   * @return ClusterAutoscalingRecommendationsMeta
   */
  @JsonAnySetter
  public ClusterAutoscalingRecommendationsMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ClusterAutoscalingRecommendationsMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ClusterAutoscalingRecommendationsMeta clusterAutoscalingRecommendationsMeta =
        (ClusterAutoscalingRecommendationsMeta) o;
    return Objects.equals(this.generatedAt, clusterAutoscalingRecommendationsMeta.generatedAt)
        && Objects.equals(
            this.recommendationVersion, clusterAutoscalingRecommendationsMeta.recommendationVersion)
        && Objects.equals(this.stale, clusterAutoscalingRecommendationsMeta.stale)
        && Objects.equals(this.totals, clusterAutoscalingRecommendationsMeta.totals)
        && Objects.equals(
            this.additionalProperties, clusterAutoscalingRecommendationsMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(generatedAt, recommendationVersion, stale, totals, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ClusterAutoscalingRecommendationsMeta {\n");
    sb.append("    generatedAt: ").append(toIndentedString(generatedAt)).append("\n");
    sb.append("    recommendationVersion: ")
        .append(toIndentedString(recommendationVersion))
        .append("\n");
    sb.append("    stale: ").append(toIndentedString(stale)).append("\n");
    sb.append("    totals: ").append(toIndentedString(totals)).append("\n");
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
