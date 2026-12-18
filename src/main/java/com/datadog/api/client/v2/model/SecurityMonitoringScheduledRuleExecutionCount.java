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
 * Recorded execution outcomes on the current compatible version for today and the previous 13 UTC
 * dates.
 */
@JsonPropertyOrder({
  SecurityMonitoringScheduledRuleExecutionCount.JSON_PROPERTY_FAILURES,
  SecurityMonitoringScheduledRuleExecutionCount.JSON_PROPERTY_TOTAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringScheduledRuleExecutionCount {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FAILURES = "failures";
  private Long failures;

  public static final String JSON_PROPERTY_TOTAL = "total";
  private Long total;

  public SecurityMonitoringScheduledRuleExecutionCount() {}

  @JsonCreator
  public SecurityMonitoringScheduledRuleExecutionCount(
      @JsonProperty(required = true, value = JSON_PROPERTY_FAILURES) Long failures,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL) Long total) {
    this.failures = failures;
    this.total = total;
  }

  public SecurityMonitoringScheduledRuleExecutionCount failures(Long failures) {
    this.failures = failures;
    return this;
  }

  /**
   * The number of executions recorded as failed.
   *
   * @return failures
   */
  @JsonProperty(JSON_PROPERTY_FAILURES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getFailures() {
    return failures;
  }

  public void setFailures(Long failures) {
    this.failures = failures;
  }

  public SecurityMonitoringScheduledRuleExecutionCount total(Long total) {
    this.total = total;
    return this;
  }

  /**
   * The total number of recorded execution outcomes.
   *
   * @return total
   */
  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotal() {
    return total;
  }

  public void setTotal(Long total) {
    this.total = total;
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
   * @return SecurityMonitoringScheduledRuleExecutionCount
   */
  @JsonAnySetter
  public SecurityMonitoringScheduledRuleExecutionCount putAdditionalProperty(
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

  /** Return true if this SecurityMonitoringScheduledRuleExecutionCount object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringScheduledRuleExecutionCount securityMonitoringScheduledRuleExecutionCount =
        (SecurityMonitoringScheduledRuleExecutionCount) o;
    return Objects.equals(this.failures, securityMonitoringScheduledRuleExecutionCount.failures)
        && Objects.equals(this.total, securityMonitoringScheduledRuleExecutionCount.total)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringScheduledRuleExecutionCount.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(failures, total, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringScheduledRuleExecutionCount {\n");
    sb.append("    failures: ").append(toIndentedString(failures)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
