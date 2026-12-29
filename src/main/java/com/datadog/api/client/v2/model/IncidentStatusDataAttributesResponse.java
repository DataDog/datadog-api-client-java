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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of an incident status. */
@JsonPropertyOrder({
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_ARCHIVED_AT,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_CATEGORY,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_COLOR,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_CREATED_AT,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_DESCRIPTION,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_DISPLAY_NAME,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_ENABLED,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_IS_DEFAULT,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_MODIFIED_AT,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_NAME,
  IncidentStatusDataAttributesResponse.JSON_PROPERTY_ORDINAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentStatusDataAttributesResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ARCHIVED_AT = "archived_at";
  private JsonNullable<OffsetDateTime> archivedAt = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_CATEGORY = "category";
  private IncidentStatusCategory category;

  public static final String JSON_PROPERTY_COLOR = "color";
  private IncidentStatusColor color;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private JsonNullable<String> description = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DISPLAY_NAME = "display_name";
  private String displayName;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_IS_DEFAULT = "is_default";
  private Boolean isDefault;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_ORDINAL = "ordinal";
  private String ordinal;

  public IncidentStatusDataAttributesResponse() {}

  @JsonCreator
  public IncidentStatusDataAttributesResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          IncidentStatusCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_COLOR) IncidentStatusColor color,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_DISPLAY_NAME) String displayName,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_DEFAULT) Boolean isDefault,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.category = category;
    this.unparsed |= !category.isValid();
    this.color = color;
    this.unparsed |= !color.isValid();
    this.createdAt = createdAt;
    this.displayName = displayName;
    this.enabled = enabled;
    this.isDefault = isDefault;
    this.modifiedAt = modifiedAt;
    this.name = name;
  }

  public IncidentStatusDataAttributesResponse archivedAt(OffsetDateTime archivedAt) {
    this.archivedAt = JsonNullable.<OffsetDateTime>of(archivedAt);
    return this;
  }

  /**
   * Timestamp when the status was deleted. Only set on deleted statuses.
   *
   * @return archivedAt
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getArchivedAt() {
    return archivedAt.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ARCHIVED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getArchivedAt_JsonNullable() {
    return archivedAt;
  }

  @JsonProperty(JSON_PROPERTY_ARCHIVED_AT)
  public void setArchivedAt_JsonNullable(JsonNullable<OffsetDateTime> archivedAt) {
    this.archivedAt = archivedAt;
  }

  public void setArchivedAt(OffsetDateTime archivedAt) {
    this.archivedAt = JsonNullable.<OffsetDateTime>of(archivedAt);
  }

  public IncidentStatusDataAttributesResponse category(IncidentStatusCategory category) {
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

  public IncidentStatusDataAttributesResponse color(IncidentStatusColor color) {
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

  public IncidentStatusDataAttributesResponse createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Timestamp when the status was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public IncidentStatusDataAttributesResponse description(String description) {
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

  /**
   * The display name of the status, derived from the name.
   *
   * @return displayName
   */
  @JsonProperty(JSON_PROPERTY_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDisplayName() {
    return displayName;
  }

  public IncidentStatusDataAttributesResponse enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the status can be selected for incidents.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  public IncidentStatusDataAttributesResponse isDefault(Boolean isDefault) {
    this.isDefault = isDefault;
    return this;
  }

  /**
   * Whether new incidents of this incident type start in this status.
   *
   * @return isDefault
   */
  @JsonProperty(JSON_PROPERTY_IS_DEFAULT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsDefault() {
    return isDefault;
  }

  public void setIsDefault(Boolean isDefault) {
    this.isDefault = isDefault;
  }

  public IncidentStatusDataAttributesResponse modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * Timestamp when the status was last modified.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public IncidentStatusDataAttributesResponse name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the status. Unique within an incident type.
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

  public IncidentStatusDataAttributesResponse ordinal(String ordinal) {
    this.ordinal = ordinal;
    return this;
  }

  /**
   * A decimal number, as a string, that sets the position of the status within its category.
   * Statuses are sorted by ascending ordinal.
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
   * @return IncidentStatusDataAttributesResponse
   */
  @JsonAnySetter
  public IncidentStatusDataAttributesResponse putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentStatusDataAttributesResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentStatusDataAttributesResponse incidentStatusDataAttributesResponse =
        (IncidentStatusDataAttributesResponse) o;
    return Objects.equals(this.archivedAt, incidentStatusDataAttributesResponse.archivedAt)
        && Objects.equals(this.category, incidentStatusDataAttributesResponse.category)
        && Objects.equals(this.color, incidentStatusDataAttributesResponse.color)
        && Objects.equals(this.createdAt, incidentStatusDataAttributesResponse.createdAt)
        && Objects.equals(this.description, incidentStatusDataAttributesResponse.description)
        && Objects.equals(this.displayName, incidentStatusDataAttributesResponse.displayName)
        && Objects.equals(this.enabled, incidentStatusDataAttributesResponse.enabled)
        && Objects.equals(this.isDefault, incidentStatusDataAttributesResponse.isDefault)
        && Objects.equals(this.modifiedAt, incidentStatusDataAttributesResponse.modifiedAt)
        && Objects.equals(this.name, incidentStatusDataAttributesResponse.name)
        && Objects.equals(this.ordinal, incidentStatusDataAttributesResponse.ordinal)
        && Objects.equals(
            this.additionalProperties, incidentStatusDataAttributesResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        archivedAt,
        category,
        color,
        createdAt,
        description,
        displayName,
        enabled,
        isDefault,
        modifiedAt,
        name,
        ordinal,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentStatusDataAttributesResponse {\n");
    sb.append("    archivedAt: ").append(toIndentedString(archivedAt)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    color: ").append(toIndentedString(color)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    isDefault: ").append(toIndentedString(isDefault)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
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
