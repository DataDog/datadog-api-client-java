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
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes for creating an incident status. */
@JsonPropertyOrder({
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_CATEGORY,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_COLOR,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_DESCRIPTION,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_ENABLED,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_IS_DEFAULT,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_NAME,
  IncidentStatusDataAttributesRequest.JSON_PROPERTY_ORDINAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentStatusDataAttributesRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private IncidentStatusCategory category;

  public static final String JSON_PROPERTY_COLOR = "color";
  private IncidentStatusColor color;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private JsonNullable<String> description = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_IS_DEFAULT = "is_default";
  private Boolean isDefault;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ORDINAL = "ordinal";
  private String ordinal;

  public IncidentStatusDataAttributesRequest() {}

  @JsonCreator
  public IncidentStatusDataAttributesRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          IncidentStatusCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_COLOR) IncidentStatusColor color,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.category = category;
    this.unparsed |= !category.isValid();
    this.color = color;
    this.unparsed |= !color.isValid();
    this.name = name;
  }

  public IncidentStatusDataAttributesRequest category(IncidentStatusCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * The lifecycle category of the status. Incidents in a <code>live</code> status are ongoing;
   * incidents in a <code>resolved</code> or <code>completed</code> status are no longer ongoing.
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IncidentStatusCategory getCategory() {
    return category;
  }

  public void setCategory(IncidentStatusCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public IncidentStatusDataAttributesRequest color(IncidentStatusColor color) {
    this.color = color;
    this.unparsed |= !color.isValid();
    return this;
  }

  /**
   * The color used to display the status.
   *
   * @return color
   */
  @JsonProperty(JSON_PROPERTY_COLOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IncidentStatusColor getColor() {
    return color;
  }

  public void setColor(IncidentStatusColor color) {
    if (!color.isValid()) {
      this.unparsed = true;
    }
    this.color = color;
  }

  public IncidentStatusDataAttributesRequest description(String description) {
    this.description = JsonNullable.<String>of(description);
    return this;
  }

  /**
   * A description of the status.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getDescription() {
    return description.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getDescription_JsonNullable() {
    return description;
  }

  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  public void setDescription_JsonNullable(JsonNullable<String> description) {
    this.description = description;
  }

  public void setDescription(String description) {
    this.description = JsonNullable.<String>of(description);
  }

  public IncidentStatusDataAttributesRequest enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the status can be selected for incidents. Defaults to <code>true</code>.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public IncidentStatusDataAttributesRequest isDefault(Boolean isDefault) {
    this.isDefault = isDefault;
    return this;
  }

  /**
   * Whether new incidents of this incident type start in this status. Setting this to <code>true
   * </code> makes the previous default status non-default.
   *
   * @return isDefault
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_DEFAULT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsDefault() {
    return isDefault;
  }

  public void setIsDefault(Boolean isDefault) {
    this.isDefault = isDefault;
  }

  public IncidentStatusDataAttributesRequest name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the status. Must be unique within the incident type.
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

  public IncidentStatusDataAttributesRequest ordinal(String ordinal) {
    this.ordinal = ordinal;
    return this;
  }

  /**
   * A decimal number, as a string, that sets the position of the status within its category. If
   * omitted, the status is placed after the existing statuses in its category.
   *
   * @return ordinal
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ORDINAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOrdinal() {
    return ordinal;
  }

  public void setOrdinal(String ordinal) {
    this.ordinal = ordinal;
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
   * @return IncidentStatusDataAttributesRequest
   */
  @JsonAnySetter
  public IncidentStatusDataAttributesRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentStatusDataAttributesRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentStatusDataAttributesRequest incidentStatusDataAttributesRequest =
        (IncidentStatusDataAttributesRequest) o;
    return Objects.equals(this.category, incidentStatusDataAttributesRequest.category)
        && Objects.equals(this.color, incidentStatusDataAttributesRequest.color)
        && Objects.equals(this.description, incidentStatusDataAttributesRequest.description)
        && Objects.equals(this.enabled, incidentStatusDataAttributesRequest.enabled)
        && Objects.equals(this.isDefault, incidentStatusDataAttributesRequest.isDefault)
        && Objects.equals(this.name, incidentStatusDataAttributesRequest.name)
        && Objects.equals(this.ordinal, incidentStatusDataAttributesRequest.ordinal)
        && Objects.equals(
            this.additionalProperties, incidentStatusDataAttributesRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category, color, description, enabled, isDefault, name, ordinal, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentStatusDataAttributesRequest {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    color: ").append(toIndentedString(color)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    isDefault: ").append(toIndentedString(isDefault)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    ordinal: ").append(toIndentedString(ordinal)).append("\n");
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
