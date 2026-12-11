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

/** Attributes for the resume investigation response. */
@JsonPropertyOrder({
  ResumeInvestigationResponseDataAttributes.JSON_PROPERTY_ATTEMPT_NUMBER,
  ResumeInvestigationResponseDataAttributes.JSON_PROPERTY_JOB_ID,
  ResumeInvestigationResponseDataAttributes.JSON_PROPERTY_STEER_REQUEST_UUID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ResumeInvestigationResponseDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTEMPT_NUMBER = "attempt_number";
  private Integer attemptNumber;

  public static final String JSON_PROPERTY_JOB_ID = "job_id";
  private String jobId;

  public static final String JSON_PROPERTY_STEER_REQUEST_UUID = "steer_request_uuid";
  private String steerRequestUuid;

  public ResumeInvestigationResponseDataAttributes() {}

  @JsonCreator
  public ResumeInvestigationResponseDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTEMPT_NUMBER) Integer attemptNumber,
      @JsonProperty(required = true, value = JSON_PROPERTY_JOB_ID) String jobId,
      @JsonProperty(required = true, value = JSON_PROPERTY_STEER_REQUEST_UUID)
          String steerRequestUuid) {
    this.attemptNumber = attemptNumber;
    this.jobId = jobId;
    this.steerRequestUuid = steerRequestUuid;
  }

  public ResumeInvestigationResponseDataAttributes attemptNumber(Integer attemptNumber) {
    this.attemptNumber = attemptNumber;
    return this;
  }

  /**
   * The number of the resumed attempt. The original run is attempt <code>0</code>, and resumed
   * attempts are numbered from <code>1</code>. maximum: 2147483647
   *
   * @return attemptNumber
   */
  @JsonProperty(JSON_PROPERTY_ATTEMPT_NUMBER)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Integer getAttemptNumber() {
    return attemptNumber;
  }

  public void setAttemptNumber(Integer attemptNumber) {
    this.attemptNumber = attemptNumber;
  }

  public ResumeInvestigationResponseDataAttributes jobId(String jobId) {
    this.jobId = jobId;
    return this;
  }

  /**
   * The identifier of the job that runs the resumed attempt.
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

  public ResumeInvestigationResponseDataAttributes steerRequestUuid(String steerRequestUuid) {
    this.steerRequestUuid = steerRequestUuid;
    return this;
  }

  /**
   * The unique identifier of the follow-up message that starts the resumed attempt.
   *
   * @return steerRequestUuid
   */
  @JsonProperty(JSON_PROPERTY_STEER_REQUEST_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSteerRequestUuid() {
    return steerRequestUuid;
  }

  public void setSteerRequestUuid(String steerRequestUuid) {
    this.steerRequestUuid = steerRequestUuid;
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
   * @return ResumeInvestigationResponseDataAttributes
   */
  @JsonAnySetter
  public ResumeInvestigationResponseDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ResumeInvestigationResponseDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ResumeInvestigationResponseDataAttributes resumeInvestigationResponseDataAttributes =
        (ResumeInvestigationResponseDataAttributes) o;
    return Objects.equals(
            this.attemptNumber, resumeInvestigationResponseDataAttributes.attemptNumber)
        && Objects.equals(this.jobId, resumeInvestigationResponseDataAttributes.jobId)
        && Objects.equals(
            this.steerRequestUuid, resumeInvestigationResponseDataAttributes.steerRequestUuid)
        && Objects.equals(
            this.additionalProperties,
            resumeInvestigationResponseDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attemptNumber, jobId, steerRequestUuid, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResumeInvestigationResponseDataAttributes {\n");
    sb.append("    attemptNumber: ").append(toIndentedString(attemptNumber)).append("\n");
    sb.append("    jobId: ").append(toIndentedString(jobId)).append("\n");
    sb.append("    steerRequestUuid: ").append(toIndentedString(steerRequestUuid)).append("\n");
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
