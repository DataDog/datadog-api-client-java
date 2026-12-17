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

/** Attributes of the health status of a rule. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHealthSummaryAttributes.JSON_PROPERTY_ACTION_NOTE,
  SecurityMonitoringRuleHealthSummaryAttributes.JSON_PROPERTY_RULE_COMPATIBLE_VERSION,
  SecurityMonitoringRuleHealthSummaryAttributes.JSON_PROPERTY_RULE_ID,
  SecurityMonitoringRuleHealthSummaryAttributes.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHealthSummaryAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_NOTE = "actionNote";
  private String actionNote;

  public static final String JSON_PROPERTY_RULE_COMPATIBLE_VERSION = "ruleCompatibleVersion";
  private Long ruleCompatibleVersion;

  public static final String JSON_PROPERTY_RULE_ID = "ruleId";
  private String ruleId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityMonitoringRuleHealthStatus status;

  public SecurityMonitoringRuleHealthSummaryAttributes() {}

  @JsonCreator
  public SecurityMonitoringRuleHealthSummaryAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTION_NOTE) String actionNote,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_COMPATIBLE_VERSION)
          Long ruleCompatibleVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) String ruleId,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityMonitoringRuleHealthStatus status) {
    this.actionNote = actionNote;
    if (actionNote != null) {}
    this.ruleCompatibleVersion = ruleCompatibleVersion;
    this.ruleId = ruleId;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public SecurityMonitoringRuleHealthSummaryAttributes actionNote(String actionNote) {
    this.actionNote = actionNote;
    if (actionNote != null) {}
    return this;
  }

  /**
   * The note of the hygiene action that overrides the status, or <code>null</code> if no action
   * overrides it.
   *
   * @return actionNote
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_NOTE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getActionNote() {
    return actionNote;
  }

  public void setActionNote(String actionNote) {
    this.actionNote = actionNote;
  }

  public SecurityMonitoringRuleHealthSummaryAttributes ruleCompatibleVersion(
      Long ruleCompatibleVersion) {
    this.ruleCompatibleVersion = ruleCompatibleVersion;
    return this;
  }

  /**
   * The detection rule's compatible version that the health data was computed for: the version of
   * the rule at which its detection logic last changed. Updates that only change the rule's name,
   * message, tags, or notifications do not change this value.
   *
   * @return ruleCompatibleVersion
   */
  @JsonProperty(JSON_PROPERTY_RULE_COMPATIBLE_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRuleCompatibleVersion() {
    return ruleCompatibleVersion;
  }

  public void setRuleCompatibleVersion(Long ruleCompatibleVersion) {
    this.ruleCompatibleVersion = ruleCompatibleVersion;
  }

  public SecurityMonitoringRuleHealthSummaryAttributes ruleId(String ruleId) {
    this.ruleId = ruleId;
    return this;
  }

  /**
   * The ID of the detection rule.
   *
   * @return ruleId
   */
  @JsonProperty(JSON_PROPERTY_RULE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRuleId() {
    return ruleId;
  }

  public void setRuleId(String ruleId) {
    this.ruleId = ruleId;
  }

  public SecurityMonitoringRuleHealthSummaryAttributes status(
      SecurityMonitoringRuleHealthStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The health status of a rule. - <code>UNSUPPORTED</code>: the rule has no health data. - <code>
   * MONITORING</code>: no issue was found with the fields the rule relies on. - <code>
   * NEEDS_ATTENTION</code>: one or more fields the rule relies on show an issue. - <code>MUTED
   * </code>: a <code>MUTED</code> hygiene action overrides the status, for 30 days. - <code>ACK
   * </code>: an <code>ACK</code> hygiene action overrides the status, until the rule's detection
   * logic changes and the rule has health data for the new version. Updates that only change the
   * rule's name, message, tags, or notifications do not end an <code>ACK</code>.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringRuleHealthStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityMonitoringRuleHealthStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return SecurityMonitoringRuleHealthSummaryAttributes
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHealthSummaryAttributes putAdditionalProperty(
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

  /** Return true if this SecurityMonitoringRuleHealthSummaryAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHealthSummaryAttributes securityMonitoringRuleHealthSummaryAttributes =
        (SecurityMonitoringRuleHealthSummaryAttributes) o;
    return Objects.equals(this.actionNote, securityMonitoringRuleHealthSummaryAttributes.actionNote)
        && Objects.equals(
            this.ruleCompatibleVersion,
            securityMonitoringRuleHealthSummaryAttributes.ruleCompatibleVersion)
        && Objects.equals(this.ruleId, securityMonitoringRuleHealthSummaryAttributes.ruleId)
        && Objects.equals(this.status, securityMonitoringRuleHealthSummaryAttributes.status)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringRuleHealthSummaryAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(actionNote, ruleCompatibleVersion, ruleId, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHealthSummaryAttributes {\n");
    sb.append("    actionNote: ").append(toIndentedString(actionNote)).append("\n");
    sb.append("    ruleCompatibleVersion: ")
        .append(toIndentedString(ruleCompatibleVersion))
        .append("\n");
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
