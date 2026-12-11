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

/**
 * How the rule groups notifications. When the window is not <code>0</code>, all new findings within
 * the window are sent as one notification.
 */
@JsonPropertyOrder({FindingNotificationRuleAggregation.JSON_PROPERTY_WINDOW})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationRuleAggregation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_WINDOW = "window";
  private Long window;

  public FindingNotificationRuleAggregation() {}

  @JsonCreator
  public FindingNotificationRuleAggregation(
      @JsonProperty(required = true, value = JSON_PROPERTY_WINDOW) Long window) {
    this.window = window;
  }

  public FindingNotificationRuleAggregation window(Long window) {
    this.window = window;
    return this;
  }

  /**
   * The time window in milliseconds during which new findings are grouped into one notification.
   * <code>0</code> sends one notification per new finding. Any other value must be between <code>
   * 1800000</code> (30 minutes) and <code>1209600000</code> (14 days), both bounds included; values
   * between <code>1</code> and <code>1799999</code> are not supported. Must be <code>0</code> when
   * the routing mode is <code>dynamic</code>. minimum: 0 maximum: 1209600000
   *
   * @return window
   */
  @JsonProperty(JSON_PROPERTY_WINDOW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getWindow() {
    return window;
  }

  public void setWindow(Long window) {
    this.window = window;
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
   * @return FindingNotificationRuleAggregation
   */
  @JsonAnySetter
  public FindingNotificationRuleAggregation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FindingNotificationRuleAggregation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationRuleAggregation findingNotificationRuleAggregation =
        (FindingNotificationRuleAggregation) o;
    return Objects.equals(this.window, findingNotificationRuleAggregation.window)
        && Objects.equals(
            this.additionalProperties, findingNotificationRuleAggregation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(window, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationRuleAggregation {\n");
    sb.append("    window: ").append(toIndentedString(window)).append("\n");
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
