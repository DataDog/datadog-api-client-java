/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.monitors.v2.model;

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

/** Additional options for the monitor notification rule. */
@JsonPropertyOrder({MonitorNotificationRuleOptions.JSON_PROPERTY_IS_THREADED})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MonitorNotificationRuleOptions {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_THREADED = "is_threaded";
  private Boolean isThreaded;

  public MonitorNotificationRuleOptions() {}

  @JsonCreator
  public MonitorNotificationRuleOptions(
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_THREADED) Boolean isThreaded) {
    this.isThreaded = isThreaded;
  }

  public MonitorNotificationRuleOptions isThreaded(Boolean isThreaded) {
    this.isThreaded = isThreaded;
    return this;
  }

  /**
   * Whether notifications from this rule are threaded. When <code>true</code>, Datadog posts
   * follow-up notifications for the same monitor alert cycle as replies in a single thread.
   * Supported chat integrations are Slack, Microsoft Teams, and Google Chat. Threading is not
   * supported on Datadog for Government sites (US1-FED and US2-FED). Defaults to <code>false</code>
   * (not threaded) when <code>rule_options</code> is omitted. Cannot be <code>true</code> when
   * <code>bundle_config</code> is set.
   *
   * @return isThreaded
   */
  @JsonProperty(JSON_PROPERTY_IS_THREADED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsThreaded() {
    return isThreaded;
  }

  public void setIsThreaded(Boolean isThreaded) {
    this.isThreaded = isThreaded;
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
   * @return MonitorNotificationRuleOptions
   */
  @JsonAnySetter
  public MonitorNotificationRuleOptions putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MonitorNotificationRuleOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MonitorNotificationRuleOptions monitorNotificationRuleOptions =
        (MonitorNotificationRuleOptions) o;
    return Objects.equals(this.isThreaded, monitorNotificationRuleOptions.isThreaded)
        && Objects.equals(
            this.additionalProperties, monitorNotificationRuleOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isThreaded, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MonitorNotificationRuleOptions {\n");
    sb.append("    isThreaded: ").append(toIndentedString(isThreaded)).append("\n");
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
