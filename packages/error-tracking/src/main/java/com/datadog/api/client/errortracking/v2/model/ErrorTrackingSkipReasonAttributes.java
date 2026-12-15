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

/** Attributes of an Error Tracking skip reason. */
@JsonPropertyOrder({
  ErrorTrackingSkipReasonAttributes.JSON_PROPERTY_CATEGORY,
  ErrorTrackingSkipReasonAttributes.JSON_PROPERTY_EXPLANATIONS,
  ErrorTrackingSkipReasonAttributes.JSON_PROPERTY_MANAGED_IN,
  ErrorTrackingSkipReasonAttributes.JSON_PROPERTY_SEVERITY,
  ErrorTrackingSkipReasonAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingSkipReasonAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private String category;

  public static final String JSON_PROPERTY_EXPLANATIONS = "explanations";
  private Map<String, ErrorTrackingSkipReasonExplanation> explanations =
      new HashMap<String, ErrorTrackingSkipReasonExplanation>();

  public static final String JSON_PROPERTY_MANAGED_IN = "managed_in";
  private ErrorTrackingSkipReasonManagedIn managedIn;

  public static final String JSON_PROPERTY_SEVERITY = "severity";
  private ErrorTrackingSkipReasonSeverity severity;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public ErrorTrackingSkipReasonAttributes() {}

  @JsonCreator
  public ErrorTrackingSkipReasonAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY) String category,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPLANATIONS)
          Map<String, ErrorTrackingSkipReasonExplanation> explanations,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEVERITY)
          ErrorTrackingSkipReasonSeverity severity,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title) {
    this.category = category;
    this.explanations = explanations;
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    this.title = title;
  }

  public ErrorTrackingSkipReasonAttributes category(String category) {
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

  public ErrorTrackingSkipReasonAttributes explanations(
      Map<String, ErrorTrackingSkipReasonExplanation> explanations) {
    this.explanations = explanations;
    return this;
  }

  public ErrorTrackingSkipReasonAttributes putExplanationsItem(
      String key, ErrorTrackingSkipReasonExplanation explanationsItem) {
    this.explanations.put(key, explanationsItem);
    return this;
  }

  /**
   * Explanations for a skip reason, keyed by source.
   *
   * @return explanations
   */
  @JsonProperty(JSON_PROPERTY_EXPLANATIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, ErrorTrackingSkipReasonExplanation> getExplanations() {
    return explanations;
  }

  public void setExplanations(Map<String, ErrorTrackingSkipReasonExplanation> explanations) {
    this.explanations = explanations;
  }

  public ErrorTrackingSkipReasonAttributes managedIn(ErrorTrackingSkipReasonManagedIn managedIn) {
    this.managedIn = managedIn;
    this.unparsed |= !managedIn.isValid();
    return this;
  }

  /**
   * Error Tracking settings page where you manage the skip reason.
   *
   * @return managedIn
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MANAGED_IN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ErrorTrackingSkipReasonManagedIn getManagedIn() {
    return managedIn;
  }

  public void setManagedIn(ErrorTrackingSkipReasonManagedIn managedIn) {
    if (!managedIn.isValid()) {
      this.unparsed = true;
    }
    this.managedIn = managedIn;
  }

  public ErrorTrackingSkipReasonAttributes severity(ErrorTrackingSkipReasonSeverity severity) {
    this.severity = severity;
    this.unparsed |= !severity.isValid();
    return this;
  }

  /**
   * Whether the skip reason indicates a problem to fix or expected behavior.
   *
   * @return severity
   */
  @JsonProperty(JSON_PROPERTY_SEVERITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ErrorTrackingSkipReasonSeverity getSeverity() {
    return severity;
  }

  public void setSeverity(ErrorTrackingSkipReasonSeverity severity) {
    if (!severity.isValid()) {
      this.unparsed = true;
    }
    this.severity = severity;
  }

  public ErrorTrackingSkipReasonAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Human-readable title of the skip reason.
   *
   * @return title
   */
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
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
   * @return ErrorTrackingSkipReasonAttributes
   */
  @JsonAnySetter
  public ErrorTrackingSkipReasonAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingSkipReasonAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingSkipReasonAttributes errorTrackingSkipReasonAttributes =
        (ErrorTrackingSkipReasonAttributes) o;
    return Objects.equals(this.category, errorTrackingSkipReasonAttributes.category)
        && Objects.equals(this.explanations, errorTrackingSkipReasonAttributes.explanations)
        && Objects.equals(this.managedIn, errorTrackingSkipReasonAttributes.managedIn)
        && Objects.equals(this.severity, errorTrackingSkipReasonAttributes.severity)
        && Objects.equals(this.title, errorTrackingSkipReasonAttributes.title)
        && Objects.equals(
            this.additionalProperties, errorTrackingSkipReasonAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, explanations, managedIn, severity, title, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingSkipReasonAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    explanations: ").append(toIndentedString(explanations)).append("\n");
    sb.append("    managedIn: ").append(toIndentedString(managedIn)).append("\n");
    sb.append("    severity: ").append(toIndentedString(severity)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
