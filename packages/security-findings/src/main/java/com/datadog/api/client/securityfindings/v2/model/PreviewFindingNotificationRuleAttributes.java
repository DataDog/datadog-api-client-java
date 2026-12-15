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

/** The attributes of the notification rule preview request. */
@JsonPropertyOrder({
  PreviewFindingNotificationRuleAttributes.JSON_PROPERTY_AGGREGATION,
  PreviewFindingNotificationRuleAttributes.JSON_PROPERTY_NAME,
  PreviewFindingNotificationRuleAttributes.JSON_PROPERTY_ROUTING,
  PreviewFindingNotificationRuleAttributes.JSON_PROPERTY_RULE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class PreviewFindingNotificationRuleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATION = "aggregation";
  private FindingNotificationRuleAggregation aggregation;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ROUTING = "routing";
  private FindingNotificationRuleRouting routing;

  public static final String JSON_PROPERTY_RULE = "rule";
  private FindingNotificationRuleScope rule;

  public PreviewFindingNotificationRuleAttributes() {}

  @JsonCreator
  public PreviewFindingNotificationRuleAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATION)
          FindingNotificationRuleAggregation aggregation,
      @JsonProperty(required = true, value = JSON_PROPERTY_ROUTING)
          FindingNotificationRuleRouting routing,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE)
          FindingNotificationRuleScope rule) {
    this.aggregation = aggregation;
    this.unparsed |= aggregation.unparsed;
    this.routing = routing;
    this.unparsed |= routing.unparsed;
    this.rule = rule;
    this.unparsed |= rule.unparsed;
  }

  public PreviewFindingNotificationRuleAttributes aggregation(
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

  public PreviewFindingNotificationRuleAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name used for the test notification. When omitted or blank, a name is generated.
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

  public PreviewFindingNotificationRuleAttributes routing(FindingNotificationRuleRouting routing) {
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

  public PreviewFindingNotificationRuleAttributes rule(FindingNotificationRuleScope rule) {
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
   * @return PreviewFindingNotificationRuleAttributes
   */
  @JsonAnySetter
  public PreviewFindingNotificationRuleAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this PreviewFindingNotificationRuleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PreviewFindingNotificationRuleAttributes previewFindingNotificationRuleAttributes =
        (PreviewFindingNotificationRuleAttributes) o;
    return Objects.equals(this.aggregation, previewFindingNotificationRuleAttributes.aggregation)
        && Objects.equals(this.name, previewFindingNotificationRuleAttributes.name)
        && Objects.equals(this.routing, previewFindingNotificationRuleAttributes.routing)
        && Objects.equals(this.rule, previewFindingNotificationRuleAttributes.rule)
        && Objects.equals(
            this.additionalProperties,
            previewFindingNotificationRuleAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregation, name, routing, rule, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PreviewFindingNotificationRuleAttributes {\n");
    sb.append("    aggregation: ").append(toIndentedString(aggregation)).append("\n");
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
