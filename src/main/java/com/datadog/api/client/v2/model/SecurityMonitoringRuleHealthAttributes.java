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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of the health detail of a rule. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_ACTION_NOTE,
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_FIELD_PRESENCE,
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_LAST_EVALUATED_AT,
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_RULE_COMPATIBLE_VERSION,
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_RULE_ID,
  SecurityMonitoringRuleHealthAttributes.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHealthAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_NOTE = "actionNote";
  private String actionNote;

  public static final String JSON_PROPERTY_FIELD_PRESENCE = "fieldPresence";
  private List<SecurityMonitoringRuleHealthFieldPresence> fieldPresence = new ArrayList<>();

  public static final String JSON_PROPERTY_LAST_EVALUATED_AT = "lastEvaluatedAt";
  private Long lastEvaluatedAt;

  public static final String JSON_PROPERTY_RULE_COMPATIBLE_VERSION = "ruleCompatibleVersion";
  private Long ruleCompatibleVersion;

  public static final String JSON_PROPERTY_RULE_ID = "ruleId";
  private String ruleId;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityMonitoringRuleHealthStatus status;

  public SecurityMonitoringRuleHealthAttributes() {}

  @JsonCreator
  public SecurityMonitoringRuleHealthAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTION_NOTE) String actionNote,
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD_PRESENCE)
          List<SecurityMonitoringRuleHealthFieldPresence> fieldPresence,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_EVALUATED_AT) Long lastEvaluatedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_COMPATIBLE_VERSION)
          Long ruleCompatibleVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) String ruleId,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityMonitoringRuleHealthStatus status) {
    this.actionNote = actionNote;
    if (actionNote != null) {}
    this.fieldPresence = fieldPresence;
    for (SecurityMonitoringRuleHealthFieldPresence item : fieldPresence) {
      this.unparsed |= item.unparsed;
    }
    this.lastEvaluatedAt = lastEvaluatedAt;
    this.ruleCompatibleVersion = ruleCompatibleVersion;
    this.ruleId = ruleId;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public SecurityMonitoringRuleHealthAttributes actionNote(String actionNote) {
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

  public SecurityMonitoringRuleHealthAttributes fieldPresence(
      List<SecurityMonitoringRuleHealthFieldPresence> fieldPresence) {
    this.fieldPresence = fieldPresence;
    for (SecurityMonitoringRuleHealthFieldPresence item : fieldPresence) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityMonitoringRuleHealthAttributes addFieldPresenceItem(
      SecurityMonitoringRuleHealthFieldPresence fieldPresenceItem) {
    this.fieldPresence.add(fieldPresenceItem);
    this.unparsed |= fieldPresenceItem.unparsed;
    return this;
  }

  /**
   * The presence of each field the rule's queries rely on.
   *
   * @return fieldPresence
   */
  @JsonProperty(JSON_PROPERTY_FIELD_PRESENCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityMonitoringRuleHealthFieldPresence> getFieldPresence() {
    return fieldPresence;
  }

  public void setFieldPresence(List<SecurityMonitoringRuleHealthFieldPresence> fieldPresence) {
    this.fieldPresence = fieldPresence;
    if (fieldPresence != null) {
      for (SecurityMonitoringRuleHealthFieldPresence item : fieldPresence) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityMonitoringRuleHealthAttributes lastEvaluatedAt(Long lastEvaluatedAt) {
    this.lastEvaluatedAt = lastEvaluatedAt;
    return this;
  }

  /**
   * The time the rule health was last evaluated, as a Unix timestamp in milliseconds.
   *
   * @return lastEvaluatedAt
   */
  @JsonProperty(JSON_PROPERTY_LAST_EVALUATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLastEvaluatedAt() {
    return lastEvaluatedAt;
  }

  public void setLastEvaluatedAt(Long lastEvaluatedAt) {
    this.lastEvaluatedAt = lastEvaluatedAt;
  }

  public SecurityMonitoringRuleHealthAttributes ruleCompatibleVersion(Long ruleCompatibleVersion) {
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

  public SecurityMonitoringRuleHealthAttributes ruleId(String ruleId) {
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

  public SecurityMonitoringRuleHealthAttributes status(SecurityMonitoringRuleHealthStatus status) {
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
   * @return SecurityMonitoringRuleHealthAttributes
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHealthAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityMonitoringRuleHealthAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHealthAttributes securityMonitoringRuleHealthAttributes =
        (SecurityMonitoringRuleHealthAttributes) o;
    return Objects.equals(this.actionNote, securityMonitoringRuleHealthAttributes.actionNote)
        && Objects.equals(this.fieldPresence, securityMonitoringRuleHealthAttributes.fieldPresence)
        && Objects.equals(
            this.lastEvaluatedAt, securityMonitoringRuleHealthAttributes.lastEvaluatedAt)
        && Objects.equals(
            this.ruleCompatibleVersion,
            securityMonitoringRuleHealthAttributes.ruleCompatibleVersion)
        && Objects.equals(this.ruleId, securityMonitoringRuleHealthAttributes.ruleId)
        && Objects.equals(this.status, securityMonitoringRuleHealthAttributes.status)
        && Objects.equals(
            this.additionalProperties, securityMonitoringRuleHealthAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actionNote,
        fieldPresence,
        lastEvaluatedAt,
        ruleCompatibleVersion,
        ruleId,
        status,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHealthAttributes {\n");
    sb.append("    actionNote: ").append(toIndentedString(actionNote)).append("\n");
    sb.append("    fieldPresence: ").append(toIndentedString(fieldPresence)).append("\n");
    sb.append("    lastEvaluatedAt: ").append(toIndentedString(lastEvaluatedAt)).append("\n");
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
