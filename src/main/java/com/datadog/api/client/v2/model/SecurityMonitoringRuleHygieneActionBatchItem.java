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

/** A hygiene action to record on a rule. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHygieneActionBatchItem.JSON_PROPERTY_ACTION,
  SecurityMonitoringRuleHygieneActionBatchItem.JSON_PROPERTY_NOTE,
  SecurityMonitoringRuleHygieneActionBatchItem.JSON_PROPERTY_RULE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHygieneActionBatchItem {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION = "action";
  private SecurityMonitoringRuleHygieneActionType action;

  public static final String JSON_PROPERTY_NOTE = "note";
  private String note;

  public static final String JSON_PROPERTY_RULE_ID = "ruleId";
  private String ruleId;

  public SecurityMonitoringRuleHygieneActionBatchItem() {}

  @JsonCreator
  public SecurityMonitoringRuleHygieneActionBatchItem(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACTION)
          SecurityMonitoringRuleHygieneActionType action,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_ID) String ruleId) {
    this.action = action;
    this.unparsed |= !action.isValid();
    this.ruleId = ruleId;
  }

  public SecurityMonitoringRuleHygieneActionBatchItem action(
      SecurityMonitoringRuleHygieneActionType action) {
    this.action = action;
    this.unparsed |= !action.isValid();
    return this;
  }

  /**
   * A hygiene action on a rule. - <code>MUTED</code>: overrides the rule's health status for 30
   * days. - <code>ACK</code>: overrides the rule's health status until the rule's detection logic
   * changes and the rule has health data for the new version. Updates that only change the rule's
   * name, message, tags, or notifications do not end an <code>ACK</code>. - <code>NO_ACTION</code>:
   * clears any previous override.
   *
   * @return action
   */
  @JsonProperty(JSON_PROPERTY_ACTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringRuleHygieneActionType getAction() {
    return action;
  }

  public void setAction(SecurityMonitoringRuleHygieneActionType action) {
    if (!action.isValid()) {
      this.unparsed = true;
    }
    this.action = action;
  }

  public SecurityMonitoringRuleHygieneActionBatchItem note(String note) {
    this.note = note;
    return this;
  }

  /**
   * A note explaining the action.
   *
   * @return note
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNote() {
    return note;
  }

  public void setNote(String note) {
    this.note = note;
  }

  public SecurityMonitoringRuleHygieneActionBatchItem ruleId(String ruleId) {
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
   * @return SecurityMonitoringRuleHygieneActionBatchItem
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHygieneActionBatchItem putAdditionalProperty(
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

  /** Return true if this SecurityMonitoringRuleHygieneActionBatchItem object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHygieneActionBatchItem securityMonitoringRuleHygieneActionBatchItem =
        (SecurityMonitoringRuleHygieneActionBatchItem) o;
    return Objects.equals(this.action, securityMonitoringRuleHygieneActionBatchItem.action)
        && Objects.equals(this.note, securityMonitoringRuleHygieneActionBatchItem.note)
        && Objects.equals(this.ruleId, securityMonitoringRuleHygieneActionBatchItem.ruleId)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringRuleHygieneActionBatchItem.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, note, ruleId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHygieneActionBatchItem {\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    note: ").append(toIndentedString(note)).append("\n");
    sb.append("    ruleId: ").append(toIndentedString(ruleId)).append("\n");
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
