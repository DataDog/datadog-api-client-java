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

/** The most recent execution failure on the current compatible version. */
@JsonPropertyOrder({
  SecurityMonitoringScheduledRuleLastFailure.JSON_PROPERTY_FAILED_AT,
  SecurityMonitoringScheduledRuleLastFailure.JSON_PROPERTY_FAILURE_REASON,
  SecurityMonitoringScheduledRuleLastFailure.JSON_PROPERTY_HINT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringScheduledRuleLastFailure {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FAILED_AT = "failedAt";
  private Long failedAt;

  public static final String JSON_PROPERTY_FAILURE_REASON = "failureReason";
  private SecurityMonitoringScheduledRuleFailureReason failureReason;

  public static final String JSON_PROPERTY_HINT = "hint";
  private String hint;

  public SecurityMonitoringScheduledRuleLastFailure() {}

  @JsonCreator
  public SecurityMonitoringScheduledRuleLastFailure(
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILED_AT) Long failedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILURE_REASON)
          SecurityMonitoringScheduledRuleFailureReason failureReason,
      @JsonProperty(required = true, value = JSON_PROPERTY_HINT) String hint) {
    this.failedAt = failedAt;
    this.failureReason = failureReason;
    this.unparsed |= !failureReason.isValid();
    this.hint = hint;
  }

  public SecurityMonitoringScheduledRuleLastFailure failedAt(Long failedAt) {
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

  public SecurityMonitoringScheduledRuleLastFailure failureReason(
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

  public SecurityMonitoringScheduledRuleLastFailure hint(String hint) {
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
   * @return SecurityMonitoringScheduledRuleLastFailure
   */
  @JsonAnySetter
  public SecurityMonitoringScheduledRuleLastFailure putAdditionalProperty(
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

  /** Return true if this SecurityMonitoringScheduledRuleLastFailure object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringScheduledRuleLastFailure securityMonitoringScheduledRuleLastFailure =
        (SecurityMonitoringScheduledRuleLastFailure) o;
    return Objects.equals(this.failedAt, securityMonitoringScheduledRuleLastFailure.failedAt)
        && Objects.equals(
            this.failureReason, securityMonitoringScheduledRuleLastFailure.failureReason)
        && Objects.equals(this.hint, securityMonitoringScheduledRuleLastFailure.hint)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringScheduledRuleLastFailure.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(failedAt, failureReason, hint, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringScheduledRuleLastFailure {\n");
    sb.append("    failedAt: ").append(toIndentedString(failedAt)).append("\n");
    sb.append("    failureReason: ").append(toIndentedString(failureReason)).append("\n");
    sb.append("    hint: ").append(toIndentedString(hint)).append("\n");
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
