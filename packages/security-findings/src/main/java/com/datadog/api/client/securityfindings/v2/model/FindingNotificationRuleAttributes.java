/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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

/** The attributes of the notification rule. */
@JsonPropertyOrder({
  FindingNotificationRuleAttributes.JSON_PROPERTY_AGGREGATION,
  FindingNotificationRuleAttributes.JSON_PROPERTY_CREATED_AT,
  FindingNotificationRuleAttributes.JSON_PROPERTY_CREATED_BY,
  FindingNotificationRuleAttributes.JSON_PROPERTY_ENABLED,
  FindingNotificationRuleAttributes.JSON_PROPERTY_MODIFIED_AT,
  FindingNotificationRuleAttributes.JSON_PROPERTY_MODIFIED_BY,
  FindingNotificationRuleAttributes.JSON_PROPERTY_NAME,
  FindingNotificationRuleAttributes.JSON_PROPERTY_ROUTING,
  FindingNotificationRuleAttributes.JSON_PROPERTY_RULE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationRuleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATION = "aggregation";
  private FindingNotificationRuleAggregation aggregation;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private Long createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private FindingNotificationRuleUser createdBy;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private Long modifiedAt;

  public static final String JSON_PROPERTY_MODIFIED_BY = "modified_by";
  private FindingNotificationRuleUser modifiedBy;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ROUTING = "routing";
  private FindingNotificationRuleRouting routing;

  public static final String JSON_PROPERTY_RULE = "rule";
  private FindingNotificationRuleScope rule;

  public FindingNotificationRuleAttributes() {}

  @JsonCreator
  public FindingNotificationRuleAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATION)
          FindingNotificationRuleAggregation aggregation,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) Long createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY)
          FindingNotificationRuleUser createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) Long modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_BY)
          FindingNotificationRuleUser modifiedBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_ROUTING)
          FindingNotificationRuleRouting routing,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE)
          FindingNotificationRuleScope rule) {
    this.aggregation = aggregation;
    this.unparsed |= aggregation.unparsed;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.unparsed |= createdBy.unparsed;
    this.enabled = enabled;
    this.modifiedAt = modifiedAt;
    this.modifiedBy = modifiedBy;
    this.unparsed |= modifiedBy.unparsed;
    this.name = name;
    this.routing = routing;
    this.unparsed |= routing.unparsed;
    this.rule = rule;
    this.unparsed |= rule.unparsed;
  }

  public FindingNotificationRuleAttributes aggregation(
      FindingNotificationRuleAggregation aggregation) {
    this.aggregation = aggregation;
    this.unparsed |= aggregation.unparsed;
    return this;
  }

  /**
   * How the rule groups notifications. When the window is not <code>0</code>, all new findings
   * within the window are sent as one notification.
   *
   * @return aggregation
   */
  @JsonProperty(JSON_PROPERTY_AGGREGATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleAggregation getAggregation() {
    return aggregation;
  }

  public void setAggregation(FindingNotificationRuleAggregation aggregation) {
    this.aggregation = aggregation;
    if (aggregation != null) {
      this.unparsed |= aggregation.unparsed;
    }
  }

  public FindingNotificationRuleAttributes createdAt(Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * The Unix timestamp in milliseconds (UTC) when the notification rule was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Long createdAt) {
    this.createdAt = createdAt;
  }

  public FindingNotificationRuleAttributes createdBy(FindingNotificationRuleUser createdBy) {
    this.createdBy = createdBy;
    this.unparsed |= createdBy.unparsed;
    return this;
  }

  /**
   * The user who created or last modified the notification rule.
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleUser getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(FindingNotificationRuleUser createdBy) {
    this.createdBy = createdBy;
    if (createdBy != null) {
      this.unparsed |= createdBy.unparsed;
    }
  }

  public FindingNotificationRuleAttributes enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the notification rule is enabled. When <code>false</code>, the rule doesn't generate
   * notifications.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public FindingNotificationRuleAttributes modifiedAt(Long modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * The Unix timestamp in milliseconds (UTC) when the notification rule was last modified.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(Long modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public FindingNotificationRuleAttributes modifiedBy(FindingNotificationRuleUser modifiedBy) {
    this.modifiedBy = modifiedBy;
    this.unparsed |= modifiedBy.unparsed;
    return this;
  }

  /**
   * The user who created or last modified the notification rule.
   *
   * @return modifiedBy
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleUser getModifiedBy() {
    return modifiedBy;
  }

  public void setModifiedBy(FindingNotificationRuleUser modifiedBy) {
    this.modifiedBy = modifiedBy;
    if (modifiedBy != null) {
      this.unparsed |= modifiedBy.unparsed;
    }
  }

  public FindingNotificationRuleAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the notification rule.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public FindingNotificationRuleAttributes routing(FindingNotificationRuleRouting routing) {
    this.routing = routing;
    this.unparsed |= routing.unparsed;
    return this;
  }

  /**
   * The routing configuration for the notification rule: either manual routing with the targets to
   * notify, or dynamic routing with a fallback target.
   *
   * @return routing
   */
  @JsonProperty(JSON_PROPERTY_ROUTING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleRouting getRouting() {
    return routing;
  }

  public void setRouting(FindingNotificationRuleRouting routing) {
    this.routing = routing;
    if (routing != null) {
      this.unparsed |= routing.unparsed;
    }
  }

  public FindingNotificationRuleAttributes rule(FindingNotificationRuleScope rule) {
    this.rule = rule;
    this.unparsed |= rule.unparsed;
    return this;
  }

  /**
   * The findings the rule sends notifications for, by finding types and an optional search query.
   *
   * @return rule
   */
  @JsonProperty(JSON_PROPERTY_RULE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleScope getRule() {
    return rule;
  }

  public void setRule(FindingNotificationRuleScope rule) {
    this.rule = rule;
    if (rule != null) {
      this.unparsed |= rule.unparsed;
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
   * @return FindingNotificationRuleAttributes
   */
  @JsonAnySetter
  public FindingNotificationRuleAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FindingNotificationRuleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationRuleAttributes findingNotificationRuleAttributes =
        (FindingNotificationRuleAttributes) o;
    return Objects.equals(this.aggregation, findingNotificationRuleAttributes.aggregation)
        && Objects.equals(this.createdAt, findingNotificationRuleAttributes.createdAt)
        && Objects.equals(this.createdBy, findingNotificationRuleAttributes.createdBy)
        && Objects.equals(this.enabled, findingNotificationRuleAttributes.enabled)
        && Objects.equals(this.modifiedAt, findingNotificationRuleAttributes.modifiedAt)
        && Objects.equals(this.modifiedBy, findingNotificationRuleAttributes.modifiedBy)
        && Objects.equals(this.name, findingNotificationRuleAttributes.name)
        && Objects.equals(this.routing, findingNotificationRuleAttributes.routing)
        && Objects.equals(this.rule, findingNotificationRuleAttributes.rule)
        && Objects.equals(
            this.additionalProperties, findingNotificationRuleAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        aggregation,
        createdAt,
        createdBy,
        enabled,
        modifiedAt,
        modifiedBy,
        name,
        routing,
        rule,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationRuleAttributes {\n");
    sb.append("    aggregation: ").append(toIndentedString(aggregation)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    modifiedBy: ").append(toIndentedString(modifiedBy)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    routing: ").append(toIndentedString(routing)).append("\n");
    sb.append("    rule: ").append(toIndentedString(rule)).append("\n");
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
