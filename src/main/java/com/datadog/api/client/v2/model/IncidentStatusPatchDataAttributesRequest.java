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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Attributes for updating an incident status. Omitted attributes are left unchanged. A status's
 * name and category cannot be changed.
 */
@JsonPropertyOrder({
  IncidentStatusPatchDataAttributesRequest.JSON_PROPERTY_COLOR,
  IncidentStatusPatchDataAttributesRequest.JSON_PROPERTY_DESCRIPTION,
  IncidentStatusPatchDataAttributesRequest.JSON_PROPERTY_ENABLED,
  IncidentStatusPatchDataAttributesRequest.JSON_PROPERTY_IS_DEFAULT,
  IncidentStatusPatchDataAttributesRequest.JSON_PROPERTY_ORDINAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentStatusPatchDataAttributesRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COLOR = "color";
  private IncidentStatusColor color;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private JsonNullable<String> description = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_IS_DEFAULT = "is_default";
  private Boolean isDefault;

  public static final String JSON_PROPERTY_ORDINAL = "ordinal";
  private String ordinal;

  public IncidentStatusPatchDataAttributesRequest color(IncidentStatusColor color) {
    this.color = color;
    this.unparsed |= !color.isValid();
    return this;
  }

  /**
   * The color used to display the status.
   *
   * @return color
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IncidentStatusColor getColor() {
    return color;
  }

  public void setColor(IncidentStatusColor color) {
    if (!color.isValid()) {
      this.unparsed = true;
    }
    this.color = color;
  }

  public IncidentStatusPatchDataAttributesRequest description(String description) {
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

  public IncidentStatusPatchDataAttributesRequest enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the status can be selected for incidents. The default status must stay enabled.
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

  public IncidentStatusPatchDataAttributesRequest isDefault(Boolean isDefault) {
    this.isDefault = isDefault;
    return this;
  }

  /**
   * Set to <code>true</code> to make this the default status for its incident type. The previous
   * default status becomes non-default. The default status cannot be unset directly.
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

  public IncidentStatusPatchDataAttributesRequest ordinal(String ordinal) {
    this.ordinal = ordinal;
    return this;
  }

  /**
   * A decimal number, as a string, that sets the position of the status within its category. To
   * move a status between two others, use a value between their ordinals.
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
   * @return IncidentStatusPatchDataAttributesRequest
   */
  @JsonAnySetter
  public IncidentStatusPatchDataAttributesRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentStatusPatchDataAttributesRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentStatusPatchDataAttributesRequest incidentStatusPatchDataAttributesRequest =
        (IncidentStatusPatchDataAttributesRequest) o;
    return Objects.equals(this.color, incidentStatusPatchDataAttributesRequest.color)
        && Objects.equals(this.description, incidentStatusPatchDataAttributesRequest.description)
        && Objects.equals(this.enabled, incidentStatusPatchDataAttributesRequest.enabled)
        && Objects.equals(this.isDefault, incidentStatusPatchDataAttributesRequest.isDefault)
        && Objects.equals(this.ordinal, incidentStatusPatchDataAttributesRequest.ordinal)
        && Objects.equals(
            this.additionalProperties,
            incidentStatusPatchDataAttributesRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(color, description, enabled, isDefault, ordinal, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentStatusPatchDataAttributesRequest {\n");
    sb.append("    color: ").append(toIndentedString(color)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    isDefault: ").append(toIndentedString(isDefault)).append("\n");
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
