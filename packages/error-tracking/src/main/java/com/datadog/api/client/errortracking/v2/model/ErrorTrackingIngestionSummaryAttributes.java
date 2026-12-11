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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of an Error Tracking ingestion summary. */
@JsonPropertyOrder({
  ErrorTrackingIngestionSummaryAttributes.JSON_PROPERTY_SKIPPED_ERRORS,
  ErrorTrackingIngestionSummaryAttributes.JSON_PROPERTY_TRACKED_ERRORS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingIngestionSummaryAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_SKIPPED_ERRORS = "skipped_errors";
  private List<ErrorTrackingSkippedErrors> skippedErrors = new ArrayList<>();

  public static final String JSON_PROPERTY_TRACKED_ERRORS = "tracked_errors";
  private List<ErrorTrackingTrackedErrors> trackedErrors = new ArrayList<>();

  public ErrorTrackingIngestionSummaryAttributes() {}

  @JsonCreator
  public ErrorTrackingIngestionSummaryAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_SKIPPED_ERRORS)
          List<ErrorTrackingSkippedErrors> skippedErrors,
      @JsonProperty(required = true, value = JSON_PROPERTY_TRACKED_ERRORS)
          List<ErrorTrackingTrackedErrors> trackedErrors) {
    this.skippedErrors = skippedErrors;
    for (ErrorTrackingSkippedErrors item : skippedErrors) {
      this.unparsed |= item.unparsed;
    }
    this.trackedErrors = trackedErrors;
    for (ErrorTrackingTrackedErrors item : trackedErrors) {
      this.unparsed |= item.unparsed;
    }
  }

  public ErrorTrackingIngestionSummaryAttributes skippedErrors(
      List<ErrorTrackingSkippedErrors> skippedErrors) {
    this.skippedErrors = skippedErrors;
    for (ErrorTrackingSkippedErrors item : skippedErrors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ErrorTrackingIngestionSummaryAttributes addSkippedErrorsItem(
      ErrorTrackingSkippedErrors skippedErrorsItem) {
    this.skippedErrors.add(skippedErrorsItem);
    this.unparsed |= skippedErrorsItem.unparsed;
    return this;
  }

  /**
   * Skipped error counts per source and skip reason.
   *
   * @return skippedErrors
   */
  @JsonProperty(JSON_PROPERTY_SKIPPED_ERRORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ErrorTrackingSkippedErrors> getSkippedErrors() {
    return skippedErrors;
  }

  public void setSkippedErrors(List<ErrorTrackingSkippedErrors> skippedErrors) {
    this.skippedErrors = skippedErrors;
    if (skippedErrors != null) {
      for (ErrorTrackingSkippedErrors item : skippedErrors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ErrorTrackingIngestionSummaryAttributes trackedErrors(
      List<ErrorTrackingTrackedErrors> trackedErrors) {
    this.trackedErrors = trackedErrors;
    for (ErrorTrackingTrackedErrors item : trackedErrors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ErrorTrackingIngestionSummaryAttributes addTrackedErrorsItem(
      ErrorTrackingTrackedErrors trackedErrorsItem) {
    this.trackedErrors.add(trackedErrorsItem);
    this.unparsed |= trackedErrorsItem.unparsed;
    return this;
  }

  /**
   * Tracked error counts per source.
   *
   * @return trackedErrors
   */
  @JsonProperty(JSON_PROPERTY_TRACKED_ERRORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ErrorTrackingTrackedErrors> getTrackedErrors() {
    return trackedErrors;
  }

  public void setTrackedErrors(List<ErrorTrackingTrackedErrors> trackedErrors) {
    this.trackedErrors = trackedErrors;
    if (trackedErrors != null) {
      for (ErrorTrackingTrackedErrors item : trackedErrors) {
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
   * @return ErrorTrackingIngestionSummaryAttributes
   */
  @JsonAnySetter
  public ErrorTrackingIngestionSummaryAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingIngestionSummaryAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingIngestionSummaryAttributes errorTrackingIngestionSummaryAttributes =
        (ErrorTrackingIngestionSummaryAttributes) o;
    return Objects.equals(this.skippedErrors, errorTrackingIngestionSummaryAttributes.skippedErrors)
        && Objects.equals(this.trackedErrors, errorTrackingIngestionSummaryAttributes.trackedErrors)
        && Objects.equals(
            this.additionalProperties,
            errorTrackingIngestionSummaryAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(skippedErrors, trackedErrors, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingIngestionSummaryAttributes {\n");
    sb.append("    skippedErrors: ").append(toIndentedString(skippedErrors)).append("\n");
    sb.append("    trackedErrors: ").append(toIndentedString(trackedErrors)).append("\n");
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
