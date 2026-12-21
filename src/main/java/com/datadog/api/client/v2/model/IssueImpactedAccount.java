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

/** An account affected by the issue. */
@JsonPropertyOrder({
  IssueImpactedAccount.JSON_PROPERTY_ERROR_COUNT,
  IssueImpactedAccount.JSON_PROPERTY_ID,
  IssueImpactedAccount.JSON_PROPERTY_NAME,
  IssueImpactedAccount.JSON_PROPERTY_SEGMENT_IDS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueImpactedAccount {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ERROR_COUNT = "error_count";
  private Long errorCount;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SEGMENT_IDS = "segment_ids";
  private List<String> segmentIds = new ArrayList<>();

  public IssueImpactedAccount() {}

  @JsonCreator
  public IssueImpactedAccount(
      @JsonProperty(required = true, value = JSON_PROPERTY_ERROR_COUNT) Long errorCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEGMENT_IDS) List<String> segmentIds) {
    this.errorCount = errorCount;
    this.id = id;
    this.segmentIds = segmentIds;
  }

  public IssueImpactedAccount errorCount(Long errorCount) {
    this.errorCount = errorCount;
    return this;
  }

  /**
   * Number of the issue's error events for this account.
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

  public IssueImpactedAccount id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Account ID, from the <code>account.id</code> attribute.
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public IssueImpactedAccount name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Account name from the errors or, if absent, from the Product Analytics account profile. Omitted
   * when unavailable.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public IssueImpactedAccount segmentIds(List<String> segmentIds) {
    this.segmentIds = segmentIds;
    return this;
  }

  public IssueImpactedAccount addSegmentIdsItem(String segmentIdsItem) {
    this.segmentIds.add(segmentIdsItem);
    return this;
  }

  /**
   * IDs of the requested segments the account belongs to.
   *
   * @return segmentIds
   */
  @JsonProperty(JSON_PROPERTY_SEGMENT_IDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getSegmentIds() {
    return segmentIds;
  }

  public void setSegmentIds(List<String> segmentIds) {
    this.segmentIds = segmentIds;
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
   * @return IssueImpactedAccount
   */
  @JsonAnySetter
  public IssueImpactedAccount putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueImpactedAccount object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueImpactedAccount issueImpactedAccount = (IssueImpactedAccount) o;
    return Objects.equals(this.errorCount, issueImpactedAccount.errorCount)
        && Objects.equals(this.id, issueImpactedAccount.id)
        && Objects.equals(this.name, issueImpactedAccount.name)
        && Objects.equals(this.segmentIds, issueImpactedAccount.segmentIds)
        && Objects.equals(this.additionalProperties, issueImpactedAccount.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(errorCount, id, name, segmentIds, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueImpactedAccount {\n");
    sb.append("    errorCount: ").append(toIndentedString(errorCount)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    segmentIds: ").append(toIndentedString(segmentIds)).append("\n");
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
