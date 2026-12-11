/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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

/** The attributes of the notification preview response. */
@JsonPropertyOrder({FindingNotificationPreviewResponseAttributes.JSON_PROPERTY_PREVIEW_RESULTS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationPreviewResponseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_PREVIEW_RESULTS = "preview_results";
  private List<FindingNotificationPreviewResult> previewResults = new ArrayList<>();

  public FindingNotificationPreviewResponseAttributes() {}

  @JsonCreator
  public FindingNotificationPreviewResponseAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_PREVIEW_RESULTS)
          List<FindingNotificationPreviewResult> previewResults) {
    this.previewResults = previewResults;
    for (FindingNotificationPreviewResult item : previewResults) {
      this.unparsed |= item.unparsed;
    }
  }

  public FindingNotificationPreviewResponseAttributes previewResults(
      List<FindingNotificationPreviewResult> previewResults) {
    this.previewResults = previewResults;
    for (FindingNotificationPreviewResult item : previewResults) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public FindingNotificationPreviewResponseAttributes addPreviewResultsItem(
      FindingNotificationPreviewResult previewResultsItem) {
    this.previewResults.add(previewResultsItem);
    this.unparsed |= previewResultsItem.unparsed;
    return this;
  }

  /**
   * The preview results, one per finding type in the rule.
   *
   * @return previewResults
   */
  @JsonProperty(JSON_PROPERTY_PREVIEW_RESULTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<FindingNotificationPreviewResult> getPreviewResults() {
    return previewResults;
  }

  public void setPreviewResults(List<FindingNotificationPreviewResult> previewResults) {
    this.previewResults = previewResults;
    if (previewResults != null) {
      for (FindingNotificationPreviewResult item : previewResults) {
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
   * @return FindingNotificationPreviewResponseAttributes
   */
  @JsonAnySetter
  public FindingNotificationPreviewResponseAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this FindingNotificationPreviewResponseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationPreviewResponseAttributes findingNotificationPreviewResponseAttributes =
        (FindingNotificationPreviewResponseAttributes) o;
    return Objects.equals(
            this.previewResults, findingNotificationPreviewResponseAttributes.previewResults)
        && Objects.equals(
            this.additionalProperties,
            findingNotificationPreviewResponseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(previewResults, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationPreviewResponseAttributes {\n");
    sb.append("    previewResults: ").append(toIndentedString(previewResults)).append("\n");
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
