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

/** Execution details for the scheduled rule. */
@JsonPropertyOrder({
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_CURRENT_RULE_COMPATIBLE_VERSION,
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_EXECUTION_COUNT,
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_FAILED_EXECUTIONS,
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_LAST_EXECUTION_AT,
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_LAST_STATUS,
  SecurityMonitoringScheduledRuleExecutionsAttributes.JSON_PROPERTY_LAST_SUCCEEDED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringScheduledRuleExecutionsAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CURRENT_RULE_COMPATIBLE_VERSION =
      "currentRuleCompatibleVersion";
  private Long currentRuleCompatibleVersion;

  public static final String JSON_PROPERTY_EXECUTION_COUNT = "executionCount";
  private SecurityMonitoringScheduledRuleExecutionCount executionCount;

  public static final String JSON_PROPERTY_FAILED_EXECUTIONS = "failedExecutions";
  private List<SecurityMonitoringScheduledRuleFailedExecution> failedExecutions = new ArrayList<>();

  public static final String JSON_PROPERTY_LAST_EXECUTION_AT = "lastExecutionAt";
  private Long lastExecutionAt;

  public static final String JSON_PROPERTY_LAST_STATUS = "lastStatus";
  private SecurityMonitoringScheduledRuleLastStatus lastStatus;

  public static final String JSON_PROPERTY_LAST_SUCCEEDED_AT = "lastSucceededAt";
  private Long lastSucceededAt;

  public SecurityMonitoringScheduledRuleExecutionsAttributes() {}

  @JsonCreator
  public SecurityMonitoringScheduledRuleExecutionsAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CURRENT_RULE_COMPATIBLE_VERSION)
          Long currentRuleCompatibleVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXECUTION_COUNT)
          SecurityMonitoringScheduledRuleExecutionCount executionCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILED_EXECUTIONS)
          List<SecurityMonitoringScheduledRuleFailedExecution> failedExecutions,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_EXECUTION_AT) Long lastExecutionAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_STATUS)
          SecurityMonitoringScheduledRuleLastStatus lastStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_SUCCEEDED_AT)
          Long lastSucceededAt) {
    this.currentRuleCompatibleVersion = currentRuleCompatibleVersion;
    this.executionCount = executionCount;
    this.unparsed |= executionCount.unparsed;
    this.failedExecutions = failedExecutions;
    for (SecurityMonitoringScheduledRuleFailedExecution item : failedExecutions) {
      this.unparsed |= item.unparsed;
    }
    this.lastExecutionAt = lastExecutionAt;
    if (lastExecutionAt != null) {}
    this.lastStatus = lastStatus;
    if (lastStatus != null) {
      this.unparsed |= !lastStatus.isValid();
    }
    this.lastSucceededAt = lastSucceededAt;
    if (lastSucceededAt != null) {}
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes currentRuleCompatibleVersion(
      Long currentRuleCompatibleVersion) {
    this.currentRuleCompatibleVersion = currentRuleCompatibleVersion;
    return this;
  }

  /**
   * The current compatible version of the rule, as returned in <code>compatibleVersion</code> by
   * <code>GET /api/v2/security_monitoring/rules/{rule_id}</code>. Updates that only change the
   * name, message, tags, or notifications do not change this value.
   *
   * @return currentRuleCompatibleVersion
   */
  @JsonProperty(JSON_PROPERTY_CURRENT_RULE_COMPATIBLE_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCurrentRuleCompatibleVersion() {
    return currentRuleCompatibleVersion;
  }

  public void setCurrentRuleCompatibleVersion(Long currentRuleCompatibleVersion) {
    this.currentRuleCompatibleVersion = currentRuleCompatibleVersion;
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes executionCount(
      SecurityMonitoringScheduledRuleExecutionCount executionCount) {
    this.executionCount = executionCount;
    this.unparsed |= executionCount.unparsed;
    return this;
  }

  /**
   * Recorded execution outcomes on the current compatible version for today and the previous 13 UTC
   * dates.
   *
   * @return executionCount
   */
  @JsonProperty(JSON_PROPERTY_EXECUTION_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringScheduledRuleExecutionCount getExecutionCount() {
    return executionCount;
  }

  public void setExecutionCount(SecurityMonitoringScheduledRuleExecutionCount executionCount) {
    this.executionCount = executionCount;
    if (executionCount != null) {
      this.unparsed |= executionCount.unparsed;
    }
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes failedExecutions(
      List<SecurityMonitoringScheduledRuleFailedExecution> failedExecutions) {
    this.failedExecutions = failedExecutions;
    for (SecurityMonitoringScheduledRuleFailedExecution item : failedExecutions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes addFailedExecutionsItem(
      SecurityMonitoringScheduledRuleFailedExecution failedExecutionsItem) {
    this.failedExecutions.add(failedExecutionsItem);
    this.unparsed |= failedExecutionsItem.unparsed;
    return this;
  }

  /**
   * Up to 100 failures across compatible versions, newest first. Empty if no failure history is
   * available.
   *
   * @return failedExecutions
   */
  @JsonProperty(JSON_PROPERTY_FAILED_EXECUTIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityMonitoringScheduledRuleFailedExecution> getFailedExecutions() {
    return failedExecutions;
  }

  public void setFailedExecutions(
      List<SecurityMonitoringScheduledRuleFailedExecution> failedExecutions) {
    this.failedExecutions = failedExecutions;
    if (failedExecutions != null) {
      for (SecurityMonitoringScheduledRuleFailedExecution item : failedExecutions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes lastExecutionAt(Long lastExecutionAt) {
    this.lastExecutionAt = lastExecutionAt;
    if (lastExecutionAt != null) {}
    return this;
  }

  /**
   * The time of the most recent completed execution on the current compatible version, in
   * milliseconds since the Unix epoch. Null if none is recorded.
   *
   * @return lastExecutionAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_EXECUTION_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLastExecutionAt() {
    return lastExecutionAt;
  }

  public void setLastExecutionAt(Long lastExecutionAt) {
    this.lastExecutionAt = lastExecutionAt;
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes lastStatus(
      SecurityMonitoringScheduledRuleLastStatus lastStatus) {
    this.lastStatus = lastStatus;
    if (lastStatus != null) {
      this.unparsed |= !lastStatus.isValid();
    }
    return this;
  }

  /**
   * The most recent completed execution's status on the current compatible version. Null if no
   * execution is recorded for that version.
   *
   * @return lastStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringScheduledRuleLastStatus getLastStatus() {
    return lastStatus;
  }

  public void setLastStatus(SecurityMonitoringScheduledRuleLastStatus lastStatus) {
    if (!lastStatus.isValid()) {
      this.unparsed = true;
    }
    this.lastStatus = lastStatus;
  }

  public SecurityMonitoringScheduledRuleExecutionsAttributes lastSucceededAt(Long lastSucceededAt) {
    this.lastSucceededAt = lastSucceededAt;
    if (lastSucceededAt != null) {}
    return this;
  }

  /**
   * The time of the most recent execution recorded as successful on the current compatible version,
   * in milliseconds since the Unix epoch. Null if none is recorded.
   *
   * @return lastSucceededAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_SUCCEEDED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLastSucceededAt() {
    return lastSucceededAt;
  }

  public void setLastSucceededAt(Long lastSucceededAt) {
    this.lastSucceededAt = lastSucceededAt;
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
   * @return SecurityMonitoringScheduledRuleExecutionsAttributes
   */
  @JsonAnySetter
  public SecurityMonitoringScheduledRuleExecutionsAttributes putAdditionalProperty(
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

  /**
   * Return true if this SecurityMonitoringScheduledRuleExecutionsAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringScheduledRuleExecutionsAttributes
        securityMonitoringScheduledRuleExecutionsAttributes =
            (SecurityMonitoringScheduledRuleExecutionsAttributes) o;
    return Objects.equals(
            this.currentRuleCompatibleVersion,
            securityMonitoringScheduledRuleExecutionsAttributes.currentRuleCompatibleVersion)
        && Objects.equals(
            this.executionCount, securityMonitoringScheduledRuleExecutionsAttributes.executionCount)
        && Objects.equals(
            this.failedExecutions,
            securityMonitoringScheduledRuleExecutionsAttributes.failedExecutions)
        && Objects.equals(
            this.lastExecutionAt,
            securityMonitoringScheduledRuleExecutionsAttributes.lastExecutionAt)
        && Objects.equals(
            this.lastStatus, securityMonitoringScheduledRuleExecutionsAttributes.lastStatus)
        && Objects.equals(
            this.lastSucceededAt,
            securityMonitoringScheduledRuleExecutionsAttributes.lastSucceededAt)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringScheduledRuleExecutionsAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        currentRuleCompatibleVersion,
        executionCount,
        failedExecutions,
        lastExecutionAt,
        lastStatus,
        lastSucceededAt,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringScheduledRuleExecutionsAttributes {\n");
    sb.append("    currentRuleCompatibleVersion: ")
        .append(toIndentedString(currentRuleCompatibleVersion))
        .append("\n");
    sb.append("    executionCount: ").append(toIndentedString(executionCount)).append("\n");
    sb.append("    failedExecutions: ").append(toIndentedString(failedExecutions)).append("\n");
    sb.append("    lastExecutionAt: ").append(toIndentedString(lastExecutionAt)).append("\n");
    sb.append("    lastStatus: ").append(toIndentedString(lastStatus)).append("\n");
    sb.append("    lastSucceededAt: ").append(toIndentedString(lastSucceededAt)).append("\n");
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
