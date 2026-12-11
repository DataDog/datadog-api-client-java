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

/** A state change caused by a pull request linked to the issue, such as the merge of a fix. */
@JsonPropertyOrder({
  IssueStateChangeByPullRequestLinkAttributes.JSON_PROPERTY_CREATED_AT,
  IssueStateChangeByPullRequestLinkAttributes.JSON_PROPERTY_NEXT,
  IssueStateChangeByPullRequestLinkAttributes.JSON_PROPERTY_PREVIOUS,
  IssueStateChangeByPullRequestLinkAttributes.JSON_PROPERTY_PULL_REQUEST,
  IssueStateChangeByPullRequestLinkAttributes.JSON_PROPERTY_REASON
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueStateChangeByPullRequestLinkAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_NEXT = "next";
  private IssueState next;

  public static final String JSON_PROPERTY_PREVIOUS = "previous";
  private IssueState previous;

  public static final String JSON_PROPERTY_PULL_REQUEST = "pull_request";
  private IssueStateChangePullRequest pullRequest;

  public static final String JSON_PROPERTY_REASON = "reason";
  private IssueStateChangeByPullRequestLinkReason reason;

  public IssueStateChangeByPullRequestLinkAttributes() {}

  @JsonCreator
  public IssueStateChangeByPullRequestLinkAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NEXT) IssueState next,
      @JsonProperty(required = true, value = JSON_PROPERTY_PREVIOUS) IssueState previous,
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON)
          IssueStateChangeByPullRequestLinkReason reason) {
    this.createdAt = createdAt;
    this.next = next;
    this.unparsed |= !next.isValid();
    this.previous = previous;
    this.unparsed |= !previous.isValid();
    this.reason = reason;
    this.unparsed |= !reason.isValid();
  }

  public IssueStateChangeByPullRequestLinkAttributes createdAt(OffsetDateTime createdAt) {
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

  public IssueStateChangeByPullRequestLinkAttributes next(IssueState next) {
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

  public IssueStateChangeByPullRequestLinkAttributes previous(IssueState previous) {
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

  public IssueStateChangeByPullRequestLinkAttributes pullRequest(
      IssueStateChangePullRequest pullRequest) {
    this.pullRequest = pullRequest;
    this.unparsed |= pullRequest.unparsed;
    return this;
  }

  /**
   * The pull request event that changed the state.
   *
   * @return pullRequest
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PULL_REQUEST)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IssueStateChangePullRequest getPullRequest() {
    return pullRequest;
  }

  public void setPullRequest(IssueStateChangePullRequest pullRequest) {
    this.pullRequest = pullRequest;
    if (pullRequest != null) {
      this.unparsed |= pullRequest.unparsed;
    }
  }

  public IssueStateChangeByPullRequestLinkAttributes reason(
      IssueStateChangeByPullRequestLinkReason reason) {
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
  public IssueStateChangeByPullRequestLinkReason getReason() {
    return reason;
  }

  public void setReason(IssueStateChangeByPullRequestLinkReason reason) {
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
   * @return IssueStateChangeByPullRequestLinkAttributes
   */
  @JsonAnySetter
  public IssueStateChangeByPullRequestLinkAttributes putAdditionalProperty(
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

  /** Return true if this IssueStateChangeByPullRequestLinkAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueStateChangeByPullRequestLinkAttributes issueStateChangeByPullRequestLinkAttributes =
        (IssueStateChangeByPullRequestLinkAttributes) o;
    return Objects.equals(this.createdAt, issueStateChangeByPullRequestLinkAttributes.createdAt)
        && Objects.equals(this.next, issueStateChangeByPullRequestLinkAttributes.next)
        && Objects.equals(this.previous, issueStateChangeByPullRequestLinkAttributes.previous)
        && Objects.equals(this.pullRequest, issueStateChangeByPullRequestLinkAttributes.pullRequest)
        && Objects.equals(this.reason, issueStateChangeByPullRequestLinkAttributes.reason)
        && Objects.equals(
            this.additionalProperties,
            issueStateChangeByPullRequestLinkAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdAt, next, previous, pullRequest, reason, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueStateChangeByPullRequestLinkAttributes {\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    next: ").append(toIndentedString(next)).append("\n");
    sb.append("    previous: ").append(toIndentedString(previous)).append("\n");
    sb.append("    pullRequest: ").append(toIndentedString(pullRequest)).append("\n");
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
