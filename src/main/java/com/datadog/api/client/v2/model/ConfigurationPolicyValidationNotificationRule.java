/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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
 * The notification rule being created or updated, using the fields of the notification rules API.
 */
@JsonPropertyOrder({
  ConfigurationPolicyValidationNotificationRule.JSON_PROPERTY_CATEGORY,
  ConfigurationPolicyValidationNotificationRule.JSON_PROPERTY_CHANNEL_TYPE,
  ConfigurationPolicyValidationNotificationRule.JSON_PROPERTY_DELAY_MINUTES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyValidationNotificationRule {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private OnCallNotificationRuleCategory category = OnCallNotificationRuleCategory.HIGH_URGENCY;

  public static final String JSON_PROPERTY_CHANNEL_TYPE = "channel_type";
  private ConfigurationPolicyValidationChannelType channelType;

  public static final String JSON_PROPERTY_DELAY_MINUTES = "delay_minutes";
  private Long delayMinutes;

  public ConfigurationPolicyValidationNotificationRule() {}

  @JsonCreator
  public ConfigurationPolicyValidationNotificationRule(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          OnCallNotificationRuleCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_CHANNEL_TYPE)
          ConfigurationPolicyValidationChannelType channelType,
      @JsonProperty(required = true, value = JSON_PROPERTY_DELAY_MINUTES) Long delayMinutes) {
    this.category = category;
    this.unparsed |= !category.isValid();
    this.channelType = channelType;
    this.unparsed |= !channelType.isValid();
    this.delayMinutes = delayMinutes;
  }

  public ConfigurationPolicyValidationNotificationRule category(
      OnCallNotificationRuleCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * Specifies the category a notification rule will apply to
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OnCallNotificationRuleCategory getCategory() {
    return category;
  }

  public void setCategory(OnCallNotificationRuleCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public ConfigurationPolicyValidationNotificationRule channelType(
      ConfigurationPolicyValidationChannelType channelType) {
    this.channelType = channelType;
    this.unparsed |= !channelType.isValid();
    return this;
  }

  /**
   * The channel type of the notification rule being validated.
   *
   * @return channelType
   */
  @JsonProperty(JSON_PROPERTY_CHANNEL_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyValidationChannelType getChannelType() {
    return channelType;
  }

  public void setChannelType(ConfigurationPolicyValidationChannelType channelType) {
    if (!channelType.isValid()) {
      this.unparsed = true;
    }
    this.channelType = channelType;
  }

  public ConfigurationPolicyValidationNotificationRule delayMinutes(Long delayMinutes) {
    this.delayMinutes = delayMinutes;
    return this;
  }

  /**
   * Minutes before the notification is sent. minimum: 0
   *
   * @return delayMinutes
   */
  @JsonProperty(JSON_PROPERTY_DELAY_MINUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getDelayMinutes() {
    return delayMinutes;
  }

  public void setDelayMinutes(Long delayMinutes) {
    this.delayMinutes = delayMinutes;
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
   * @return ConfigurationPolicyValidationNotificationRule
   */
  @JsonAnySetter
  public ConfigurationPolicyValidationNotificationRule putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this ConfigurationPolicyValidationNotificationRule object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyValidationNotificationRule configurationPolicyValidationNotificationRule =
        (ConfigurationPolicyValidationNotificationRule) o;
    return Objects.equals(this.category, configurationPolicyValidationNotificationRule.category)
        && Objects.equals(
            this.channelType, configurationPolicyValidationNotificationRule.channelType)
        && Objects.equals(
            this.delayMinutes, configurationPolicyValidationNotificationRule.delayMinutes)
        && Objects.equals(
            this.additionalProperties,
            configurationPolicyValidationNotificationRule.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, channelType, delayMinutes, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyValidationNotificationRule {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    channelType: ").append(toIndentedString(channelType)).append("\n");
    sb.append("    delayMinutes: ").append(toIndentedString(delayMinutes)).append("\n");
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
