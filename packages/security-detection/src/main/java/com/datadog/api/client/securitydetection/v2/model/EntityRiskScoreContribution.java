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

/** How a contributor or modifier affects the risk score. */
@JsonPropertyOrder({
  EntityRiskScoreContribution.JSON_PROPERTY_SCORE_IMPACT,
  EntityRiskScoreContribution.JSON_PROPERTY_TYPE,
  EntityRiskScoreContribution.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskScoreContribution {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_SCORE_IMPACT = "score_impact";
  private Double scoreImpact;

  public static final String JSON_PROPERTY_TYPE = "type";
  private EntityRiskScoreContributionType type;

  public static final String JSON_PROPERTY_VALUE = "value";
  private Double value;

  public EntityRiskScoreContribution() {}

  @JsonCreator
  public EntityRiskScoreContribution(
      @JsonProperty(required = true, value = JSON_PROPERTY_SCORE_IMPACT) Double scoreImpact,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EntityRiskScoreContributionType type) {
    this.scoreImpact = scoreImpact;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EntityRiskScoreContribution scoreImpact(Double scoreImpact) {
    this.scoreImpact = scoreImpact;
    return this;
  }

  /**
   * The resulting impact on the risk score.
   *
   * @return scoreImpact
   */
  @JsonProperty(JSON_PROPERTY_SCORE_IMPACT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getScoreImpact() {
    return scoreImpact;
  }

  public void setScoreImpact(Double scoreImpact) {
    this.scoreImpact = scoreImpact;
  }

  public EntityRiskScoreContribution type(EntityRiskScoreContributionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Whether the contribution is applied as points or as a multiplier.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EntityRiskScoreContributionType getType() {
    return type;
  }

  public void setType(EntityRiskScoreContributionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public EntityRiskScoreContribution value(Double value) {
    this.value = value;
    return this;
  }

  /**
   * The raw multiplier value, not its effect on the score. Only set for multiplier contributions,
   * and never for the <code>rule_diversity</code> modifier.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getValue() {
    return value;
  }

  public void setValue(Double value) {
    this.value = value;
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
   * @return EntityRiskScoreContribution
   */
  @JsonAnySetter
  public EntityRiskScoreContribution putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EntityRiskScoreContribution object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EntityRiskScoreContribution entityRiskScoreContribution = (EntityRiskScoreContribution) o;
    return Objects.equals(this.scoreImpact, entityRiskScoreContribution.scoreImpact)
        && Objects.equals(this.type, entityRiskScoreContribution.type)
        && Objects.equals(this.value, entityRiskScoreContribution.value)
        && Objects.equals(
            this.additionalProperties, entityRiskScoreContribution.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(scoreImpact, type, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EntityRiskScoreContribution {\n");
    sb.append("    scoreImpact: ").append(toIndentedString(scoreImpact)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
