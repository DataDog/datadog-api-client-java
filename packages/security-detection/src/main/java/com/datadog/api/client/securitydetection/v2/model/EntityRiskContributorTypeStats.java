/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** Aggregated statistics for one contributor type. */
@JsonPropertyOrder({
  EntityRiskContributorTypeStats.JSON_PROPERTY_COUNT,
  EntityRiskContributorTypeStats.JSON_PROPERTY_ELEMENT_TYPE,
  EntityRiskContributorTypeStats.JSON_PROPERTY_RISK_SCORE,
  EntityRiskContributorTypeStats.JSON_PROPERTY_RULE_COUNT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskContributorTypeStats {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_ELEMENT_TYPE = "element_type";
  private EntityRiskContributorStatsElementType elementType;

  public static final String JSON_PROPERTY_RISK_SCORE = "risk_score";
  private Double riskScore;

  public static final String JSON_PROPERTY_RULE_COUNT = "rule_count";
  private Long ruleCount;

  public EntityRiskContributorTypeStats() {}

  @JsonCreator
  public EntityRiskContributorTypeStats(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_ELEMENT_TYPE)
          EntityRiskContributorStatsElementType elementType,
      @JsonProperty(required = true, value = JSON_PROPERTY_RISK_SCORE) Double riskScore) {
    this.count = count;
    this.elementType = elementType;
    this.unparsed |= !elementType.isValid();
    this.riskScore = riskScore;
  }

  public EntityRiskContributorTypeStats count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of elements counted for this type. For <code>signals</code> this is the number of signal
   * firings.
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

  public EntityRiskContributorTypeStats elementType(
      EntityRiskContributorStatsElementType elementType) {
    this.elementType = elementType;
    this.unparsed |= !elementType.isValid();
    return this;
  }

  /**
   * The contributor type these statistics describe.
   *
   * @return elementType
   */
  @JsonProperty(JSON_PROPERTY_ELEMENT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EntityRiskContributorStatsElementType getElementType() {
    return elementType;
  }

  public void setElementType(EntityRiskContributorStatsElementType elementType) {
    if (!elementType.isValid()) {
      this.unparsed = true;
    }
    this.elementType = elementType;
  }

  public EntityRiskContributorTypeStats riskScore(Double riskScore) {
    this.riskScore = riskScore;
    return this;
  }

  /**
   * Total risk score contributed by this type.
   *
   * @return riskScore
   */
  @JsonProperty(JSON_PROPERTY_RISK_SCORE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getRiskScore() {
    return riskScore;
  }

  public void setRiskScore(Double riskScore) {
    this.riskScore = riskScore;
  }

  public EntityRiskContributorTypeStats ruleCount(Long ruleCount) {
    this.ruleCount = ruleCount;
    return this;
  }

  /**
   * Number of distinct detection rules. Only set when <code>element_type</code> is <code>signals
   * </code>.
   *
   * @return ruleCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getRuleCount() {
    return ruleCount;
  }

  public void setRuleCount(Long ruleCount) {
    this.ruleCount = ruleCount;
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
   * @return EntityRiskContributorTypeStats
   */
  @JsonAnySetter
  public EntityRiskContributorTypeStats putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EntityRiskContributorTypeStats object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EntityRiskContributorTypeStats entityRiskContributorTypeStats =
        (EntityRiskContributorTypeStats) o;
    return Objects.equals(this.count, entityRiskContributorTypeStats.count)
        && Objects.equals(this.elementType, entityRiskContributorTypeStats.elementType)
        && Objects.equals(this.riskScore, entityRiskContributorTypeStats.riskScore)
        && Objects.equals(this.ruleCount, entityRiskContributorTypeStats.ruleCount)
        && Objects.equals(
            this.additionalProperties, entityRiskContributorTypeStats.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(count, elementType, riskScore, ruleCount, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EntityRiskContributorTypeStats {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    elementType: ").append(toIndentedString(elementType)).append("\n");
    sb.append("    riskScore: ").append(toIndentedString(riskScore)).append("\n");
    sb.append("    ruleCount: ").append(toIndentedString(ruleCount)).append("\n");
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
