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
 * The accounts affected by the issue in the time window, from the errors' <code>account.id</code>
 * attribute. Errors without an account aren't counted.
 */
@JsonPropertyOrder({
  IssueImpactedAccountsAttributes.JSON_PROPERTY_ACCOUNTS,
  IssueImpactedAccountsAttributes.JSON_PROPERTY_DISTINCT_COUNT,
  IssueImpactedAccountsAttributes.JSON_PROPERTY_ERROR_COUNT,
  IssueImpactedAccountsAttributes.JSON_PROPERTY_SEGMENTS,
  IssueImpactedAccountsAttributes.JSON_PROPERTY_SEGMENTS_UNAVAILABLE,
  IssueImpactedAccountsAttributes.JSON_PROPERTY_TRUNCATED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueImpactedAccountsAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNTS = "accounts";
  private List<IssueImpactedAccount> accounts = new ArrayList<>();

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

  public IssueImpactedAccountsAttributes() {}

  @JsonCreator
  public IssueImpactedAccountsAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ACCOUNTS)
          List<IssueImpactedAccount> accounts,
      @JsonProperty(required = true, value = JSON_PROPERTY_DISTINCT_COUNT) Long distinctCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_ERROR_COUNT) Long errorCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEGMENTS)
          List<IssueImpactedSegment> segments,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEGMENTS_UNAVAILABLE)
          Boolean segmentsUnavailable,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRUNCATED) Boolean truncated) {
    this.accounts = accounts;
    for (IssueImpactedAccount item : accounts) {
      this.unparsed |= item.unparsed;
    }
    this.distinctCount = distinctCount;
    this.errorCount = errorCount;
    this.segments = segments;
    for (IssueImpactedSegment item : segments) {
      this.unparsed |= item.unparsed;
    }
    this.segmentsUnavailable = segmentsUnavailable;
    this.truncated = truncated;
  }

  public IssueImpactedAccountsAttributes accounts(List<IssueImpactedAccount> accounts) {
    this.accounts = accounts;
    for (IssueImpactedAccount item : accounts) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IssueImpactedAccountsAttributes addAccountsItem(IssueImpactedAccount accountsItem) {
    this.accounts.add(accountsItem);
    this.unparsed |= accountsItem.unparsed;
    return this;
  }

  /**
   * The <code>page[size]</code> accounts with the most errors, then up to 10,000 more accounts of
   * the requested segments, most errors first. With <code>filter[segment_only]</code>, only
   * accounts of the requested segments, up to <code>page[size]</code>.
   *
   * @return accounts
   */
  @JsonProperty(JSON_PROPERTY_ACCOUNTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<IssueImpactedAccount> getAccounts() {
    return accounts;
  }

  public void setAccounts(List<IssueImpactedAccount> accounts) {
    this.accounts = accounts;
    if (accounts != null) {
      for (IssueImpactedAccount item : accounts) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public IssueImpactedAccountsAttributes distinctCount(Long distinctCount) {
    this.distinctCount = distinctCount;
    return this;
  }

  /**
   * Exact number of distinct accounts affected by the issue in the time window.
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

  public IssueImpactedAccountsAttributes errorCount(Long errorCount) {
    this.errorCount = errorCount;
    return this;
  }

  /**
   * Number of the issue's error events tied to an account. An error reported by several sources,
   * such as an APM span and a log, counts once per source.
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

  public IssueImpactedAccountsAttributes segments(List<IssueImpactedSegment> segments) {
    this.segments = segments;
    for (IssueImpactedSegment item : segments) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public IssueImpactedAccountsAttributes addSegmentsItem(IssueImpactedSegment segmentsItem) {
    this.segments.add(segmentsItem);
    this.unparsed |= segmentsItem.unparsed;
    return this;
  }

  /**
   * One entry per requested segment found in the organization, in the requested order, including
   * segments without affected accounts. Empty without <code>filter[segment_ids]</code> or <code>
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

  public IssueImpactedAccountsAttributes segmentsUnavailable(Boolean segmentsUnavailable) {
    this.segmentsUnavailable = segmentsUnavailable;
    return this;
  }

  /**
   * Whether segment data couldn't be retrieved, for example because Product Analytics isn't enabled
   * for the organization. The accounts are still listed, with empty <code>segment_ids</code>.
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

  public IssueImpactedAccountsAttributes truncated(Boolean truncated) {
    this.truncated = truncated;
    return this;
  }

  /**
   * Whether the list omits affected accounts that it could include, because it reached its size
   * limit. With <code>filter[segment_only]</code>, only accounts of the requested segments count.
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
   * @return IssueImpactedAccountsAttributes
   */
  @JsonAnySetter
  public IssueImpactedAccountsAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueImpactedAccountsAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueImpactedAccountsAttributes issueImpactedAccountsAttributes =
        (IssueImpactedAccountsAttributes) o;
    return Objects.equals(this.accounts, issueImpactedAccountsAttributes.accounts)
        && Objects.equals(this.distinctCount, issueImpactedAccountsAttributes.distinctCount)
        && Objects.equals(this.errorCount, issueImpactedAccountsAttributes.errorCount)
        && Objects.equals(this.segments, issueImpactedAccountsAttributes.segments)
        && Objects.equals(
            this.segmentsUnavailable, issueImpactedAccountsAttributes.segmentsUnavailable)
        && Objects.equals(this.truncated, issueImpactedAccountsAttributes.truncated)
        && Objects.equals(
            this.additionalProperties, issueImpactedAccountsAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        accounts,
        distinctCount,
        errorCount,
        segments,
        segmentsUnavailable,
        truncated,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueImpactedAccountsAttributes {\n");
    sb.append("    accounts: ").append(toIndentedString(accounts)).append("\n");
    sb.append("    distinctCount: ").append(toIndentedString(distinctCount)).append("\n");
    sb.append("    errorCount: ").append(toIndentedString(errorCount)).append("\n");
    sb.append("    segments: ").append(toIndentedString(segments)).append("\n");
    sb.append("    segmentsUnavailable: ")
        .append(toIndentedString(segmentsUnavailable))
        .append("\n");
    sb.append("    truncated: ").append(toIndentedString(truncated)).append("\n");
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
