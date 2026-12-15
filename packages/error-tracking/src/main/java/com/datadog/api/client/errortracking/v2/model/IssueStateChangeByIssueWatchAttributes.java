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

/** A state change made by a snooze, when the snooze starts or when its conditions are met. */
@JsonPropertyOrder({
  IssueStateChangeByIssueWatchAttributes.JSON_PROPERTY_CREATED_AT,
  IssueStateChangeByIssueWatchAttributes.JSON_PROPERTY_NEXT,
  IssueStateChangeByIssueWatchAttributes.JSON_PROPERTY_PREVIOUS,
  IssueStateChangeByIssueWatchAttributes.JSON_PROPERTY_REASON,
  IssueStateChangeByIssueWatchAttributes.JSON_PROPERTY_WATCH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueStateChangeByIssueWatchAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_NEXT = "next";
  private IssueState next;

  public static final String JSON_PROPERTY_PREVIOUS = "previous";
  private IssueState previous;

  public static final String JSON_PROPERTY_REASON = "reason";
  private IssueStateChangeByIssueWatchReason reason;

  public static final String JSON_PROPERTY_WATCH = "watch";
  private List<IssueStateChangeWatchCondition> watch = null;

  public IssueStateChangeByIssueWatchAttributes() {}

  @JsonCreator
  public IssueStateChangeByIssueWatchAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NEXT) IssueState next,
      @JsonProperty(required = true, value = JSON_PROPERTY_PREVIOUS) IssueState previous,
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON)
          IssueStateChangeByIssueWatchReason reason) {
    this.createdAt = createdAt;
    this.next = next;
    this.unparsed |= !next.isValid();
    this.previous = previous;
    this.unparsed |= !previous.isValid();
    this.reason = reason;
    this.unparsed |= !reason.isValid();
  }

  public IssueStateChangeByIssueWatchAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Timestamp of the state change.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public IssueStateChangeByIssueWatchAttributes next(IssueState next) {
    this.next = next;
    this.unparsed |= !next.isValid();
    return this;
  }

  /**
   * State of the issue
   *
   * @return next
   */
  @JsonProperty(JSON_PROPERTY_NEXT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueState getNext() {
    return next;
  }

  public void setNext(IssueState next) {
    if (!next.isValid()) {
      this.unparsed = true;
    }
    this.next = next;
  }

  public IssueStateChangeByIssueWatchAttributes previous(IssueState previous) {
    this.previous = previous;
    this.unparsed |= !previous.isValid();
    return this;
  }

  /**
   * State of the issue
   *
   * @return previous
   */
  @JsonProperty(JSON_PROPERTY_PREVIOUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueState getPrevious() {
    return previous;
  }

  public void setPrevious(IssueState previous) {
    if (!previous.isValid()) {
      this.unparsed = true;
    }
    this.previous = previous;
  }

  public IssueStateChangeByIssueWatchAttributes reason(IssueStateChangeByIssueWatchReason reason) {
    this.reason = reason;
    this.unparsed |= !reason.isValid();
    return this;
  }

  /**
   * Why the issue state changed.
   *
   * @return reason
   */
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueStateChangeByIssueWatchReason getReason() {
    return reason;
  }

  public void setReason(IssueStateChangeByIssueWatchReason reason) {
    if (!reason.isValid()) {
      this.unparsed = true;
    }
    this.reason = reason;
  }

  public IssueStateChangeByIssueWatchAttributes watch(List<IssueStateChangeWatchCondition> watch) {
    this.watch = watch;
    if (watch != null) {
      for (IssueStateChangeWatchCondition item : watch) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public IssueStateChangeByIssueWatchAttributes addWatchItem(
      IssueStateChangeWatchCondition watchItem) {
    if (this.watch == null) {
      this.watch = new ArrayList<>();
    }
    this.watch.add(watchItem);
    this.unparsed |= watchItem.unparsed;
    return this;
  }

  /**
   * Leaf conditions of the watch that were met, flattened out of <code>ANY</code> and <code>ALL
   * </code>. Present when the snooze ends and absent when it starts.
   *
   * @return watch
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WATCH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<IssueStateChangeWatchCondition> getWatch() {
    return watch;
  }

  public void setWatch(List<IssueStateChangeWatchCondition> watch) {
    this.watch = watch;
    if (watch != null) {
      for (IssueStateChangeWatchCondition item : watch) {
        this.unparsed |= item.unparsed;
      }
    }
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
   * @return IssueStateChangeByIssueWatchAttributes
   */
  @JsonAnySetter
  public IssueStateChangeByIssueWatchAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueStateChangeByIssueWatchAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueStateChangeByIssueWatchAttributes issueStateChangeByIssueWatchAttributes =
        (IssueStateChangeByIssueWatchAttributes) o;
    return Objects.equals(this.createdAt, issueStateChangeByIssueWatchAttributes.createdAt)
        && Objects.equals(this.next, issueStateChangeByIssueWatchAttributes.next)
        && Objects.equals(this.previous, issueStateChangeByIssueWatchAttributes.previous)
        && Objects.equals(this.reason, issueStateChangeByIssueWatchAttributes.reason)
        && Objects.equals(this.watch, issueStateChangeByIssueWatchAttributes.watch)
        && Objects.equals(
            this.additionalProperties, issueStateChangeByIssueWatchAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, next, previous, reason, watch, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueStateChangeByIssueWatchAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    next: ").append(toIndentedString(next)).append("\n");
    sb.append("    previous: ").append(toIndentedString(previous)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    watch: ").append(toIndentedString(watch)).append("\n");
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
