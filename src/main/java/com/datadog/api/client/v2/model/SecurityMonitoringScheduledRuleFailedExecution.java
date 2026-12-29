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

/** A failure from the rule's execution history. */
@JsonPropertyOrder({
  SecurityMonitoringScheduledRuleFailedExecution.JSON_PROPERTY_FAILED_AT,
  SecurityMonitoringScheduledRuleFailedExecution.JSON_PROPERTY_FAILURE_REASON,
  SecurityMonitoringScheduledRuleFailedExecution.JSON_PROPERTY_HINT,
  SecurityMonitoringScheduledRuleFailedExecution.JSON_PROPERTY_RULE_COMPATIBLE_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringScheduledRuleFailedExecution {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FAILED_AT = "failedAt";
  private Long failedAt;

  public static final String JSON_PROPERTY_FAILURE_REASON = "failureReason";
  private SecurityMonitoringScheduledRuleFailureReason failureReason;

  public static final String JSON_PROPERTY_HINT = "hint";
  private String hint;

  public static final String JSON_PROPERTY_RULE_COMPATIBLE_VERSION = "ruleCompatibleVersion";
  private Long ruleCompatibleVersion;

  public SecurityMonitoringScheduledRuleFailedExecution() {}

  @JsonCreator
  public SecurityMonitoringScheduledRuleFailedExecution(
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILED_AT) Long failedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILURE_REASON)
          SecurityMonitoringScheduledRuleFailureReason failureReason,
      @JsonProperty(required = true, value = JSON_PROPERTY_HINT) String hint,
      @JsonProperty(required = true, value = JSON_PROPERTY_RULE_COMPATIBLE_VERSION)
          Long ruleCompatibleVersion) {
    this.failedAt = failedAt;
    this.failureReason = failureReason;
    this.unparsed |= !failureReason.isValid();
    this.hint = hint;
    this.ruleCompatibleVersion = ruleCompatibleVersion;
  }

  public SecurityMonitoringScheduledRuleFailedExecution failedAt(Long failedAt) {
    this.failedAt = failedAt;
    return this;
  }

  /**
   * The time of the failure, in milliseconds since the Unix epoch.
   *
   * @return failedAt
   */
  @JsonProperty(JSON_PROPERTY_FAILED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getFailedAt() {
    return failedAt;
  }

  public void setFailedAt(Long failedAt) {
    this.failedAt = failedAt;
  }

  public SecurityMonitoringScheduledRuleFailedExecution failureReason(
      SecurityMonitoringScheduledRuleFailureReason failureReason) {
    this.failureReason = failureReason;
    this.unparsed |= !failureReason.isValid();
    return this;
  }

  /**
   * The failure category. <code>rule_configuration</code> means the rule, or the dataset it
   * references, can't run as written. <code>query_result_too_large</code> means the query result is
   * too large. <code>internal_error</code> means an internal error occurred, usually temporary.
   * <code>unknown</code> means the failure details are unavailable, for example because they aged
   * out of the history.
   *
   * @return failureReason
   */
  @JsonProperty(JSON_PROPERTY_FAILURE_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringScheduledRuleFailureReason getFailureReason() {
    return failureReason;
  }

  public void setFailureReason(SecurityMonitoringScheduledRuleFailureReason failureReason) {
    if (!failureReason.isValid()) {
      this.unparsed = true;
    }
    this.failureReason = failureReason;
  }

  public SecurityMonitoringScheduledRuleFailedExecution hint(String hint) {
    this.hint = hint;
    return this;
  }

  /**
   * A message about the failure.
   *
   * @return hint
   */
  @JsonProperty(JSON_PROPERTY_HINT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHint() {
    return hint;
  }

  public void setHint(String hint) {
    this.hint = hint;
  }

  public SecurityMonitoringScheduledRuleFailedExecution ruleCompatibleVersion(
      Long ruleCompatibleVersion) {
    this.ruleCompatibleVersion = ruleCompatibleVersion;
    return this;
  }

  /**
   * The compatible version of the rule when the execution failed. Compare with <code>
   * currentRuleCompatibleVersion</code> to see whether the failure occurred on the current version.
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
   * @return SecurityMonitoringScheduledRuleFailedExecution
   */
  @JsonAnySetter
  public SecurityMonitoringScheduledRuleFailedExecution putAdditionalProperty(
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

  /** Return true if this SecurityMonitoringScheduledRuleFailedExecution object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringScheduledRuleFailedExecution securityMonitoringScheduledRuleFailedExecution =
        (SecurityMonitoringScheduledRuleFailedExecution) o;
    return Objects.equals(this.failedAt, securityMonitoringScheduledRuleFailedExecution.failedAt)
        && Objects.equals(
            this.failureReason, securityMonitoringScheduledRuleFailedExecution.failureReason)
        && Objects.equals(this.hint, securityMonitoringScheduledRuleFailedExecution.hint)
        && Objects.equals(
            this.ruleCompatibleVersion,
            securityMonitoringScheduledRuleFailedExecution.ruleCompatibleVersion)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringScheduledRuleFailedExecution.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(failedAt, failureReason, hint, ruleCompatibleVersion, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringScheduledRuleFailedExecution {\n");
    sb.append("    failedAt: ").append(toIndentedString(failedAt)).append("\n");
    sb.append("    failureReason: ").append(toIndentedString(failureReason)).append("\n");
    sb.append("    hint: ").append(toIndentedString(hint)).append("\n");
    sb.append("    ruleCompatibleVersion: ")
        .append(toIndentedString(ruleCompatibleVersion))
        .append("\n");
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
