/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Details of a rule. */
@JsonPropertyOrder({
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_CATEGORY,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_CUSTOM,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_DESCRIPTION,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_ENABLED,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_LEVEL,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_NAME,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_OWNER,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_SCOPE_QUERY,
  OutcomesResponseIncludedRuleAttributes.JSON_PROPERTY_SCORECARD_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OutcomesResponseIncludedRuleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private String category;

  public static final String JSON_PROPERTY_CUSTOM = "custom";
  private Boolean custom;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_LEVEL = "level";
  private Integer level;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_OWNER = "owner";
  private String owner;

  public static final String JSON_PROPERTY_SCOPE_QUERY = "scope_query";
  private String scopeQuery;

  public static final String JSON_PROPERTY_SCORECARD_NAME = "scorecard_name";
  private String scorecardName;

  public OutcomesResponseIncludedRuleAttributes category(String category) {
    this.category = category;
    return this;
  }

  /**
   * The scorecard name to which this rule belongs. Use <code>scorecard_name</code> instead.
   *
   * @return category
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCategory() {
    return category;
  }

  @Deprecated
  public void setCategory(String category) {
    this.category = category;
  }

  public OutcomesResponseIncludedRuleAttributes custom(Boolean custom) {
    this.custom = custom;
    return this;
  }

  /**
   * Defines if the rule is a custom rule.
   *
   * @return custom
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getCustom() {
    return custom;
  }

  public void setCustom(Boolean custom) {
    this.custom = custom;
  }

  public OutcomesResponseIncludedRuleAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Explanation of the rule.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public OutcomesResponseIncludedRuleAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * If enabled, the rule is calculated as part of the score.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public OutcomesResponseIncludedRuleAttributes level(Integer level) {
    this.level = level;
    return this;
  }

  /**
   * The maturity level of the rule, from 1 to 3, or 0 when not set. maximum: 3
   *
   * @return level
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEVEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getLevel() {
    return level;
  }

  public void setLevel(Integer level) {
    this.level = level;
  }

  public OutcomesResponseIncludedRuleAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the rule.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public OutcomesResponseIncludedRuleAttributes owner(String owner) {
    this.owner = owner;
    return this;
  }

  /**
   * Handle of the team that owns the rule.
   *
   * @return owner
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OWNER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOwner() {
    return owner;
  }

  public void setOwner(String owner) {
    this.owner = owner;
  }

  public OutcomesResponseIncludedRuleAttributes scopeQuery(String scopeQuery) {
    this.scopeQuery = scopeQuery;
    return this;
  }

  /**
   * The legacy query that filters which entities this rule applies to.
   *
   * @return scopeQuery
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPE_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScopeQuery() {
    return scopeQuery;
  }

  @Deprecated
  public void setScopeQuery(String scopeQuery) {
    this.scopeQuery = scopeQuery;
  }

  public OutcomesResponseIncludedRuleAttributes scorecardName(String scorecardName) {
    this.scorecardName = scorecardName;
    return this;
  }

  /**
   * The scorecard name to which this rule must belong.
   *
   * @return scorecardName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCORECARD_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getScorecardName() {
    return scorecardName;
  }

  public void setScorecardName(String scorecardName) {
    this.scorecardName = scorecardName;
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
   * @return OutcomesResponseIncludedRuleAttributes
   */
  @JsonAnySetter
  public OutcomesResponseIncludedRuleAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this OutcomesResponseIncludedRuleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OutcomesResponseIncludedRuleAttributes outcomesResponseIncludedRuleAttributes =
        (OutcomesResponseIncludedRuleAttributes) o;
    return Objects.equals(this.category, outcomesResponseIncludedRuleAttributes.category)
        && Objects.equals(this.custom, outcomesResponseIncludedRuleAttributes.custom)
        && Objects.equals(this.description, outcomesResponseIncludedRuleAttributes.description)
        && Objects.equals(this.enabled, outcomesResponseIncludedRuleAttributes.enabled)
        && Objects.equals(this.level, outcomesResponseIncludedRuleAttributes.level)
        && Objects.equals(this.name, outcomesResponseIncludedRuleAttributes.name)
        && Objects.equals(this.owner, outcomesResponseIncludedRuleAttributes.owner)
        && Objects.equals(this.scopeQuery, outcomesResponseIncludedRuleAttributes.scopeQuery)
        && Objects.equals(this.scorecardName, outcomesResponseIncludedRuleAttributes.scorecardName)
        && Objects.equals(
            this.additionalProperties, outcomesResponseIncludedRuleAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        custom,
        description,
        enabled,
        level,
        name,
        owner,
        scopeQuery,
        scorecardName,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OutcomesResponseIncludedRuleAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    custom: ").append(toIndentedString(custom)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    level: ").append(toIndentedString(level)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    scopeQuery: ").append(toIndentedString(scopeQuery)).append("\n");
    sb.append("    scorecardName: ").append(toIndentedString(scorecardName)).append("\n");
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
