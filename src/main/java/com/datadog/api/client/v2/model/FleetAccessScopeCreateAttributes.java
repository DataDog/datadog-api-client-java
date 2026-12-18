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

/** Attributes for creating an access scope. */
@JsonPropertyOrder({
  FleetAccessScopeCreateAttributes.JSON_PROPERTY_DESCRIPTION,
  FleetAccessScopeCreateAttributes.JSON_PROPERTY_FEATURES,
  FleetAccessScopeCreateAttributes.JSON_PROPERTY_QUERY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FleetAccessScopeCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_FEATURES = "features";
  private FleetAccessScopeFeatures features;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public FleetAccessScopeCreateAttributes() {}

  @JsonCreator
  public FleetAccessScopeCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_FEATURES)
          FleetAccessScopeFeatures features) {
    this.description = description;
    this.features = features;
    this.unparsed |= features.unparsed;
  }

  public FleetAccessScopeCreateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Human-readable name of the scope. Trimmed, non-empty, at most 255 characters, no control
   * characters.
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public FleetAccessScopeCreateAttributes features(FleetAccessScopeFeatures features) {
    this.features = features;
    this.unparsed |= features.unparsed;
    return this;
  }

  /**
   * Deployment kinds governed by the access scope.
   *
   * @return features
   */
  @JsonProperty(JSON_PROPERTY_FEATURES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FleetAccessScopeFeatures getFeatures() {
    return features;
  }

  public void setFeatures(FleetAccessScopeFeatures features) {
    this.features = features;
    if (features != null) {
      this.unparsed |= features.unparsed;
    }
  }

  public FleetAccessScopeCreateAttributes query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Fleet query defining which Agents belong to the scope. At most 2048 bytes. Defaults to an empty
   * string, which matches every Agent.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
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
   * @return FleetAccessScopeCreateAttributes
   */
  @JsonAnySetter
  public FleetAccessScopeCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FleetAccessScopeCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FleetAccessScopeCreateAttributes fleetAccessScopeCreateAttributes =
        (FleetAccessScopeCreateAttributes) o;
    return Objects.equals(this.description, fleetAccessScopeCreateAttributes.description)
        && Objects.equals(this.features, fleetAccessScopeCreateAttributes.features)
        && Objects.equals(this.query, fleetAccessScopeCreateAttributes.query)
        && Objects.equals(
            this.additionalProperties, fleetAccessScopeCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, features, query, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FleetAccessScopeCreateAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    features: ").append(toIndentedString(features)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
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
