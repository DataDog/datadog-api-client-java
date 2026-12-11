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

/** Link to a settings page or documentation for a skip reason. */
@JsonPropertyOrder({
  ErrorTrackingSkipReasonLink.JSON_PROPERTY_HREF,
  ErrorTrackingSkipReasonLink.JSON_PROPERTY_LABEL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ErrorTrackingSkipReasonLink {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_HREF = "href";
  private String href;

  public static final String JSON_PROPERTY_LABEL = "label";
  private String label;

  public ErrorTrackingSkipReasonLink() {}

  @JsonCreator
  public ErrorTrackingSkipReasonLink(
      @JsonProperty(required = true, value = JSON_PROPERTY_HREF) String href,
      @JsonProperty(required = true, value = JSON_PROPERTY_LABEL) String label) {
    this.href = href;
    this.label = label;
  }

  public ErrorTrackingSkipReasonLink href(String href) {
    this.href = href;
    return this;
  }

  /**
   * Link destination URL.
   *
   * @return href
   */
  @JsonProperty(JSON_PROPERTY_HREF)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHref() {
    return href;
  }

  public void setHref(String href) {
    this.href = href;
  }

  public ErrorTrackingSkipReasonLink label(String label) {
    this.label = label;
    return this;
  }

  /**
   * Display text for the link.
   *
   * @return label
   */
  @JsonProperty(JSON_PROPERTY_LABEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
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
   * @return ErrorTrackingSkipReasonLink
   */
  @JsonAnySetter
  public ErrorTrackingSkipReasonLink putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ErrorTrackingSkipReasonLink object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorTrackingSkipReasonLink errorTrackingSkipReasonLink = (ErrorTrackingSkipReasonLink) o;
    return Objects.equals(this.href, errorTrackingSkipReasonLink.href)
        && Objects.equals(this.label, errorTrackingSkipReasonLink.label)
        && Objects.equals(
            this.additionalProperties, errorTrackingSkipReasonLink.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(href, label, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorTrackingSkipReasonLink {\n");
    sb.append("    href: ").append(toIndentedString(href)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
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
