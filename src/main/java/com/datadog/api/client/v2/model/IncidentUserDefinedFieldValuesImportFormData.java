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
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The multipart form used to import valid values into an incident user-defined field from a CSV
 * file. At least one of <code>column_name</code> and <code>column_idx</code> is required. If
 * neither is provided, the request returns HTTP 400 Bad Request.
 */
@JsonPropertyOrder({
  IncidentUserDefinedFieldValuesImportFormData.JSON_PROPERTY_COLUMN_IDX,
  IncidentUserDefinedFieldValuesImportFormData.JSON_PROPERTY_COLUMN_NAME,
  IncidentUserDefinedFieldValuesImportFormData.JSON_PROPERTY_FILE,
  IncidentUserDefinedFieldValuesImportFormData.JSON_PROPERTY_REPLACE_VALUES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentUserDefinedFieldValuesImportFormData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COLUMN_IDX = "column_idx";
  private Long columnIdx;

  public static final String JSON_PROPERTY_COLUMN_NAME = "column_name";
  private String columnName;

  public static final String JSON_PROPERTY_FILE = "file";
  private File file;

  public static final String JSON_PROPERTY_REPLACE_VALUES = "replace_values";
  private Boolean replaceValues = false;

  public IncidentUserDefinedFieldValuesImportFormData() {}

  @JsonCreator
  public IncidentUserDefinedFieldValuesImportFormData(
      @JsonProperty(required = true, value = JSON_PROPERTY_FILE) File file) {
    this.file = file;
  }

  public IncidentUserDefinedFieldValuesImportFormData columnIdx(Long columnIdx) {
    this.columnIdx = columnIdx;
    return this;
  }

  /**
   * The zero-based index of the column to read values from. Takes precedence over <code>column_name
   * </code>.
   *
   * @return columnIdx
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLUMN_IDX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getColumnIdx() {
    return columnIdx;
  }

  public void setColumnIdx(Long columnIdx) {
    this.columnIdx = columnIdx;
  }

  public IncidentUserDefinedFieldValuesImportFormData columnName(String columnName) {
    this.columnName = columnName;
    return this;
  }

  /**
   * The header of the column to read values from. Matching is case-insensitive and ignores
   * surrounding whitespace.
   *
   * @return columnName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLUMN_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getColumnName() {
    return columnName;
  }

  public void setColumnName(String columnName) {
    this.columnName = columnName;
  }

  public IncidentUserDefinedFieldValuesImportFormData file(File file) {
    this.file = file;
    return this;
  }

  /**
   * A CSV file with a header row. Each distinct, non-empty value in the selected column becomes a
   * valid value of the field.
   *
   * @return file
   */
  @JsonProperty(JSON_PROPERTY_FILE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public File getFile() {
    return file;
  }

  public void setFile(File file) {
    this.file = file;
  }

  public IncidentUserDefinedFieldValuesImportFormData replaceValues(Boolean replaceValues) {
    this.replaceValues = replaceValues;
    return this;
  }

  /**
   * Whether to replace the field's existing valid values with the imported ones. When <code>false
   * </code>, imported values are appended to the existing ones.
   *
   * @return replaceValues
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REPLACE_VALUES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getReplaceValues() {
    return replaceValues;
  }

  public void setReplaceValues(Boolean replaceValues) {
    this.replaceValues = replaceValues;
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
   * @return IncidentUserDefinedFieldValuesImportFormData
   */
  @JsonAnySetter
  public IncidentUserDefinedFieldValuesImportFormData putAdditionalProperty(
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

  /** Return true if this IncidentUserDefinedFieldValuesImportFormData object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentUserDefinedFieldValuesImportFormData incidentUserDefinedFieldValuesImportFormData =
        (IncidentUserDefinedFieldValuesImportFormData) o;
    return Objects.equals(this.columnIdx, incidentUserDefinedFieldValuesImportFormData.columnIdx)
        && Objects.equals(this.columnName, incidentUserDefinedFieldValuesImportFormData.columnName)
        && Objects.equals(this.file, incidentUserDefinedFieldValuesImportFormData.file)
        && Objects.equals(
            this.replaceValues, incidentUserDefinedFieldValuesImportFormData.replaceValues)
        && Objects.equals(
            this.additionalProperties,
            incidentUserDefinedFieldValuesImportFormData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(columnIdx, columnName, file, replaceValues, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentUserDefinedFieldValuesImportFormData {\n");
    sb.append("    columnIdx: ").append(toIndentedString(columnIdx)).append("\n");
    sb.append("    columnName: ").append(toIndentedString(columnName)).append("\n");
    sb.append("    file: ").append(toIndentedString(file)).append("\n");
    sb.append("    replaceValues: ").append(toIndentedString(replaceValues)).append("\n");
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
