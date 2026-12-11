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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Skipped error counts for one source and skip reason. */
@JsonPropertyOrder({
  ErrorTrackingSkippedErrors.JSON_PROPERTY_CATEGORY,
  ErrorTrackingSkippedErrors.JSON_PROPERTY_COUNT,
  ErrorTrackingSkippedErrors.JSON_PROPERTY_QUERY,
  ErrorTrackingSkippedErrors.JSON_PROPERTY_REASON,
  ErrorTrackingSkippedErrors.JSON_PROPERTY_SOURCE,
  ErrorTrackingSkippedErrors.JSON_PROPERTY_TOP
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingSkippedErrors {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private String category;

  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private ErrorTrackingIngestionSource source;

  public static final String JSON_PROPERTY_TOP = "top";
  private ErrorTrackingIngestionTop top;

  public ErrorTrackingSkippedErrors() {}

  @JsonCreator
  public ErrorTrackingSkippedErrors(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY) String category,
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON) String reason,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          ErrorTrackingIngestionSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOP) ErrorTrackingIngestionTop top) {
    this.category = category;
    this.count = count;
    this.query = query;
    this.reason = reason;
    this.source = source;
    this.unparsed |= !source.isValid();
    this.top = top;
    this.unparsed |= top.unparsed;
  }

  public ErrorTrackingSkippedErrors category(String category) {
    this.category = category;
    return this;
  }

  /**
   * Category of the skip reason.
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public ErrorTrackingSkippedErrors count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of skipped errors for this source and reason.
   *
   * @return count
   */
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public ErrorTrackingSkippedErrors query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Event search query that finds these skipped errors on the source.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public ErrorTrackingSkippedErrors reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Identifier of the skip reason stored on skipped events.
   *
   * @return reason
   */
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public ErrorTrackingSkippedErrors source(ErrorTrackingIngestionSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Error Tracking ingestion source.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ErrorTrackingIngestionSource getSource() {
    return source;
  }

  public void setSource(ErrorTrackingIngestionSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public ErrorTrackingSkippedErrors top(ErrorTrackingIngestionTop top) {
    this.top = top;
    this.unparsed |= top.unparsed;
    return this;
  }

  /**
   * Top breakdown of where errors come from.
   *
   * @return top
   */
  @JsonProperty(JSON_PROPERTY_TOP)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ErrorTrackingIngestionTop getTop() {
    return top;
  }

  public void setTop(ErrorTrackingIngestionTop top) {
    this.top = top;
    if (top != null) {
      this.unparsed |= top.unparsed;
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
   * @return ErrorTrackingSkippedErrors
   */
  @JsonAnySetter
  public ErrorTrackingSkippedErrors putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingSkippedErrors object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingSkippedErrors errorTrackingSkippedErrors = (ErrorTrackingSkippedErrors) o;
    return Objects.equals(this.category, errorTrackingSkippedErrors.category)
        && Objects.equals(this.count, errorTrackingSkippedErrors.count)
        && Objects.equals(this.query, errorTrackingSkippedErrors.query)
        && Objects.equals(this.reason, errorTrackingSkippedErrors.reason)
        && Objects.equals(this.source, errorTrackingSkippedErrors.source)
        && Objects.equals(this.top, errorTrackingSkippedErrors.top)
        && Objects.equals(
            this.additionalProperties, errorTrackingSkippedErrors.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, count, query, reason, source, top, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingSkippedErrors {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    top: ").append(toIndentedString(top)).append("\n");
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
