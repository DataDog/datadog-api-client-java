/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A leaf condition of the watch that was met. Met conditions inside <code>ANY</code> and <code>ALL
 * </code> are listed flat, and a composite that was not met contributes none of its conditions.
 */
@JsonPropertyOrder({
  IssueStateChangeWatchCondition.JSON_PROPERTY_DEADLINE,
  IssueStateChangeWatchCondition.JSON_PROPERTY_DURATION,
  IssueStateChangeWatchCondition.JSON_PROPERTY_KIND,
  IssueStateChangeWatchCondition.JSON_PROPERTY_OBSERVED_COUNT,
  IssueStateChangeWatchCondition.JSON_PROPERTY_PROJECTION,
  IssueStateChangeWatchCondition.JSON_PROPERTY_THRESHOLD
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueStateChangeWatchCondition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEADLINE = "deadline";
  private OffsetDateTime deadline;

  public static final String JSON_PROPERTY_DURATION = "duration";
  private String duration;

  public static final String JSON_PROPERTY_KIND = "kind";
  private IssueStateChangeWatchConditionKind kind;

  public static final String JSON_PROPERTY_OBSERVED_COUNT = "observed_count";
  private Long observedCount;

  public static final String JSON_PROPERTY_PROJECTION = "projection";
  private List<String> projection = null;

  public static final String JSON_PROPERTY_THRESHOLD = "threshold";
  private Long threshold;

  public IssueStateChangeWatchCondition() {}

  @JsonCreator
  public IssueStateChangeWatchCondition(
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND)
          IssueStateChangeWatchConditionKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
  }

  public IssueStateChangeWatchCondition deadline(OffsetDateTime deadline) {
    this.deadline = deadline;
    return this;
  }

  /**
   * Timestamp when the <code>ELAPSED_TIME</code> condition was met.
   *
   * @return deadline
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEADLINE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getDeadline() {
    return deadline;
  }

  public void setDeadline(OffsetDateTime deadline) {
    this.deadline = deadline;
  }

  public IssueStateChangeWatchCondition duration(String duration) {
    this.duration = duration;
    return this;
  }

  /**
   * Time that must elapse for the condition to be met, as a Go duration string.
   *
   * @return duration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DURATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDuration() {
    return duration;
  }

  public void setDuration(String duration) {
    this.duration = duration;
  }

  public IssueStateChangeWatchCondition kind(IssueStateChangeWatchConditionKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
    return this;
  }

  /**
   * Kind of the watch condition that was met.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueStateChangeWatchConditionKind getKind() {
    return kind;
  }

  public void setKind(IssueStateChangeWatchConditionKind kind) {
    if (!kind.isValid()) {
      this.unparsed = true;
    }
    this.kind = kind;
  }

  public IssueStateChangeWatchCondition observedCount(Long observedCount) {
    this.observedCount = observedCount;
    return this;
  }

  /**
   * Count observed when the condition was met, in the same unit as <code>threshold</code>.
   *
   * @return observedCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OBSERVED_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getObservedCount() {
    return observedCount;
  }

  public void setObservedCount(Long observedCount) {
    this.observedCount = observedCount;
  }

  public IssueStateChangeWatchCondition projection(List<String> projection) {
    this.projection = projection;
    return this;
  }

  public IssueStateChangeWatchCondition addProjectionItem(String projectionItem) {
    if (this.projection == null) {
      this.projection = new ArrayList<>();
    }
    this.projection.add(projectionItem);
    return this;
  }

  /**
   * Attributes whose distinct values <code>CARDINALITY</code> counts.
   *
   * @return projection
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROJECTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getProjection() {
    return projection;
  }

  public void setProjection(List<String> projection) {
    this.projection = projection;
  }

  public IssueStateChangeWatchCondition threshold(Long threshold) {
    this.threshold = threshold;
    return this;
  }

  /**
   * Number of occurrences, or of distinct values for <code>CARDINALITY</code>, that triggers the
   * condition.
   *
   * @return threshold
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getThreshold() {
    return threshold;
  }

  public void setThreshold(Long threshold) {
    this.threshold = threshold;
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
   * @return IssueStateChangeWatchCondition
   */
  @JsonAnySetter
  public IssueStateChangeWatchCondition putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueStateChangeWatchCondition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueStateChangeWatchCondition issueStateChangeWatchCondition =
        (IssueStateChangeWatchCondition) o;
    return Objects.equals(this.deadline, issueStateChangeWatchCondition.deadline)
        && Objects.equals(this.duration, issueStateChangeWatchCondition.duration)
        && Objects.equals(this.kind, issueStateChangeWatchCondition.kind)
        && Objects.equals(this.observedCount, issueStateChangeWatchCondition.observedCount)
        && Objects.equals(this.projection, issueStateChangeWatchCondition.projection)
        && Objects.equals(this.threshold, issueStateChangeWatchCondition.threshold)
        && Objects.equals(
            this.additionalProperties, issueStateChangeWatchCondition.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        deadline, duration, kind, observedCount, projection, threshold, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueStateChangeWatchCondition {\n");
    sb.append("    deadline: ").append(toIndentedString(deadline)).append("\n");
    sb.append("    duration: ").append(toIndentedString(duration)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    observedCount: ").append(toIndentedString(observedCount)).append("\n");
    sb.append("    projection: ").append(toIndentedString(projection)).append("\n");
    sb.append("    threshold: ").append(toIndentedString(threshold)).append("\n");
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
