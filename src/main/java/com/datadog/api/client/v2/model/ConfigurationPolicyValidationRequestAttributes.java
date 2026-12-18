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
 * The notification rule change to validate. Set <code>notification_rule</code> to validate a
 * create, <code>notification_rule_id</code> and <code>notification_rule</code> to validate an
 * update, or only <code>notification_rule_id</code> to validate a delete. At least one of the two
 * is required.
 */
@JsonPropertyOrder({
  ConfigurationPolicyValidationRequestAttributes.JSON_PROPERTY_NOTIFICATION_RULE,
  ConfigurationPolicyValidationRequestAttributes.JSON_PROPERTY_NOTIFICATION_RULE_ID,
  ConfigurationPolicyValidationRequestAttributes.JSON_PROPERTY_POLICY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyValidationRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NOTIFICATION_RULE = "notification_rule";
  private ConfigurationPolicyValidationNotificationRule notificationRule;

  public static final String JSON_PROPERTY_NOTIFICATION_RULE_ID = "notification_rule_id";
  private String notificationRuleId;

  public static final String JSON_PROPERTY_POLICY_TYPE = "policy_type";
  private ConfigurationPolicyPolicyType policyType =
      ConfigurationPolicyPolicyType.NOTIFICATION_PROFILE;

  public ConfigurationPolicyValidationRequestAttributes() {}

  @JsonCreator
  public ConfigurationPolicyValidationRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_POLICY_TYPE)
          ConfigurationPolicyPolicyType policyType) {
    this.policyType = policyType;
    this.unparsed |= !policyType.isValid();
  }

  public ConfigurationPolicyValidationRequestAttributes notificationRule(
      ConfigurationPolicyValidationNotificationRule notificationRule) {
    this.notificationRule = notificationRule;
    this.unparsed |= notificationRule.unparsed;
    return this;
  }

  /**
   * The notification rule being created or updated, using the fields of the notification rules API.
   *
   * @return notificationRule
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_RULE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ConfigurationPolicyValidationNotificationRule getNotificationRule() {
    return notificationRule;
  }

  public void setNotificationRule(ConfigurationPolicyValidationNotificationRule notificationRule) {
    this.notificationRule = notificationRule;
    if (notificationRule != null) {
      this.unparsed |= notificationRule.unparsed;
    }
  }

  public ConfigurationPolicyValidationRequestAttributes notificationRuleId(
      String notificationRuleId) {
    this.notificationRuleId = notificationRuleId;
    return this;
  }

  /**
   * The ID of the caller's notification rule being updated or deleted.
   *
   * @return notificationRuleId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTIFICATION_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNotificationRuleId() {
    return notificationRuleId;
  }

  public void setNotificationRuleId(String notificationRuleId) {
    this.notificationRuleId = notificationRuleId;
  }

  public ConfigurationPolicyValidationRequestAttributes policyType(
      ConfigurationPolicyPolicyType policyType) {
    this.policyType = policyType;
    this.unparsed |= !policyType.isValid();
    return this;
  }

  /**
   * The kind of requirement the configuration policy enforces. <code>notification_profile</code>
   * checks responders' notification rules.
   *
   * @return policyType
   */
  @JsonProperty(JSON_PROPERTY_POLICY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyPolicyType getPolicyType() {
    return policyType;
  }

  public void setPolicyType(ConfigurationPolicyPolicyType policyType) {
    if (!policyType.isValid()) {
      this.unparsed = true;
    }
    this.policyType = policyType;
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
   * @return ConfigurationPolicyValidationRequestAttributes
   */
  @JsonAnySetter
  public ConfigurationPolicyValidationRequestAttributes putAdditionalProperty(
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

  /** Return true if this ConfigurationPolicyValidationRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyValidationRequestAttributes configurationPolicyValidationRequestAttributes =
        (ConfigurationPolicyValidationRequestAttributes) o;
    return Objects.equals(
            this.notificationRule, configurationPolicyValidationRequestAttributes.notificationRule)
        && Objects.equals(
            this.notificationRuleId,
            configurationPolicyValidationRequestAttributes.notificationRuleId)
        && Objects.equals(
            this.policyType, configurationPolicyValidationRequestAttributes.policyType)
        && Objects.equals(
            this.additionalProperties,
            configurationPolicyValidationRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(notificationRule, notificationRuleId, policyType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyValidationRequestAttributes {\n");
    sb.append("    notificationRule: ").append(toIndentedString(notificationRule)).append("\n");
    sb.append("    notificationRuleId: ").append(toIndentedString(notificationRuleId)).append("\n");
    sb.append("    policyType: ").append(toIndentedString(policyType)).append("\n");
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
