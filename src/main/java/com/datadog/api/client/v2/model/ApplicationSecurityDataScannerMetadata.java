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

/** Who added and last modified the API data scanner, and when. Read-only. */
@JsonPropertyOrder({
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_ADDED_AT,
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_ADDED_BY,
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_ADDED_BY_NAME,
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_MODIFIED_AT,
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_MODIFIED_BY,
  ApplicationSecurityDataScannerMetadata.JSON_PROPERTY_MODIFIED_BY_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityDataScannerMetadata {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ADDED_AT = "added_at";
  private Long addedAt;

  public static final String JSON_PROPERTY_ADDED_BY = "added_by";
  private String addedBy;

  public static final String JSON_PROPERTY_ADDED_BY_NAME = "added_by_name";
  private String addedByName;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private Long modifiedAt;

  public static final String JSON_PROPERTY_MODIFIED_BY = "modified_by";
  private String modifiedBy;

  public static final String JSON_PROPERTY_MODIFIED_BY_NAME = "modified_by_name";
  private String modifiedByName;

  public ApplicationSecurityDataScannerMetadata addedAt(Long addedAt) {
    this.addedAt = addedAt;
    return this;
  }

  /**
   * When the scanner was added, in milliseconds since the Unix epoch (UTC).
   *
   * @return addedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getAddedAt() {
    return addedAt;
  }

  public void setAddedAt(Long addedAt) {
    this.addedAt = addedAt;
  }

  public ApplicationSecurityDataScannerMetadata addedBy(String addedBy) {
    this.addedBy = addedBy;
    return this;
  }

  /**
   * The handle of the user who added the scanner.
   *
   * @return addedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAddedBy() {
    return addedBy;
  }

  public void setAddedBy(String addedBy) {
    this.addedBy = addedBy;
  }

  public ApplicationSecurityDataScannerMetadata addedByName(String addedByName) {
    this.addedByName = addedByName;
    return this;
  }

  /**
   * The name of the user who added the scanner.
   *
   * @return addedByName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDED_BY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAddedByName() {
    return addedByName;
  }

  public void setAddedByName(String addedByName) {
    this.addedByName = addedByName;
  }

  public ApplicationSecurityDataScannerMetadata modifiedAt(Long modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * When the scanner was last modified, in milliseconds since the Unix epoch (UTC).
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(Long modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public ApplicationSecurityDataScannerMetadata modifiedBy(String modifiedBy) {
    this.modifiedBy = modifiedBy;
    return this;
  }

  /**
   * The handle of the user who last modified the scanner.
   *
   * @return modifiedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getModifiedBy() {
    return modifiedBy;
  }

  public void setModifiedBy(String modifiedBy) {
    this.modifiedBy = modifiedBy;
  }

  public ApplicationSecurityDataScannerMetadata modifiedByName(String modifiedByName) {
    this.modifiedByName = modifiedByName;
    return this;
  }

  /**
   * The name of the user who last modified the scanner.
   *
   * @return modifiedByName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_BY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getModifiedByName() {
    return modifiedByName;
  }

  public void setModifiedByName(String modifiedByName) {
    this.modifiedByName = modifiedByName;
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
   * @return ApplicationSecurityDataScannerMetadata
   */
  @JsonAnySetter
  public ApplicationSecurityDataScannerMetadata putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ApplicationSecurityDataScannerMetadata object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityDataScannerMetadata applicationSecurityDataScannerMetadata =
        (ApplicationSecurityDataScannerMetadata) o;
    return Objects.equals(this.addedAt, applicationSecurityDataScannerMetadata.addedAt)
        && Objects.equals(this.addedBy, applicationSecurityDataScannerMetadata.addedBy)
        && Objects.equals(this.addedByName, applicationSecurityDataScannerMetadata.addedByName)
        && Objects.equals(this.modifiedAt, applicationSecurityDataScannerMetadata.modifiedAt)
        && Objects.equals(this.modifiedBy, applicationSecurityDataScannerMetadata.modifiedBy)
        && Objects.equals(
            this.modifiedByName, applicationSecurityDataScannerMetadata.modifiedByName)
        && Objects.equals(
            this.additionalProperties, applicationSecurityDataScannerMetadata.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        addedAt,
        addedBy,
        addedByName,
        modifiedAt,
        modifiedBy,
        modifiedByName,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityDataScannerMetadata {\n");
    sb.append("    addedAt: ").append(toIndentedString(addedAt)).append("\n");
    sb.append("    addedBy: ").append(toIndentedString(addedBy)).append("\n");
    sb.append("    addedByName: ").append(toIndentedString(addedByName)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    modifiedBy: ").append(toIndentedString(modifiedBy)).append("\n");
    sb.append("    modifiedByName: ").append(toIndentedString(modifiedByName)).append("\n");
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
