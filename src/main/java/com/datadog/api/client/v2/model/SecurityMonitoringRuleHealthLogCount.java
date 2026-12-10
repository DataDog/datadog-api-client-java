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

/** The log count of a field for one day. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHealthLogCount.JSON_PROPERTY_COVERED_DATE,
  SecurityMonitoringRuleHealthLogCount.JSON_PROPERTY_LOG_COUNT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHealthLogCount {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COVERED_DATE = "coveredDate";
  private String coveredDate;

  public static final String JSON_PROPERTY_LOG_COUNT = "logCount";
  private Long logCount;

  public SecurityMonitoringRuleHealthLogCount() {}

  @JsonCreator
  public SecurityMonitoringRuleHealthLogCount(
      @JsonProperty(required = true, value = JSON_PROPERTY_COVERED_DATE) String coveredDate,
      @JsonProperty(required = true, value = JSON_PROPERTY_LOG_COUNT) Long logCount) {
    this.coveredDate = coveredDate;
    this.logCount = logCount;
  }

  public SecurityMonitoringRuleHealthLogCount coveredDate(String coveredDate) {
    this.coveredDate = coveredDate;
    return this;
  }

  /**
   * The day the log count covers, in <code>YYYY-MM-DD</code> format.
   *
   * @return coveredDate
   */
  @JsonProperty(JSON_PROPERTY_COVERED_DATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCoveredDate() {
    return coveredDate;
  }

  public void setCoveredDate(String coveredDate) {
    this.coveredDate = coveredDate;
  }

  public SecurityMonitoringRuleHealthLogCount logCount(Long logCount) {
    this.logCount = logCount;
    return this;
  }

  /**
   * The number of logs containing the field on that day.
   *
   * @return logCount
   */
  @JsonProperty(JSON_PROPERTY_LOG_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getLogCount() {
    return logCount;
  }

  public void setLogCount(Long logCount) {
    this.logCount = logCount;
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
   * @return SecurityMonitoringRuleHealthLogCount
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHealthLogCount putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityMonitoringRuleHealthLogCount object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHealthLogCount securityMonitoringRuleHealthLogCount =
        (SecurityMonitoringRuleHealthLogCount) o;
    return Objects.equals(this.coveredDate, securityMonitoringRuleHealthLogCount.coveredDate)
        && Objects.equals(this.logCount, securityMonitoringRuleHealthLogCount.logCount)
        && Objects.equals(
            this.additionalProperties, securityMonitoringRuleHealthLogCount.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(coveredDate, logCount, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHealthLogCount {\n");
    sb.append("    coveredDate: ").append(toIndentedString(coveredDate)).append("\n");
    sb.append("    logCount: ").append(toIndentedString(logCount)).append("\n");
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
