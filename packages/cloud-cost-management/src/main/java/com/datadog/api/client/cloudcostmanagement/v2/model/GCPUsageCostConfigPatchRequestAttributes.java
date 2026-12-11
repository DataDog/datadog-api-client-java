/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/**
 * Attributes for Google Cloud Usage Cost config patch request. Send <code>is_enabled</code> alone
 * to change the account status, or <code>is_enabled: true</code> with <code>cud_metadata_config
 * </code> to update the committed use discount (CUD) metadata export. A CUD metadata update never
 * changes the account status.
 */
@JsonPropertyOrder({
  GCPUsageCostConfigPatchRequestAttributes.JSON_PROPERTY_CUD_METADATA_CONFIG,
  GCPUsageCostConfigPatchRequestAttributes.JSON_PROPERTY_IS_ENABLED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GCPUsageCostConfigPatchRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CUD_METADATA_CONFIG = "cud_metadata_config";
  private GCPCudMetadataConfigPatch cudMetadataConfig;

  public static final String JSON_PROPERTY_IS_ENABLED = "is_enabled";
  private Boolean isEnabled;

  public GCPUsageCostConfigPatchRequestAttributes() {}

  @JsonCreator
  public GCPUsageCostConfigPatchRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_ENABLED) Boolean isEnabled) {
    this.isEnabled = isEnabled;
  }

  public GCPUsageCostConfigPatchRequestAttributes cudMetadataConfig(
      GCPCudMetadataConfigPatch cudMetadataConfig) {
    this.cudMetadataConfig = cudMetadataConfig;
    this.unparsed |= cudMetadataConfig.unparsed;
    return this;
  }

  /**
   * The BigQuery table that holds the Google Cloud committed use discount (CUD) metadata export.
   * Send <code>project_id</code>, <code>dataset_id</code>, and <code>table_id</code> to set the
   * export, or an empty object to turn it off.
   *
   * @return cudMetadataConfig
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUD_METADATA_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GCPCudMetadataConfigPatch getCudMetadataConfig() {
    return cudMetadataConfig;
  }

  public void setCudMetadataConfig(GCPCudMetadataConfigPatch cudMetadataConfig) {
    this.cudMetadataConfig = cudMetadataConfig;
    if (cudMetadataConfig != null) {
      this.unparsed |= cudMetadataConfig.unparsed;
    }
  }

  public GCPUsageCostConfigPatchRequestAttributes isEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
    return this;
  }

  /**
   * Whether or not the Cloud Cost Management account is enabled. Must be <code>true</code> when
   * <code>cud_metadata_config</code> is sent. In that case, the account status doesn't change.
   *
   * @return isEnabled
   */
  @JsonProperty(JSON_PROPERTY_IS_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsEnabled() {
    return isEnabled;
  }

  public void setIsEnabled(Boolean isEnabled) {
    this.isEnabled = isEnabled;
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
   * @return GCPUsageCostConfigPatchRequestAttributes
   */
  @JsonAnySetter
  public GCPUsageCostConfigPatchRequestAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GCPUsageCostConfigPatchRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GCPUsageCostConfigPatchRequestAttributes gcpUsageCostConfigPatchRequestAttributes =
        (GCPUsageCostConfigPatchRequestAttributes) o;
    return Objects.equals(
            this.cudMetadataConfig, gcpUsageCostConfigPatchRequestAttributes.cudMetadataConfig)
        && Objects.equals(this.isEnabled, gcpUsageCostConfigPatchRequestAttributes.isEnabled)
        && Objects.equals(
            this.additionalProperties,
            gcpUsageCostConfigPatchRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cudMetadataConfig, isEnabled, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GCPUsageCostConfigPatchRequestAttributes {\n");
    sb.append("    cudMetadataConfig: ").append(toIndentedString(cudMetadataConfig)).append("\n");
    sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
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
