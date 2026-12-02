/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Metadata about the recommendations in the response. */
@JsonPropertyOrder({RUMRetentionFilterRecommendationsMeta.JSON_PROPERTY_WARNINGS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMRetentionFilterRecommendationsMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_WARNINGS = "warnings";
  private List<RUMRetentionFilterRecommendationsWarning> warnings = null;

  public RUMRetentionFilterRecommendationsMeta warnings(
      List<RUMRetentionFilterRecommendationsWarning> warnings) {
    this.warnings = warnings;
    if (warnings != null) {
      for (RUMRetentionFilterRecommendationsWarning item : warnings) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RUMRetentionFilterRecommendationsMeta addWarningsItem(
      RUMRetentionFilterRecommendationsWarning warningsItem) {
    if (this.warnings == null) {
      this.warnings = new ArrayList<>();
    }
    this.warnings.add(warningsItem);
    this.unparsed |= warningsItem.unparsed;
    return this;
  }

  /**
   * Warnings about results that could not be fully evaluated.
   *
   * @return warnings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WARNINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RUMRetentionFilterRecommendationsWarning> getWarnings() {
    return warnings;
  }

  public void setWarnings(List<RUMRetentionFilterRecommendationsWarning> warnings) {
    this.warnings = warnings;
    if (warnings != null) {
      for (RUMRetentionFilterRecommendationsWarning item : warnings) {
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
   * @return RUMRetentionFilterRecommendationsMeta
   */
  @JsonAnySetter
  public RUMRetentionFilterRecommendationsMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RUMRetentionFilterRecommendationsMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMRetentionFilterRecommendationsMeta rumRetentionFilterRecommendationsMeta =
        (RUMRetentionFilterRecommendationsMeta) o;
    return Objects.equals(this.warnings, rumRetentionFilterRecommendationsMeta.warnings)
        && Objects.equals(
            this.additionalProperties, rumRetentionFilterRecommendationsMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(warnings, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMRetentionFilterRecommendationsMeta {\n");
    sb.append("    warnings: ").append(toIndentedString(warnings)).append("\n");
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
