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
 * The notification requirement. A responder satisfies it with at least one notification rule for
 * <code>urgency</code> that uses <code>channel</code> and notifies within <code>max_delay_minutes
 * </code>.
 */
@JsonPropertyOrder({
  ConfigurationPolicyScope.JSON_PROPERTY_CHANNEL,
  ConfigurationPolicyScope.JSON_PROPERTY_MAX_DELAY_MINUTES,
  ConfigurationPolicyScope.JSON_PROPERTY_URGENCY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyScope {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CHANNEL = "channel";
  private ConfigurationPolicyChannel channel;

  public static final String JSON_PROPERTY_MAX_DELAY_MINUTES = "max_delay_minutes";
  private Long maxDelayMinutes;

  public static final String JSON_PROPERTY_URGENCY = "urgency";
  private ConfigurationPolicyUrgency urgency;

  public ConfigurationPolicyScope() {}

  @JsonCreator
  public ConfigurationPolicyScope(
      @JsonProperty(required = true, value = JSON_PROPERTY_CHANNEL)
          ConfigurationPolicyChannel channel,
      @JsonProperty(required = true, value = JSON_PROPERTY_MAX_DELAY_MINUTES) Long maxDelayMinutes,
      @JsonProperty(required = true, value = JSON_PROPERTY_URGENCY)
          ConfigurationPolicyUrgency urgency) {
    this.channel = channel;
    this.unparsed |= !channel.isValid();
    this.maxDelayMinutes = maxDelayMinutes;
    this.urgency = urgency;
    this.unparsed |= !urgency.isValid();
  }

  public ConfigurationPolicyScope channel(ConfigurationPolicyChannel channel) {
    this.channel = channel;
    this.unparsed |= !channel.isValid();
    return this;
  }

  /**
   * The notification channel a responder must use to satisfy the configuration policy. <code>any
   * </code> accepts every channel.
   *
   * @return channel
   */
  @JsonProperty(JSON_PROPERTY_CHANNEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyChannel getChannel() {
    return channel;
  }

  public void setChannel(ConfigurationPolicyChannel channel) {
    if (!channel.isValid()) {
      this.unparsed = true;
    }
    this.channel = channel;
  }

  public ConfigurationPolicyScope maxDelayMinutes(Long maxDelayMinutes) {
    this.maxDelayMinutes = maxDelayMinutes;
    return this;
  }

  /**
   * The maximum delay, in minutes, before the responder is notified. <code>0</code> requires an
   * immediate notification. minimum: 0
   *
   * @return maxDelayMinutes
   */
  @JsonProperty(JSON_PROPERTY_MAX_DELAY_MINUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxDelayMinutes() {
    return maxDelayMinutes;
  }

  public void setMaxDelayMinutes(Long maxDelayMinutes) {
    this.maxDelayMinutes = maxDelayMinutes;
  }

  public ConfigurationPolicyScope urgency(ConfigurationPolicyUrgency urgency) {
    this.urgency = urgency;
    this.unparsed |= !urgency.isValid();
    return this;
  }

  /**
   * The page urgency the configuration policy applies to.
   *
   * @return urgency
   */
  @JsonProperty(JSON_PROPERTY_URGENCY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyUrgency getUrgency() {
    return urgency;
  }

  public void setUrgency(ConfigurationPolicyUrgency urgency) {
    if (!urgency.isValid()) {
      this.unparsed = true;
    }
    this.urgency = urgency;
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
   * @return ConfigurationPolicyScope
   */
  @JsonAnySetter
  public ConfigurationPolicyScope putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ConfigurationPolicyScope object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyScope configurationPolicyScope = (ConfigurationPolicyScope) o;
    return Objects.equals(this.channel, configurationPolicyScope.channel)
        && Objects.equals(this.maxDelayMinutes, configurationPolicyScope.maxDelayMinutes)
        && Objects.equals(this.urgency, configurationPolicyScope.urgency)
        && Objects.equals(this.additionalProperties, configurationPolicyScope.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(channel, maxDelayMinutes, urgency, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyScope {\n");
    sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
    sb.append("    maxDelayMinutes: ").append(toIndentedString(maxDelayMinutes)).append("\n");
    sb.append("    urgency: ").append(toIndentedString(urgency)).append("\n");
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
