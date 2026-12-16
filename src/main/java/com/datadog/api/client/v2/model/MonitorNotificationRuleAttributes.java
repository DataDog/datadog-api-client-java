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

/** Attributes of the monitor notification rule. */
@JsonPropertyOrder({
  MonitorNotificationRuleAttributes.JSON_PROPERTY_BUNDLE_CONFIG,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_CONDITIONAL_RECIPIENTS,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_DYNAMIC_RECIPIENTS,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_FILTER,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_NAME,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_RECIPIENTS,
  MonitorNotificationRuleAttributes.JSON_PROPERTY_RULE_OPTIONS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MonitorNotificationRuleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BUNDLE_CONFIG = "bundle_config";
  private MonitorNotificationRuleBundleConfig bundleConfig;

  public static final String JSON_PROPERTY_CONDITIONAL_RECIPIENTS = "conditional_recipients";
  private MonitorNotificationRuleConditionalRecipients conditionalRecipients;

  public static final String JSON_PROPERTY_DYNAMIC_RECIPIENTS = "dynamic_recipients";
  private MonitorNotificationRuleDynamicRecipients dynamicRecipients;

  public static final String JSON_PROPERTY_FILTER = "filter";
  private MonitorNotificationRuleFilter filter;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_RECIPIENTS = "recipients";
  private List<String> recipients = null;

  public static final String JSON_PROPERTY_RULE_OPTIONS = "rule_options";
  private MonitorNotificationRuleOptions ruleOptions;

  public MonitorNotificationRuleAttributes() {}

  @JsonCreator
  public MonitorNotificationRuleAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.name = name;
  }

  public MonitorNotificationRuleAttributes bundleConfig(
      MonitorNotificationRuleBundleConfig bundleConfig) {
    this.bundleConfig = bundleConfig;
    this.unparsed |= bundleConfig.unparsed;
    return this;
  }

  /**
   * Use bundle config to enable alert bundling to reduce monitor signal noises.
   * <strong>Note</strong>: This feature is in preview and is subject to change. If you have any
   * feedback, contact <a href="https://docs.datadoghq.com/help/">Datadog support</a>.
   *
   * @return bundleConfig
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BUNDLE_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorNotificationRuleBundleConfig getBundleConfig() {
    return bundleConfig;
  }

  public void setBundleConfig(MonitorNotificationRuleBundleConfig bundleConfig) {
    this.bundleConfig = bundleConfig;
    if (bundleConfig != null) {
      this.unparsed |= bundleConfig.unparsed;
    }
  }

  public MonitorNotificationRuleAttributes conditionalRecipients(
      MonitorNotificationRuleConditionalRecipients conditionalRecipients) {
    this.conditionalRecipients = conditionalRecipients;
    this.unparsed |= conditionalRecipients.unparsed;
    return this;
  }

  /**
   * Use conditional recipients to define different recipients for different situations. Cannot be
   * used with <code>recipients</code> or <code>dynamic_recipients</code>.
   *
   * @return conditionalRecipients
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONDITIONAL_RECIPIENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorNotificationRuleConditionalRecipients getConditionalRecipients() {
    return conditionalRecipients;
  }

  public void setConditionalRecipients(
      MonitorNotificationRuleConditionalRecipients conditionalRecipients) {
    this.conditionalRecipients = conditionalRecipients;
    if (conditionalRecipients != null) {
      this.unparsed |= conditionalRecipients.unparsed;
    }
  }

  public MonitorNotificationRuleAttributes dynamicRecipients(
      MonitorNotificationRuleDynamicRecipients dynamicRecipients) {
    this.dynamicRecipients = dynamicRecipients;
    this.unparsed |= dynamicRecipients.unparsed;
    return this;
  }

  /**
   * Use dynamic recipients to route notifications to the owners of the team or service tagged on
   * the monitor alert, instead of a fixed list of recipients. Cannot be used with <code>recipients
   * </code> or <code>conditional_recipients</code>, or with an enabled <code>bundle_config</code>.
   *
   * @return dynamicRecipients
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DYNAMIC_RECIPIENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorNotificationRuleDynamicRecipients getDynamicRecipients() {
    return dynamicRecipients;
  }

  public void setDynamicRecipients(MonitorNotificationRuleDynamicRecipients dynamicRecipients) {
    this.dynamicRecipients = dynamicRecipients;
    if (dynamicRecipients != null) {
      this.unparsed |= dynamicRecipients.unparsed;
    }
  }

  public MonitorNotificationRuleAttributes filter(MonitorNotificationRuleFilter filter) {
    this.filter = filter;
    this.unparsed |= filter.unparsed;
    return this;
  }

  /**
   * Specifies the matching criteria for monitor notifications.
   *
   * @return filter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorNotificationRuleFilter getFilter() {
    return filter;
  }

  public void setFilter(MonitorNotificationRuleFilter filter) {
    this.filter = filter;
    if (filter != null) {
      this.unparsed |= filter.unparsed;
    }
  }

  public MonitorNotificationRuleAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the monitor notification rule.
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

  public MonitorNotificationRuleAttributes recipients(List<String> recipients) {
    this.recipients = recipients;
    return this;
  }

  public MonitorNotificationRuleAttributes addRecipientsItem(String recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  /**
   * A list of recipients to notify. Uses the same format as the monitor <code>message</code> field.
   * Must not start with an '@'. Cannot be used with <code>conditional_recipients</code> or <code>
   * dynamic_recipients</code>.
   *
   * @return recipients
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECIPIENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getRecipients() {
    return recipients;
  }

  public void setRecipients(List<String> recipients) {
    this.recipients = recipients;
  }

  public MonitorNotificationRuleAttributes ruleOptions(MonitorNotificationRuleOptions ruleOptions) {
    this.ruleOptions = ruleOptions;
    this.unparsed |= ruleOptions.unparsed;
    return this;
  }

  /**
   * Additional options for the monitor notification rule.
   *
   * @return ruleOptions
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorNotificationRuleOptions getRuleOptions() {
    return ruleOptions;
  }

  public void setRuleOptions(MonitorNotificationRuleOptions ruleOptions) {
    this.ruleOptions = ruleOptions;
    if (ruleOptions != null) {
      this.unparsed |= ruleOptions.unparsed;
    }
  }

  /** Return true if this MonitorNotificationRuleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MonitorNotificationRuleAttributes monitorNotificationRuleAttributes =
        (MonitorNotificationRuleAttributes) o;
    return Objects.equals(this.bundleConfig, monitorNotificationRuleAttributes.bundleConfig)
        && Objects.equals(
            this.conditionalRecipients, monitorNotificationRuleAttributes.conditionalRecipients)
        && Objects.equals(
            this.dynamicRecipients, monitorNotificationRuleAttributes.dynamicRecipients)
        && Objects.equals(this.filter, monitorNotificationRuleAttributes.filter)
        && Objects.equals(this.name, monitorNotificationRuleAttributes.name)
        && Objects.equals(this.recipients, monitorNotificationRuleAttributes.recipients)
        && Objects.equals(this.ruleOptions, monitorNotificationRuleAttributes.ruleOptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        bundleConfig,
        conditionalRecipients,
        dynamicRecipients,
        filter,
        name,
        recipients,
        ruleOptions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MonitorNotificationRuleAttributes {\n");
    sb.append("    bundleConfig: ").append(toIndentedString(bundleConfig)).append("\n");
    sb.append("    conditionalRecipients: ")
        .append(toIndentedString(conditionalRecipients))
        .append("\n");
    sb.append("    dynamicRecipients: ").append(toIndentedString(dynamicRecipients)).append("\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    recipients: ").append(toIndentedString(recipients)).append("\n");
    sb.append("    ruleOptions: ").append(toIndentedString(ruleOptions)).append("\n");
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
