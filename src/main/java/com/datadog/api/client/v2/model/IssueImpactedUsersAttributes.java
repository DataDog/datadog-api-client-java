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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The users affected by the issue in the time window, from the errors' <code>usr.id</code>
 * attribute. Errors without a user aren't counted.
 */
@JsonPropertyOrder({
  IssueImpactedUsersAttributes.JSON_PROPERTY_DISTINCT_COUNT,
  IssueImpactedUsersAttributes.JSON_PROPERTY_ERROR_COUNT,
  IssueImpactedUsersAttributes.JSON_PROPERTY_SEGMENTS,
  IssueImpactedUsersAttributes.JSON_PROPERTY_SEGMENTS_UNAVAILABLE,
  IssueImpactedUsersAttributes.JSON_PROPERTY_TRUNCATED,
  IssueImpactedUsersAttributes.JSON_PROPERTY_USERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueImpactedUsersAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISTINCT_COUNT = "distinct_count";
  private Long distinctCount;

  public static final String JSON_PROPERTY_ERROR_COUNT = "error_count";
  private Long errorCount;

  public static final String JSON_PROPERTY_SEGMENTS = "segments";
  private List<IssueImpactedSegment> segments = new ArrayList<>();

  public static final String JSON_PROPERTY_SEGMENTS_UNAVAILABLE = "segments_unavailable";
  private Boolean segmentsUnavailable;

  public static final String JSON_PROPERTY_TRUNCATED = "truncated";
  private Boolean truncated;

  public static final String JSON_PROPERTY_USERS = "users";
  private List<IssueImpactedUser> users = new ArrayList<>();

  public IssueImpactedUsersAttributes() {}

  @JsonCreator
  public IssueImpactedUsersAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_DISTINCT_COUNT) Long distinctCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_ERROR_COUNT) Long errorCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEGMENTS)
          List<IssueImpactedSegment> segments,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEGMENTS_UNAVAILABLE)
          Boolean segmentsUnavailable,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRUNCATED) Boolean truncated,
      @JsonProperty(required = true, value = JSON_PROPERTY_USERS) List<IssueImpactedUser> users) {
    this.distinctCount = distinctCount;
    this.errorCount = errorCount;
    this.segments = segments;
    for (IssueImpactedSegment item : segments) {
      this.unparsed |= item.unparsed;
    }
    this.segmentsUnavailable = segmentsUnavailable;
    this.truncated = truncated;
    this.users = users;
    for (IssueImpactedUser item : users) {
      this.unparsed |= item.unparsed;
    }
  }

  public IssueImpactedUsersAttributes distinctCount(Long distinctCount) {
    this.distinctCount = distinctCount;
    return this;
  }

  /**
   * Exact number of distinct users affected by the issue in the time window.
   *
   * @return distinctCount
   */
  @JsonProperty(JSON_PROPERTY_DISTINCT_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getDistinctCount() {
    return distinctCount;
  }

  public void setDistinctCount(Long distinctCount) {
    this.distinctCount = distinctCount;
  }

  public IssueImpactedUsersAttributes errorCount(Long errorCount) {
    this.errorCount = errorCount;
    return this;
  }

  /**
   * Number of the issue's error events tied to a user. An error reported by several sources, such
   * as an APM span and a log, counts once per source.
   *
   * @return errorCount
   */
  @JsonProperty(JSON_PROPERTY_ERROR_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getErrorCount() {
    return errorCount;
  }

  public void setErrorCount(Long errorCount) {
    this.errorCount = errorCount;
  }

  public IssueImpactedUsersAttributes segments(List<IssueImpactedSegment> segments) {
    this.segments = segments;
    for (IssueImpactedSegment item : segments) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IssueImpactedUsersAttributes addSegmentsItem(IssueImpactedSegment segmentsItem) {
    this.segments.add(segmentsItem);
    this.unparsed |= segmentsItem.unparsed;
    return this;
  }

  /**
   * One entry per requested segment found in the organization, in the requested order, including
   * segments without affected users. Empty without <code>filter[segment_ids]</code> or <code>
   * filter[segment_names]</code>, or when <code>segments_unavailable</code> is true.
   *
   * @return segments
   */
  @JsonProperty(JSON_PROPERTY_SEGMENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<IssueImpactedSegment> getSegments() {
    return segments;
  }

  public void setSegments(List<IssueImpactedSegment> segments) {
    this.segments = segments;
    if (segments != null) {
      for (IssueImpactedSegment item : segments) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public IssueImpactedUsersAttributes segmentsUnavailable(Boolean segmentsUnavailable) {
    this.segmentsUnavailable = segmentsUnavailable;
    return this;
  }

  /**
   * Whether segment data couldn't be retrieved, for example because Product Analytics isn't enabled
   * for the organization. The users are still listed, with empty <code>segment_ids</code>.
   *
   * @return segmentsUnavailable
   */
  @JsonProperty(JSON_PROPERTY_SEGMENTS_UNAVAILABLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getSegmentsUnavailable() {
    return segmentsUnavailable;
  }

  public void setSegmentsUnavailable(Boolean segmentsUnavailable) {
    this.segmentsUnavailable = segmentsUnavailable;
  }

  public IssueImpactedUsersAttributes truncated(Boolean truncated) {
    this.truncated = truncated;
    return this;
  }

  /**
   * Whether the list omits affected users that it could include, because it reached its size limit.
   * With <code>filter[segment_only]</code>, only users of the requested segments count.
   *
   * @return truncated
   */
  @JsonProperty(JSON_PROPERTY_TRUNCATED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getTruncated() {
    return truncated;
  }

  public void setTruncated(Boolean truncated) {
    this.truncated = truncated;
  }

  public IssueImpactedUsersAttributes users(List<IssueImpactedUser> users) {
    this.users = users;
    for (IssueImpactedUser item : users) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IssueImpactedUsersAttributes addUsersItem(IssueImpactedUser usersItem) {
    this.users.add(usersItem);
    this.unparsed |= usersItem.unparsed;
    return this;
  }

  /**
   * The <code>page[size]</code> users with the most errors, then the <code>page[size]</code> users
   * with the most errors of each requested segment, most errors first. With <code>
   * filter[segment_only]</code>, only the users of each requested segment.
   *
   * @return users
   */
  @JsonProperty(JSON_PROPERTY_USERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<IssueImpactedUser> getUsers() {
    return users;
  }

  public void setUsers(List<IssueImpactedUser> users) {
    this.users = users;
    if (users != null) {
      for (IssueImpactedUser item : users) {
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
   * @return IssueImpactedUsersAttributes
   */
  @JsonAnySetter
  public IssueImpactedUsersAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueImpactedUsersAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueImpactedUsersAttributes issueImpactedUsersAttributes = (IssueImpactedUsersAttributes) o;
    return Objects.equals(this.distinctCount, issueImpactedUsersAttributes.distinctCount)
        && Objects.equals(this.errorCount, issueImpactedUsersAttributes.errorCount)
        && Objects.equals(this.segments, issueImpactedUsersAttributes.segments)
        && Objects.equals(
            this.segmentsUnavailable, issueImpactedUsersAttributes.segmentsUnavailable)
        && Objects.equals(this.truncated, issueImpactedUsersAttributes.truncated)
        && Objects.equals(this.users, issueImpactedUsersAttributes.users)
        && Objects.equals(
            this.additionalProperties, issueImpactedUsersAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        distinctCount,
        errorCount,
        segments,
        segmentsUnavailable,
        truncated,
        users,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueImpactedUsersAttributes {\n");
    sb.append("    distinctCount: ").append(toIndentedString(distinctCount)).append("\n");
    sb.append("    errorCount: ").append(toIndentedString(errorCount)).append("\n");
    sb.append("    segments: ").append(toIndentedString(segments)).append("\n");
    sb.append("    segmentsUnavailable: ")
        .append(toIndentedString(segmentsUnavailable))
        .append("\n");
    sb.append("    truncated: ").append(toIndentedString(truncated)).append("\n");
    sb.append("    users: ").append(toIndentedString(users)).append("\n");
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
