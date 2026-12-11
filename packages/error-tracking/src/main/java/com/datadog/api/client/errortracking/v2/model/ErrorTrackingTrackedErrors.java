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

/** Tracked error counts for one source. */
@JsonPropertyOrder({
  ErrorTrackingTrackedErrors.JSON_PROPERTY_COUNT,
  ErrorTrackingTrackedErrors.JSON_PROPERTY_QUERY,
  ErrorTrackingTrackedErrors.JSON_PROPERTY_SOURCE,
  ErrorTrackingTrackedErrors.JSON_PROPERTY_TOP
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingTrackedErrors {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private ErrorTrackingIngestionSource source;

  public static final String JSON_PROPERTY_TOP = "top";
  private ErrorTrackingIngestionTop top;

  public ErrorTrackingTrackedErrors() {}

  @JsonCreator
  public ErrorTrackingTrackedErrors(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          ErrorTrackingIngestionSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOP) ErrorTrackingIngestionTop top) {
    this.count = count;
    this.query = query;
    this.source = source;
    this.unparsed |= !source.isValid();
    this.top = top;
    this.unparsed |= top.unparsed;
  }

  public ErrorTrackingTrackedErrors count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of tracked errors for this source.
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

  public ErrorTrackingTrackedErrors query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Event search query that finds these tracked errors on the source.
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

  public ErrorTrackingTrackedErrors source(ErrorTrackingIngestionSource source) {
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

  public ErrorTrackingTrackedErrors top(ErrorTrackingIngestionTop top) {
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
   * @return ErrorTrackingTrackedErrors
   */
  @JsonAnySetter
  public ErrorTrackingTrackedErrors putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingTrackedErrors object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingTrackedErrors errorTrackingTrackedErrors = (ErrorTrackingTrackedErrors) o;
    return Objects.equals(this.count, errorTrackingTrackedErrors.count)
        && Objects.equals(this.query, errorTrackingTrackedErrors.query)
        && Objects.equals(this.source, errorTrackingTrackedErrors.source)
        && Objects.equals(this.top, errorTrackingTrackedErrors.top)
        && Objects.equals(
            this.additionalProperties, errorTrackingTrackedErrors.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(count, query, source, top, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingTrackedErrors {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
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
