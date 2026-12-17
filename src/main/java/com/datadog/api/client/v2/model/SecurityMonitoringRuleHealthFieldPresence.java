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

/** The presence of a field the rule's queries rely on, within a scope. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_FIELD_NAME,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_FIELD_VALUE,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_GATES,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_LOG_COUNT,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_LOG_COUNTS,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_PRESENCE_RATE,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_PRESENCE_RATE_CHANGE,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_SCOPE,
  SecurityMonitoringRuleHealthFieldPresence.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHealthFieldPresence {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIELD_NAME = "fieldName";
  private String fieldName;

  public static final String JSON_PROPERTY_FIELD_VALUE = "fieldValue";
  private String fieldValue;

  public static final String JSON_PROPERTY_GATES = "gates";
  private SecurityMonitoringRuleHealthFieldGates gates;

  public static final String JSON_PROPERTY_LOG_COUNT = "logCount";
  private Long logCount;

  public static final String JSON_PROPERTY_LOG_COUNTS = "logCounts";
  private List<SecurityMonitoringRuleHealthLogCount> logCounts = null;

  public static final String JSON_PROPERTY_PRESENCE_RATE = "presenceRate";
  private Double presenceRate;

  public static final String JSON_PROPERTY_PRESENCE_RATE_CHANGE = "presenceRateChange";
  private Double presenceRateChange;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private String scope;

  public static final String JSON_PROPERTY_STATUS = "status";
  private SecurityMonitoringRuleHealthFieldPresenceStatus status;

  public SecurityMonitoringRuleHealthFieldPresence() {}

  @JsonCreator
  public SecurityMonitoringRuleHealthFieldPresence(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD_NAME) String fieldName,
      @JsonProperty(required = true, value = JSON_PROPERTY_PRESENCE_RATE_CHANGE)
          Double presenceRateChange,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE) String scope,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          SecurityMonitoringRuleHealthFieldPresenceStatus status) {
    this.fieldName = fieldName;
    this.presenceRateChange = presenceRateChange;
    if (presenceRateChange != null) {}
    this.scope = scope;
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public SecurityMonitoringRuleHealthFieldPresence fieldName(String fieldName) {
    this.fieldName = fieldName;
    return this;
  }

  /**
   * The name of the field.
   *
   * @return fieldName
   */
  @JsonProperty(JSON_PROPERTY_FIELD_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFieldName() {
    return fieldName;
  }

  public void setFieldName(String fieldName) {
    this.fieldName = fieldName;
  }

  public SecurityMonitoringRuleHealthFieldPresence fieldValue(String fieldValue) {
    this.fieldValue = fieldValue;
    return this;
  }

  /**
   * The field value the rule's query matches, as it appears in logs. Only present when the query
   * matches a value.
   *
   * @return fieldValue
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FIELD_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFieldValue() {
    return fieldValue;
  }

  public void setFieldValue(String fieldValue) {
    this.fieldValue = fieldValue;
  }

  public SecurityMonitoringRuleHealthFieldPresence gates(
      SecurityMonitoringRuleHealthFieldGates gates) {
    this.gates = gates;
    this.unparsed |= gates.unparsed;
    return this;
  }

  /**
   * The drift gates evaluated on the field, each <code>true</code> when the gate fired. Only
   * present when <code>includeFieldGates</code> is <code>true</code>.
   *
   * @return gates
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GATES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SecurityMonitoringRuleHealthFieldGates getGates() {
    return gates;
  }

  public void setGates(SecurityMonitoringRuleHealthFieldGates gates) {
    this.gates = gates;
    if (gates != null) {
      this.unparsed |= gates.unparsed;
    }
  }

  public SecurityMonitoringRuleHealthFieldPresence logCount(Long logCount) {
    this.logCount = logCount;
    return this;
  }

  /**
   * The number of logs containing the field in the latest evaluation. Only present when available.
   *
   * @return logCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOG_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLogCount() {
    return logCount;
  }

  public void setLogCount(Long logCount) {
    this.logCount = logCount;
  }

  public SecurityMonitoringRuleHealthFieldPresence logCounts(
      List<SecurityMonitoringRuleHealthLogCount> logCounts) {
    this.logCounts = logCounts;
    if (logCounts != null) {
      for (SecurityMonitoringRuleHealthLogCount item : logCounts) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public SecurityMonitoringRuleHealthFieldPresence addLogCountsItem(
      SecurityMonitoringRuleHealthLogCount logCountsItem) {
    if (this.logCounts == null) {
      this.logCounts = new ArrayList<>();
    }
    this.logCounts.add(logCountsItem);
    this.unparsed |= logCountsItem.unparsed;
    return this;
  }

  /**
   * The field's daily log counts over the last 30 days, in ascending date order. Days without data
   * are omitted. Only present when <code>includeLogCounts</code> is <code>true</code>.
   *
   * @return logCounts
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOG_COUNTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<SecurityMonitoringRuleHealthLogCount> getLogCounts() {
    return logCounts;
  }

  public void setLogCounts(List<SecurityMonitoringRuleHealthLogCount> logCounts) {
    this.logCounts = logCounts;
    if (logCounts != null) {
      for (SecurityMonitoringRuleHealthLogCount item : logCounts) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityMonitoringRuleHealthFieldPresence presenceRate(Double presenceRate) {
    this.presenceRate = presenceRate;
    return this;
  }

  /**
   * The rate at which the field is present in the scope's logs. Only present when available.
   *
   * @return presenceRate
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRESENCE_RATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPresenceRate() {
    return presenceRate;
  }

  public void setPresenceRate(Double presenceRate) {
    this.presenceRate = presenceRate;
  }

  public SecurityMonitoringRuleHealthFieldPresence presenceRateChange(Double presenceRateChange) {
    this.presenceRateChange = presenceRateChange;
    if (presenceRateChange != null) {}
    return this;
  }

  /**
   * The relative change between <code>logCount</code> and the field's 29-day baseline average log
   * count, or <code>null</code> if either value is missing.
   *
   * @return presenceRateChange
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRESENCE_RATE_CHANGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getPresenceRateChange() {
    return presenceRateChange;
  }

  public void setPresenceRateChange(Double presenceRateChange) {
    this.presenceRateChange = presenceRateChange;
  }

  public SecurityMonitoringRuleHealthFieldPresence scope(String scope) {
    this.scope = scope;
    return this;
  }

  /**
   * The log scope the field presence is measured in, as a <code>source</code>, <code>service</code>
   * , or <code>@ocsf.class_uid</code> query, such as <code>source:cloudtrail</code>.
   *
   * @return scope
   */
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getScope() {
    return scope;
  }

  public void setScope(String scope) {
    this.scope = scope;
  }

  public SecurityMonitoringRuleHealthFieldPresence status(
      SecurityMonitoringRuleHealthFieldPresenceStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The presence status of a field. - <code>MONITORING</code>: no issue was found with the field. -
   * <code>DRIFTING</code>: the field's log volume drifted from its baseline. - <code>
   * TRAILING_SILENCE</code>: the field stopped appearing in recent logs. - <code>NO_MATCHES</code>:
   * the field did not appear in any log of the period. - <code>UNSUPPORTED</code>: the field has no
   * presence data.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringRuleHealthFieldPresenceStatus getStatus() {
    return status;
  }

  public void setStatus(SecurityMonitoringRuleHealthFieldPresenceStatus status) {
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
   * @return SecurityMonitoringRuleHealthFieldPresence
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHealthFieldPresence putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityMonitoringRuleHealthFieldPresence object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHealthFieldPresence securityMonitoringRuleHealthFieldPresence =
        (SecurityMonitoringRuleHealthFieldPresence) o;
    return Objects.equals(this.fieldName, securityMonitoringRuleHealthFieldPresence.fieldName)
        && Objects.equals(this.fieldValue, securityMonitoringRuleHealthFieldPresence.fieldValue)
        && Objects.equals(this.gates, securityMonitoringRuleHealthFieldPresence.gates)
        && Objects.equals(this.logCount, securityMonitoringRuleHealthFieldPresence.logCount)
        && Objects.equals(this.logCounts, securityMonitoringRuleHealthFieldPresence.logCounts)
        && Objects.equals(this.presenceRate, securityMonitoringRuleHealthFieldPresence.presenceRate)
        && Objects.equals(
            this.presenceRateChange, securityMonitoringRuleHealthFieldPresence.presenceRateChange)
        && Objects.equals(this.scope, securityMonitoringRuleHealthFieldPresence.scope)
        && Objects.equals(this.status, securityMonitoringRuleHealthFieldPresence.status)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringRuleHealthFieldPresence.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        fieldName,
        fieldValue,
        gates,
        logCount,
        logCounts,
        presenceRate,
        presenceRateChange,
        scope,
        status,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHealthFieldPresence {\n");
    sb.append("    fieldName: ").append(toIndentedString(fieldName)).append("\n");
    sb.append("    fieldValue: ").append(toIndentedString(fieldValue)).append("\n");
    sb.append("    gates: ").append(toIndentedString(gates)).append("\n");
    sb.append("    logCount: ").append(toIndentedString(logCount)).append("\n");
    sb.append("    logCounts: ").append(toIndentedString(logCounts)).append("\n");
    sb.append("    presenceRate: ").append(toIndentedString(presenceRate)).append("\n");
    sb.append("    presenceRateChange: ").append(toIndentedString(presenceRateChange)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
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
