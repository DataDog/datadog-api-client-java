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
 * Summary of the latest reconciliation job for the configuration policy, or <code>null</code> if
 * none has run.
 */
@JsonPropertyOrder({
  FleetConfigPolicyV2ReconciliationSummary.JSON_PROPERTY_COUNTS_PER_STATUS,
  FleetConfigPolicyV2ReconciliationSummary.JSON_PROPERTY_END_TIME_UNIX,
  FleetConfigPolicyV2ReconciliationSummary.JSON_PROPERTY_HIGH_LEVEL_STATUS,
  FleetConfigPolicyV2ReconciliationSummary.JSON_PROPERTY_JOB_ID,
  FleetConfigPolicyV2ReconciliationSummary.JSON_PROPERTY_START_TIME_UNIX
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FleetConfigPolicyV2ReconciliationSummary {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNTS_PER_STATUS = "counts_per_status";
  private Map<String, Long> countsPerStatus = new HashMap<String, Long>();

  public static final String JSON_PROPERTY_END_TIME_UNIX = "end_time_unix";
  private Long endTimeUnix;

  public static final String JSON_PROPERTY_HIGH_LEVEL_STATUS = "high_level_status";
  private String highLevelStatus;

  public static final String JSON_PROPERTY_JOB_ID = "job_id";
  private String jobId;

  public static final String JSON_PROPERTY_START_TIME_UNIX = "start_time_unix";
  private Long startTimeUnix;

  public FleetConfigPolicyV2ReconciliationSummary() {}

  @JsonCreator
  public FleetConfigPolicyV2ReconciliationSummary(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNTS_PER_STATUS)
          Map<String, Long> countsPerStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_END_TIME_UNIX) Long endTimeUnix,
      @JsonProperty(required = true, value = JSON_PROPERTY_HIGH_LEVEL_STATUS)
          String highLevelStatus,
      @JsonProperty(required = true, value = JSON_PROPERTY_JOB_ID) String jobId,
      @JsonProperty(required = true, value = JSON_PROPERTY_START_TIME_UNIX) Long startTimeUnix) {
    this.countsPerStatus = countsPerStatus;
    this.endTimeUnix = endTimeUnix;
    if (endTimeUnix != null) {}
    this.highLevelStatus = highLevelStatus;
    this.jobId = jobId;
    this.startTimeUnix = startTimeUnix;
  }

  public FleetConfigPolicyV2ReconciliationSummary countsPerStatus(
      Map<String, Long> countsPerStatus) {
    this.countsPerStatus = countsPerStatus;
    return this;
  }

  public FleetConfigPolicyV2ReconciliationSummary putCountsPerStatusItem(
      String key, Long countsPerStatusItem) {
    this.countsPerStatus.put(key, countsPerStatusItem);
    return this;
  }

  /**
   * Number of hosts in each reconciliation status.
   *
   * @return countsPerStatus
   */
  @JsonProperty(JSON_PROPERTY_COUNTS_PER_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Long> getCountsPerStatus() {
    return countsPerStatus;
  }

  public void setCountsPerStatus(Map<String, Long> countsPerStatus) {
    this.countsPerStatus = countsPerStatus;
  }

  public FleetConfigPolicyV2ReconciliationSummary endTimeUnix(Long endTimeUnix) {
    this.endTimeUnix = endTimeUnix;
    if (endTimeUnix != null) {}
    return this;
  }

  /**
   * Unix timestamp in seconds when the reconciliation job finished, or <code>null</code> if still
   * running.
   *
   * @return endTimeUnix
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_END_TIME_UNIX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEndTimeUnix() {
    return endTimeUnix;
  }

  public void setEndTimeUnix(Long endTimeUnix) {
    this.endTimeUnix = endTimeUnix;
  }

  public FleetConfigPolicyV2ReconciliationSummary highLevelStatus(String highLevelStatus) {
    this.highLevelStatus = highLevelStatus;
    return this;
  }

  /**
   * High-level execution status of the reconciliation job.
   *
   * @return highLevelStatus
   */
  @JsonProperty(JSON_PROPERTY_HIGH_LEVEL_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHighLevelStatus() {
    return highLevelStatus;
  }

  public void setHighLevelStatus(String highLevelStatus) {
    this.highLevelStatus = highLevelStatus;
  }

  public FleetConfigPolicyV2ReconciliationSummary jobId(String jobId) {
    this.jobId = jobId;
    return this;
  }

  /**
   * Unique identifier of the latest reconciliation job.
   *
   * @return jobId
   */
  @JsonProperty(JSON_PROPERTY_JOB_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getJobId() {
    return jobId;
  }

  public void setJobId(String jobId) {
    this.jobId = jobId;
  }

  public FleetConfigPolicyV2ReconciliationSummary startTimeUnix(Long startTimeUnix) {
    this.startTimeUnix = startTimeUnix;
    return this;
  }

  /**
   * Unix timestamp in seconds when the reconciliation job started.
   *
   * @return startTimeUnix
   */
  @JsonProperty(JSON_PROPERTY_START_TIME_UNIX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getStartTimeUnix() {
    return startTimeUnix;
  }

  public void setStartTimeUnix(Long startTimeUnix) {
    this.startTimeUnix = startTimeUnix;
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
   * @return FleetConfigPolicyV2ReconciliationSummary
   */
  @JsonAnySetter
  public FleetConfigPolicyV2ReconciliationSummary putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FleetConfigPolicyV2ReconciliationSummary object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FleetConfigPolicyV2ReconciliationSummary fleetConfigPolicyV2ReconciliationSummary =
        (FleetConfigPolicyV2ReconciliationSummary) o;
    return Objects.equals(
            this.countsPerStatus, fleetConfigPolicyV2ReconciliationSummary.countsPerStatus)
        && Objects.equals(this.endTimeUnix, fleetConfigPolicyV2ReconciliationSummary.endTimeUnix)
        && Objects.equals(
            this.highLevelStatus, fleetConfigPolicyV2ReconciliationSummary.highLevelStatus)
        && Objects.equals(this.jobId, fleetConfigPolicyV2ReconciliationSummary.jobId)
        && Objects.equals(
            this.startTimeUnix, fleetConfigPolicyV2ReconciliationSummary.startTimeUnix)
        && Objects.equals(
            this.additionalProperties,
            fleetConfigPolicyV2ReconciliationSummary.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        countsPerStatus, endTimeUnix, highLevelStatus, jobId, startTimeUnix, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FleetConfigPolicyV2ReconciliationSummary {\n");
    sb.append("    countsPerStatus: ").append(toIndentedString(countsPerStatus)).append("\n");
    sb.append("    endTimeUnix: ").append(toIndentedString(endTimeUnix)).append("\n");
    sb.append("    highLevelStatus: ").append(toIndentedString(highLevelStatus)).append("\n");
    sb.append("    jobId: ").append(toIndentedString(jobId)).append("\n");
    sb.append("    startTimeUnix: ").append(toIndentedString(startTimeUnix)).append("\n");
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
