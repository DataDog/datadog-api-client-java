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

/** Source-specific explanation of a skip reason. */
@JsonPropertyOrder({
  ErrorTrackingSkipReasonExplanation.JSON_PROPERTY_LINK,
  ErrorTrackingSkipReasonExplanation.JSON_PROPERTY_MEANING,
  ErrorTrackingSkipReasonExplanation.JSON_PROPERTY_RESOLUTION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingSkipReasonExplanation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LINK = "link";
  private ErrorTrackingSkipReasonLink link;

  public static final String JSON_PROPERTY_MEANING = "meaning";
  private String meaning;

  public static final String JSON_PROPERTY_RESOLUTION = "resolution";
  private String resolution;

  public ErrorTrackingSkipReasonExplanation() {}

  @JsonCreator
  public ErrorTrackingSkipReasonExplanation(
      @JsonProperty(required = true, value = JSON_PROPERTY_MEANING) String meaning) {
    this.meaning = meaning;
  }

  public ErrorTrackingSkipReasonExplanation link(ErrorTrackingSkipReasonLink link) {
    this.link = link;
    this.unparsed |= link.unparsed;
    return this;
  }

  /**
   * Link to a settings page or documentation for a skip reason.
   *
   * @return link
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LINK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ErrorTrackingSkipReasonLink getLink() {
    return link;
  }

  public void setLink(ErrorTrackingSkipReasonLink link) {
    this.link = link;
    if (link != null) {
      this.unparsed |= link.unparsed;
    }
  }

  public ErrorTrackingSkipReasonExplanation meaning(String meaning) {
    this.meaning = meaning;
    return this;
  }

  /**
   * Explanation of why errors were skipped for this reason.
   *
   * @return meaning
   */
  @JsonProperty(JSON_PROPERTY_MEANING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMeaning() {
    return meaning;
  }

  public void setMeaning(String meaning) {
    this.meaning = meaning;
  }

  public ErrorTrackingSkipReasonExplanation resolution(String resolution) {
    this.resolution = resolution;
    return this;
  }

  /**
   * Steps to get these errors tracked, if a resolution is available.
   *
   * @return resolution
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOLUTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResolution() {
    return resolution;
  }

  public void setResolution(String resolution) {
    this.resolution = resolution;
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
   * @return ErrorTrackingSkipReasonExplanation
   */
  @JsonAnySetter
  public ErrorTrackingSkipReasonExplanation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingSkipReasonExplanation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingSkipReasonExplanation errorTrackingSkipReasonExplanation =
        (ErrorTrackingSkipReasonExplanation) o;
    return Objects.equals(this.link, errorTrackingSkipReasonExplanation.link)
        && Objects.equals(this.meaning, errorTrackingSkipReasonExplanation.meaning)
        && Objects.equals(this.resolution, errorTrackingSkipReasonExplanation.resolution)
        && Objects.equals(
            this.additionalProperties, errorTrackingSkipReasonExplanation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(link, meaning, resolution, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingSkipReasonExplanation {\n");
    sb.append("    link: ").append(toIndentedString(link)).append("\n");
    sb.append("    meaning: ").append(toIndentedString(meaning)).append("\n");
    sb.append("    resolution: ").append(toIndentedString(resolution)).append("\n");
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
