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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The latest run of one step of a rule execution. <code>evaluation</code> computes the outcomes of
 * the rule; <code>indexing</code> makes them visible in scores and campaigns.
 */
@JsonPropertyOrder({
  RuleExecutionLifecycle.JSON_PROPERTY_COMPLETED_AT,
  RuleExecutionLifecycle.JSON_PROPERTY_LAST_SUCCESSFUL_STARTED_AT,
  RuleExecutionLifecycle.JSON_PROPERTY_STALE,
  RuleExecutionLifecycle.JSON_PROPERTY_STARTED_AT,
  RuleExecutionLifecycle.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RuleExecutionLifecycle {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPLETED_AT = "completed_at";
  private OffsetDateTime completedAt;

  public static final String JSON_PROPERTY_LAST_SUCCESSFUL_STARTED_AT =
      "last_successful_started_at";
  private OffsetDateTime lastSuccessfulStartedAt;

  public static final String JSON_PROPERTY_STALE = "stale";
  private Boolean stale;

  public static final String JSON_PROPERTY_STARTED_AT = "started_at";
  private OffsetDateTime startedAt;

  public static final String JSON_PROPERTY_STATUS = "status";
  private String status;

  public RuleExecutionLifecycle() {}

  @JsonCreator
  public RuleExecutionLifecycle(
      @JsonProperty(required = true, value = JSON_PROPERTY_STALE) Boolean stale,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) String status) {
    this.stale = stale;
    this.status = status;
  }

  public RuleExecutionLifecycle completedAt(OffsetDateTime completedAt) {
    this.completedAt = completedAt;
    return this;
  }

  /**
   * End time of the latest run. Omitted while it runs.
   *
   * @return completedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPLETED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCompletedAt() {
    return completedAt;
  }

  public void setCompletedAt(OffsetDateTime completedAt) {
    this.completedAt = completedAt;
  }

  public RuleExecutionLifecycle lastSuccessfulStartedAt(OffsetDateTime lastSuccessfulStartedAt) {
    this.lastSuccessfulStartedAt = lastSuccessfulStartedAt;
    return this;
  }

  /**
   * Start time of the latest successful run.
   *
   * @return lastSuccessfulStartedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_SUCCESSFUL_STARTED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getLastSuccessfulStartedAt() {
    return lastSuccessfulStartedAt;
  }

  public void setLastSuccessfulStartedAt(OffsetDateTime lastSuccessfulStartedAt) {
    this.lastSuccessfulStartedAt = lastSuccessfulStartedAt;
  }

  public RuleExecutionLifecycle stale(Boolean stale) {
    this.stale = stale;
    return this;
  }

  /**
   * True when the latest run has been <code>running</code> for too long and has probably stopped.
   *
   * @return stale
   */
  @JsonProperty(JSON_PROPERTY_STALE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getStale() {
    return stale;
  }

  public void setStale(Boolean stale) {
    this.stale = stale;
  }

  public RuleExecutionLifecycle startedAt(OffsetDateTime startedAt) {
    this.startedAt = startedAt;
    return this;
  }

  /**
   * Start time of the latest run.
   *
   * @return startedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STARTED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getStartedAt() {
    return startedAt;
  }

  public void setStartedAt(OffsetDateTime startedAt) {
    this.startedAt = startedAt;
  }

  public RuleExecutionLifecycle status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the latest run, such as <code>running</code>, <code>success</code>, or <code>error
   * </code>.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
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
   * @return RuleExecutionLifecycle
   */
  @JsonAnySetter
  public RuleExecutionLifecycle putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RuleExecutionLifecycle object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RuleExecutionLifecycle ruleExecutionLifecycle = (RuleExecutionLifecycle) o;
    return Objects.equals(this.completedAt, ruleExecutionLifecycle.completedAt)
        && Objects.equals(
            this.lastSuccessfulStartedAt, ruleExecutionLifecycle.lastSuccessfulStartedAt)
        && Objects.equals(this.stale, ruleExecutionLifecycle.stale)
        && Objects.equals(this.startedAt, ruleExecutionLifecycle.startedAt)
        && Objects.equals(this.status, ruleExecutionLifecycle.status)
        && Objects.equals(this.additionalProperties, ruleExecutionLifecycle.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        completedAt, lastSuccessfulStartedAt, stale, startedAt, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RuleExecutionLifecycle {\n");
    sb.append("    completedAt: ").append(toIndentedString(completedAt)).append("\n");
    sb.append("    lastSuccessfulStartedAt: ")
        .append(toIndentedString(lastSuccessfulStartedAt))
        .append("\n");
    sb.append("    stale: ").append(toIndentedString(stale)).append("\n");
    sb.append("    startedAt: ").append(toIndentedString(startedAt)).append("\n");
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
