/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** Attributes of a Portable PDB file. */
@JsonPropertyOrder({
  PortablePdbSourcemapAttributes.JSON_PROPERTY_BUILD_ID,
  PortablePdbSourcemapAttributes.JSON_PROPERTY_CREATED_AT,
  PortablePdbSourcemapAttributes.JSON_PROPERTY_FILE_NAME,
  PortablePdbSourcemapAttributes.JSON_PROPERTY_MAPKIND,
  PortablePdbSourcemapAttributes.JSON_PROPERTY_SIZE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class PortablePdbSourcemapAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BUILD_ID = "build_id";
  private String buildId;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_FILE_NAME = "file_name";
  private String fileName;

  public static final String JSON_PROPERTY_MAPKIND = "mapkind";
  private PortablePdbSourcemapMapKind mapkind;

  public static final String JSON_PROPERTY_SIZE = "size";
  private Long size;

  public PortablePdbSourcemapAttributes() {}

  @JsonCreator
  public PortablePdbSourcemapAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_MAPKIND)
          PortablePdbSourcemapMapKind mapkind) {
    this.mapkind = mapkind;
    this.unparsed |= !mapkind.isValid();
  }

  public PortablePdbSourcemapAttributes buildId(String buildId) {
    this.buildId = buildId;
    return this;
  }

  /**
   * The build identifier.
   *
   * @return buildId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BUILD_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBuildId() {
    return buildId;
  }

  public void setBuildId(String buildId) {
    this.buildId = buildId;
  }

  public PortablePdbSourcemapAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * The timestamp when the symbol file was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public PortablePdbSourcemapAttributes fileName(String fileName) {
    this.fileName = fileName;
    return this;
  }

  /**
   * The file name of the symbol file.
   *
   * @return fileName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFileName() {
    return fileName;
  }

  public void setFileName(String fileName) {
    this.fileName = fileName;
  }

  public PortablePdbSourcemapAttributes mapkind(PortablePdbSourcemapMapKind mapkind) {
    this.mapkind = mapkind;
    this.unparsed |= !mapkind.isValid();
    return this;
  }

  /**
   * The type of source map. Always <code>portable_pdb</code> for Portable PDB files.
   *
   * @return mapkind
   */
  @JsonProperty(JSON_PROPERTY_MAPKIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public PortablePdbSourcemapMapKind getMapkind() {
    return mapkind;
  }

  public void setMapkind(PortablePdbSourcemapMapKind mapkind) {
    if (!mapkind.isValid()) {
      this.unparsed = true;
    }
    this.mapkind = mapkind;
  }

  public PortablePdbSourcemapAttributes size(Long size) {
    this.size = size;
    return this;
  }

  /**
   * The size of the symbol file in bytes.
   *
   * @return size
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getSize() {
    return size;
  }

  public void setSize(Long size) {
    this.size = size;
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
   * @return PortablePdbSourcemapAttributes
   */
  @JsonAnySetter
  public PortablePdbSourcemapAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this PortablePdbSourcemapAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PortablePdbSourcemapAttributes portablePdbSourcemapAttributes =
        (PortablePdbSourcemapAttributes) o;
    return Objects.equals(this.buildId, portablePdbSourcemapAttributes.buildId)
        && Objects.equals(this.createdAt, portablePdbSourcemapAttributes.createdAt)
        && Objects.equals(this.fileName, portablePdbSourcemapAttributes.fileName)
        && Objects.equals(this.mapkind, portablePdbSourcemapAttributes.mapkind)
        && Objects.equals(this.size, portablePdbSourcemapAttributes.size)
        && Objects.equals(
            this.additionalProperties, portablePdbSourcemapAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(buildId, createdAt, fileName, mapkind, size, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PortablePdbSourcemapAttributes {\n");
    sb.append("    buildId: ").append(toIndentedString(buildId)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    fileName: ").append(toIndentedString(fileName)).append("\n");
    sb.append("    mapkind: ").append(toIndentedString(mapkind)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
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
