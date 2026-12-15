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

/** Cloud SIEM-specific scoring fields for a single contributor. */
@JsonPropertyOrder({
  EntityRiskContributorCustom.JSON_PROPERTY_COUNTED_FIRINGS,
  EntityRiskContributorCustom.JSON_PROPERTY_LOG_SOURCES,
  EntityRiskContributorCustom.JSON_PROPERTY_SCORE_CONTRIBUTION,
  EntityRiskContributorCustom.JSON_PROPERTY_TOTAL_FIRINGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EntityRiskContributorCustom {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNTED_FIRINGS = "counted_firings";
  private Long countedFirings;

  public static final String JSON_PROPERTY_LOG_SOURCES = "log_sources";
  private List<String> logSources = null;

  public static final String JSON_PROPERTY_SCORE_CONTRIBUTION = "score_contribution";
  private EntityRiskScoreContribution scoreContribution;

  public static final String JSON_PROPERTY_TOTAL_FIRINGS = "total_firings";
  private Long totalFirings;

  public EntityRiskContributorCustom() {}

  @JsonCreator
  public EntityRiskContributorCustom(
      @JsonProperty(required = true, value = JSON_PROPERTY_SCORE_CONTRIBUTION)
          EntityRiskScoreContribution scoreContribution) {
    this.scoreContribution = scoreContribution;
    this.unparsed |= scoreContribution.unparsed;
  }

  public EntityRiskContributorCustom countedFirings(Long countedFirings) {
    this.countedFirings = countedFirings;
    return this;
  }

  /**
   * Number of firings that counted toward the score. Only set for detection-rule contributors.
   *
   * @return countedFirings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COUNTED_FIRINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getCountedFirings() {
    return countedFirings;
  }

  public void setCountedFirings(Long countedFirings) {
    this.countedFirings = countedFirings;
  }

  public EntityRiskContributorCustom logSources(List<String> logSources) {
    this.logSources = logSources;
    return this;
  }

  public EntityRiskContributorCustom addLogSourcesItem(String logSourcesItem) {
    if (this.logSources == null) {
      this.logSources = new ArrayList<>();
    }
    this.logSources.add(logSourcesItem);
    return this;
  }

  /**
   * Log sources evaluated by the detection rule. Only set for detection-rule contributors.
   *
   * @return logSources
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOG_SOURCES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getLogSources() {
    return logSources;
  }

  public void setLogSources(List<String> logSources) {
    this.logSources = logSources;
  }

  public EntityRiskContributorCustom scoreContribution(
      EntityRiskScoreContribution scoreContribution) {
    this.scoreContribution = scoreContribution;
    this.unparsed |= scoreContribution.unparsed;
    return this;
  }

  /**
   * How a contributor or modifier affects the risk score.
   *
   * @return scoreContribution
   */
  @JsonProperty(JSON_PROPERTY_SCORE_CONTRIBUTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EntityRiskScoreContribution getScoreContribution() {
    return scoreContribution;
  }

  public void setScoreContribution(EntityRiskScoreContribution scoreContribution) {
    this.scoreContribution = scoreContribution;
    if (scoreContribution != null) {
      this.unparsed |= scoreContribution.unparsed;
    }
  }

  public EntityRiskContributorCustom totalFirings(Long totalFirings) {
    this.totalFirings = totalFirings;
    return this;
  }

  /**
   * Total number of times the rule fired. Only set for detection-rule contributors.
   *
   * @return totalFirings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOTAL_FIRINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getTotalFirings() {
    return totalFirings;
  }

  public void setTotalFirings(Long totalFirings) {
    this.totalFirings = totalFirings;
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
   * @return EntityRiskContributorCustom
   */
  @JsonAnySetter
  public EntityRiskContributorCustom putAdditionalProperty(String key, Object value) {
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

  /** Return true if this EntityRiskContributorCustom object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EntityRiskContributorCustom entityRiskContributorCustom = (EntityRiskContributorCustom) o;
    return Objects.equals(this.countedFirings, entityRiskContributorCustom.countedFirings)
        && Objects.equals(this.logSources, entityRiskContributorCustom.logSources)
        && Objects.equals(this.scoreContribution, entityRiskContributorCustom.scoreContribution)
        && Objects.equals(this.totalFirings, entityRiskContributorCustom.totalFirings)
        && Objects.equals(
            this.additionalProperties, entityRiskContributorCustom.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        countedFirings, logSources, scoreContribution, totalFirings, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EntityRiskContributorCustom {\n");
    sb.append("    countedFirings: ").append(toIndentedString(countedFirings)).append("\n");
    sb.append("    logSources: ").append(toIndentedString(logSources)).append("\n");
    sb.append("    scoreContribution: ").append(toIndentedString(scoreContribution)).append("\n");
    sb.append("    totalFirings: ").append(toIndentedString(totalFirings)).append("\n");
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
