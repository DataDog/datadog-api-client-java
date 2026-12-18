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

/** The affected accounts or users that belong to a Product Analytics segment. */
@JsonPropertyOrder({
  IssueImpactedSegment.JSON_PROPERTY_DISTINCT_COUNT,
  IssueImpactedSegment.JSON_PROPERTY_ERROR_COUNT,
  IssueImpactedSegment.JSON_PROPERTY_ID,
  IssueImpactedSegment.JSON_PROPERTY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueImpactedSegment {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISTINCT_COUNT = "distinct_count";
  private Long distinctCount;

  public static final String JSON_PROPERTY_ERROR_COUNT = "error_count";
  private Long errorCount;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public IssueImpactedSegment() {}

  @JsonCreator
  public IssueImpactedSegment(
      @JsonProperty(required = true, value = JSON_PROPERTY_DISTINCT_COUNT) Long distinctCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_ERROR_COUNT) Long errorCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.distinctCount = distinctCount;
    this.errorCount = errorCount;
    this.id = id;
    this.name = name;
  }

  public IssueImpactedSegment distinctCount(Long distinctCount) {
    this.distinctCount = distinctCount;
    return this;
  }

  /**
   * Exact number of distinct affected accounts or users of the segment.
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

  public IssueImpactedSegment errorCount(Long errorCount) {
    this.errorCount = errorCount;
    return this;
  }

  /**
   * Number of the issue's error events for the accounts or users of the segment.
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

  public IssueImpactedSegment id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Segment ID.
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

  public IssueImpactedSegment name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Segment name.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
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
   * @return IssueImpactedSegment
   */
  @JsonAnySetter
  public IssueImpactedSegment putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueImpactedSegment object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueImpactedSegment issueImpactedSegment = (IssueImpactedSegment) o;
    return Objects.equals(this.distinctCount, issueImpactedSegment.distinctCount)
        && Objects.equals(this.errorCount, issueImpactedSegment.errorCount)
        && Objects.equals(this.id, issueImpactedSegment.id)
        && Objects.equals(this.name, issueImpactedSegment.name)
        && Objects.equals(this.additionalProperties, issueImpactedSegment.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(distinctCount, errorCount, id, name, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueImpactedSegment {\n");
    sb.append("    distinctCount: ").append(toIndentedString(distinctCount)).append("\n");
    sb.append("    errorCount: ").append(toIndentedString(errorCount)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
