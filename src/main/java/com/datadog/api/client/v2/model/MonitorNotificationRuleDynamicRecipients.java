/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Use dynamic recipients to route notifications to the owners of the team or service tagged on the
 * monitor alert, instead of a fixed list of recipients. Cannot be used with <code>recipients</code>
 * or <code>conditional_recipients</code>, or with an enabled <code>bundle_config</code>.
 */
@JsonPropertyOrder({
  MonitorNotificationRuleDynamicRecipients.JSON_PROPERTY_CHANNEL_TYPES,
  MonitorNotificationRuleDynamicRecipients.JSON_PROPERTY_FALLBACK_RECIPIENTS,
  MonitorNotificationRuleDynamicRecipients.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MonitorNotificationRuleDynamicRecipients {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CHANNEL_TYPES = "channel_types";
  private List<MonitorNotificationRuleDynamicRecipientsChannelType> channelTypes = null;

  public static final String JSON_PROPERTY_FALLBACK_RECIPIENTS = "fallback_recipients";
  private List<String> fallbackRecipients = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private MonitorNotificationRuleDynamicRecipientsType type;

  public MonitorNotificationRuleDynamicRecipients() {}

  @JsonCreator
  public MonitorNotificationRuleDynamicRecipients(
      @JsonProperty(required = true, value = JSON_PROPERTY_FALLBACK_RECIPIENTS)
          List<String> fallbackRecipients,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          MonitorNotificationRuleDynamicRecipientsType type) {
    this.fallbackRecipients = fallbackRecipients;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public MonitorNotificationRuleDynamicRecipients channelTypes(
      List<MonitorNotificationRuleDynamicRecipientsChannelType> channelTypes) {
    this.channelTypes = channelTypes;
    return this;
  }

  public MonitorNotificationRuleDynamicRecipients addChannelTypesItem(
      MonitorNotificationRuleDynamicRecipientsChannelType channelTypesItem) {
    if (this.channelTypes == null) {
      this.channelTypes = new ArrayList<>();
    }
    this.channelTypes.add(channelTypesItem);
    this.unparsed |= !channelTypesItem.isValid();
    return this;
  }

  /**
   * The notification channel types to route to. When omitted, notifications are routed to all
   * channel types, including channel types set up later, and the response lists every channel type.
   * Each channel type added to a rule must already be set up for the organization.
   *
   * @return channelTypes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CHANNEL_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<MonitorNotificationRuleDynamicRecipientsChannelType> getChannelTypes() {
    return channelTypes;
  }

  public void setChannelTypes(
      List<MonitorNotificationRuleDynamicRecipientsChannelType> channelTypes) {
    this.channelTypes = channelTypes;
  }

  public MonitorNotificationRuleDynamicRecipients fallbackRecipients(
      List<String> fallbackRecipients) {
    this.fallbackRecipients = fallbackRecipients;
    return this;
  }

  public MonitorNotificationRuleDynamicRecipients addFallbackRecipientsItem(
      String fallbackRecipientsItem) {
    this.fallbackRecipients.add(fallbackRecipientsItem);
    return this;
  }

  /**
   * A list of recipients to notify. Uses the same format as the monitor <code>message</code> field.
   * Must not start with an '@'. Cannot be used with <code>conditional_recipients</code> or <code>
   * dynamic_recipients</code>.
   *
   * @return fallbackRecipients
   */
  @JsonProperty(JSON_PROPERTY_FALLBACK_RECIPIENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getFallbackRecipients() {
    return fallbackRecipients;
  }

  public void setFallbackRecipients(List<String> fallbackRecipients) {
    this.fallbackRecipients = fallbackRecipients;
  }

  public MonitorNotificationRuleDynamicRecipients type(
      MonitorNotificationRuleDynamicRecipientsType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * How owners are resolved: <code>team</code> routes to the teams in the alert's <code>team</code>
   * tag, and <code>service</code> routes to the owners of the service in the alert's <code>service
   * </code> tag.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MonitorNotificationRuleDynamicRecipientsType getType() {
    return type;
  }

  public void setType(MonitorNotificationRuleDynamicRecipientsType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this MonitorNotificationRuleDynamicRecipients object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MonitorNotificationRuleDynamicRecipients monitorNotificationRuleDynamicRecipients =
        (MonitorNotificationRuleDynamicRecipients) o;
    return Objects.equals(this.channelTypes, monitorNotificationRuleDynamicRecipients.channelTypes)
        && Objects.equals(
            this.fallbackRecipients, monitorNotificationRuleDynamicRecipients.fallbackRecipients)
        && Objects.equals(this.type, monitorNotificationRuleDynamicRecipients.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(channelTypes, fallbackRecipients, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MonitorNotificationRuleDynamicRecipients {\n");
    sb.append("    channelTypes: ").append(toIndentedString(channelTypes)).append("\n");
    sb.append("    fallbackRecipients: ").append(toIndentedString(fallbackRecipients)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
