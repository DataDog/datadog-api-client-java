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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Cloud SIEM-specific scoring data for the entity. */
@JsonPropertyOrder({
  EntityRiskContributorsCustom.JSON_PROPERTY_CONTRIBUTORS,
  EntityRiskContributorsCustom.JSON_PROPERTY_SCORE_MODIFIERS,
  EntityRiskContributorsCustom.JSON_PROPERTY_STATS_BY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskContributorsCustom {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTRIBUTORS = "contributors";
  private List<EntityRiskContributor> contributors = new ArrayList<>();

  public static final String JSON_PROPERTY_SCORE_MODIFIERS = "score_modifiers";
  private List<EntityRiskScoreModifier> scoreModifiers = null;

  public static final String JSON_PROPERTY_STATS_BY_TYPE = "stats_by_type";
  private List<EntityRiskContributorTypeStats> statsByType = new ArrayList<>();

  public EntityRiskContributorsCustom() {}

  @JsonCreator
  public EntityRiskContributorsCustom(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTRIBUTORS)
          List<EntityRiskContributor> contributors,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATS_BY_TYPE)
          List<EntityRiskContributorTypeStats> statsByType) {
    this.contributors = contributors;
    for (EntityRiskContributor item : contributors) {
      this.unparsed |= item.unparsed;
    }
    this.statsByType = statsByType;
    for (EntityRiskContributorTypeStats item : statsByType) {
      this.unparsed |= item.unparsed;
    }
  }

  public EntityRiskContributorsCustom contributors(List<EntityRiskContributor> contributors) {
    this.contributors = contributors;
    for (EntityRiskContributor item : contributors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public EntityRiskContributorsCustom addContributorsItem(EntityRiskContributor contributorsItem) {
    this.contributors.add(contributorsItem);
    this.unparsed |= contributorsItem.unparsed;
    return this;
  }

  /**
   * Top contributors across all types, selected by score impact. The <code>sort</code> parameter
   * controls their order. Detection-rule contributors are grouped by rule ID, rule title, and
   * severity, so a single rule may produce multiple entries at different severities.
   *
   * @return contributors
   */
  @JsonProperty(JSON_PROPERTY_CONTRIBUTORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EntityRiskContributor> getContributors() {
    return contributors;
  }

  public void setContributors(List<EntityRiskContributor> contributors) {
    this.contributors = contributors;
    if (contributors != null) {
      for (EntityRiskContributor item : contributors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public EntityRiskContributorsCustom scoreModifiers(List<EntityRiskScoreModifier> scoreModifiers) {
    this.scoreModifiers = scoreModifiers;
    if (scoreModifiers != null) {
      for (EntityRiskScoreModifier item : scoreModifiers) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public EntityRiskContributorsCustom addScoreModifiersItem(
      EntityRiskScoreModifier scoreModifiersItem) {
    if (this.scoreModifiers == null) {
      this.scoreModifiers = new ArrayList<>();
    }
    this.scoreModifiers.add(scoreModifiersItem);
    this.unparsed |= scoreModifiersItem.unparsed;
    return this;
  }

  /**
   * Entity-level modifiers applied to the risk score.
   *
   * @return scoreModifiers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCORE_MODIFIERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<EntityRiskScoreModifier> getScoreModifiers() {
    return scoreModifiers;
  }

  public void setScoreModifiers(List<EntityRiskScoreModifier> scoreModifiers) {
    this.scoreModifiers = scoreModifiers;
    if (scoreModifiers != null) {
      for (EntityRiskScoreModifier item : scoreModifiers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public EntityRiskContributorsCustom statsByType(
      List<EntityRiskContributorTypeStats> statsByType) {
    this.statsByType = statsByType;
    for (EntityRiskContributorTypeStats item : statsByType) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public EntityRiskContributorsCustom addStatsByTypeItem(
      EntityRiskContributorTypeStats statsByTypeItem) {
    this.statsByType.add(statsByTypeItem);
    this.unparsed |= statsByTypeItem.unparsed;
    return this;
  }

  /**
   * Per-type composition of the entity's risk score.
   *
   * @return statsByType
   */
  @JsonProperty(JSON_PROPERTY_STATS_BY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EntityRiskContributorTypeStats> getStatsByType() {
    return statsByType;
  }

  public void setStatsByType(List<EntityRiskContributorTypeStats> statsByType) {
    this.statsByType = statsByType;
    if (statsByType != null) {
      for (EntityRiskContributorTypeStats item : statsByType) {
        this.unparsed |= item.unparsed;
      }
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
   * @return EntityRiskContributorsCustom
   */
  @JsonAnySetter
  public EntityRiskContributorsCustom putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EntityRiskContributorsCustom object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EntityRiskContributorsCustom entityRiskContributorsCustom = (EntityRiskContributorsCustom) o;
    return Objects.equals(this.contributors, entityRiskContributorsCustom.contributors)
        && Objects.equals(this.scoreModifiers, entityRiskContributorsCustom.scoreModifiers)
        && Objects.equals(this.statsByType, entityRiskContributorsCustom.statsByType)
        && Objects.equals(
            this.additionalProperties, entityRiskContributorsCustom.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contributors, scoreModifiers, statsByType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EntityRiskContributorsCustom {\n");
    sb.append("    contributors: ").append(toIndentedString(contributors)).append("\n");
    sb.append("    scoreModifiers: ").append(toIndentedString(scoreModifiers)).append("\n");
    sb.append("    statsByType: ").append(toIndentedString(statsByType)).append("\n");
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
