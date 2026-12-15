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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A resolution made by Error Tracking because the issue stopped occurring and the versions where it
 * was detected no longer run.
 */
@JsonPropertyOrder({
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_CREATED_AT,
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_ISSUE_LAST_SEEN,
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_ISSUE_LAST_SEEN_VERSION,
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_NEXT,
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_PREVIOUS,
  IssueStateChangeByAutoResolveVersionAwareAttributes.JSON_PROPERTY_REASON
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueStateChangeByAutoResolveVersionAwareAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_ISSUE_LAST_SEEN = "issue_last_seen";
  private OffsetDateTime issueLastSeen;

  public static final String JSON_PROPERTY_ISSUE_LAST_SEEN_VERSION = "issue_last_seen_version";
  private String issueLastSeenVersion;

  public static final String JSON_PROPERTY_NEXT = "next";
  private IssueState next;

  public static final String JSON_PROPERTY_PREVIOUS = "previous";
  private IssueState previous;

  public static final String JSON_PROPERTY_REASON = "reason";
  private IssueStateChangeByAutoResolveVersionAwareReason reason;

  public IssueStateChangeByAutoResolveVersionAwareAttributes() {}

  @JsonCreator
  public IssueStateChangeByAutoResolveVersionAwareAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NEXT) IssueState next,
      @JsonProperty(required = true, value = JSON_PROPERTY_PREVIOUS) IssueState previous,
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON)
          IssueStateChangeByAutoResolveVersionAwareReason reason) {
    this.createdAt = createdAt;
    this.next = next;
    this.unparsed |= !next.isValid();
    this.previous = previous;
    this.unparsed |= !previous.isValid();
    this.reason = reason;
    this.unparsed |= !reason.isValid();
  }

  public IssueStateChangeByAutoResolveVersionAwareAttributes createdAt(OffsetDateTime createdAt) {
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

  public IssueStateChangeByAutoResolveVersionAwareAttributes issueLastSeen(
      OffsetDateTime issueLastSeen) {
    this.issueLastSeen = issueLastSeen;
    return this;
  }

  /**
   * Timestamp of the last error of the issue before it was resolved.
   *
   * @return issueLastSeen
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ISSUE_LAST_SEEN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getIssueLastSeen() {
    return issueLastSeen;
  }

  public void setIssueLastSeen(OffsetDateTime issueLastSeen) {
    this.issueLastSeen = issueLastSeen;
  }

  public IssueStateChangeByAutoResolveVersionAwareAttributes issueLastSeenVersion(
      String issueLastSeenVersion) {
    this.issueLastSeenVersion = issueLastSeenVersion;
    return this;
  }

  /**
   * Version of the last error of the issue before it was resolved.
   *
   * @return issueLastSeenVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ISSUE_LAST_SEEN_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIssueLastSeenVersion() {
    return issueLastSeenVersion;
  }

  public void setIssueLastSeenVersion(String issueLastSeenVersion) {
    this.issueLastSeenVersion = issueLastSeenVersion;
  }

  public IssueStateChangeByAutoResolveVersionAwareAttributes next(IssueState next) {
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

  public IssueStateChangeByAutoResolveVersionAwareAttributes previous(IssueState previous) {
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

  public IssueStateChangeByAutoResolveVersionAwareAttributes reason(
      IssueStateChangeByAutoResolveVersionAwareReason reason) {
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
  public IssueStateChangeByAutoResolveVersionAwareReason getReason() {
    return reason;
  }

  public void setReason(IssueStateChangeByAutoResolveVersionAwareReason reason) {
    if (!reason.isValid()) {
      this.unparsed = true;
    }
    this.reason = reason;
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
   * @return IssueStateChangeByAutoResolveVersionAwareAttributes
   */
  @JsonAnySetter
  public IssueStateChangeByAutoResolveVersionAwareAttributes putAdditionalProperty(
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
   * Return true if this IssueStateChangeByAutoResolveVersionAwareAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueStateChangeByAutoResolveVersionAwareAttributes
        issueStateChangeByAutoResolveVersionAwareAttributes =
            (IssueStateChangeByAutoResolveVersionAwareAttributes) o;
    return Objects.equals(
            this.createdAt, issueStateChangeByAutoResolveVersionAwareAttributes.createdAt)
        && Objects.equals(
            this.issueLastSeen, issueStateChangeByAutoResolveVersionAwareAttributes.issueLastSeen)
        && Objects.equals(
            this.issueLastSeenVersion,
            issueStateChangeByAutoResolveVersionAwareAttributes.issueLastSeenVersion)
        && Objects.equals(this.next, issueStateChangeByAutoResolveVersionAwareAttributes.next)
        && Objects.equals(
            this.previous, issueStateChangeByAutoResolveVersionAwareAttributes.previous)
        && Objects.equals(this.reason, issueStateChangeByAutoResolveVersionAwareAttributes.reason)
        && Objects.equals(
            this.additionalProperties,
            issueStateChangeByAutoResolveVersionAwareAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdAt,
        issueLastSeen,
        issueLastSeenVersion,
        next,
        previous,
        reason,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueStateChangeByAutoResolveVersionAwareAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    issueLastSeen: ").append(toIndentedString(issueLastSeen)).append("\n");
    sb.append("    issueLastSeenVersion: ")
        .append(toIndentedString(issueLastSeenVersion))
        .append("\n");
    sb.append("    next: ").append(toIndentedString(next)).append("\n");
    sb.append("    previous: ").append(toIndentedString(previous)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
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
