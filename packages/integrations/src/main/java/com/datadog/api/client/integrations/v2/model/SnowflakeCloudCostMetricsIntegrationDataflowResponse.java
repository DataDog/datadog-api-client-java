/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Cost data aggregated from the Snowflake <code>ORGANIZATION_USAGE</code> schema. Requires <a
 * href="https://docs.datadoghq.com/cloud_cost_management/">Cloud Cost Management</a> to be set up
 * for your organization, and the ORGANIZATION_BILLING_VIEWER database role on the Snowflake role;
 * without both this dataflow collects no data.
 */
@JsonPropertyOrder({
  SnowflakeCloudCostMetricsIntegrationDataflowResponse.JSON_PROPERTY_ENABLED,
  SnowflakeCloudCostMetricsIntegrationDataflowResponse.JSON_PROPERTY_SETTINGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SnowflakeCloudCostMetricsIntegrationDataflowResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_SETTINGS = "settings";
  private SnowflakeCloudCostMetricsIntegrationDataflowSettingsResponse settings;

  public SnowflakeCloudCostMetricsIntegrationDataflowResponse enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether Datadog collects this data.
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

  public SnowflakeCloudCostMetricsIntegrationDataflowResponse settings(
      SnowflakeCloudCostMetricsIntegrationDataflowSettingsResponse settings) {
    this.settings = settings;
    this.unparsed |= settings.unparsed;
    return this;
  }

  /**
   * Settings of the Cloud Cost Management dataflow.
   *
   * @return settings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SnowflakeCloudCostMetricsIntegrationDataflowSettingsResponse getSettings() {
    return settings;
  }

  public void setSettings(SnowflakeCloudCostMetricsIntegrationDataflowSettingsResponse settings) {
    this.settings = settings;
    if (settings != null) {
      this.unparsed |= settings.unparsed;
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
   * @return SnowflakeCloudCostMetricsIntegrationDataflowResponse
   */
  @JsonAnySetter
  public SnowflakeCloudCostMetricsIntegrationDataflowResponse putAdditionalProperty(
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

  /**
   * Return true if this SnowflakeCloudCostMetricsIntegrationDataflowResponse object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SnowflakeCloudCostMetricsIntegrationDataflowResponse
        snowflakeCloudCostMetricsIntegrationDataflowResponse =
            (SnowflakeCloudCostMetricsIntegrationDataflowResponse) o;
    return Objects.equals(
            this.enabled, snowflakeCloudCostMetricsIntegrationDataflowResponse.enabled)
        && Objects.equals(
            this.settings, snowflakeCloudCostMetricsIntegrationDataflowResponse.settings)
        && Objects.equals(
            this.additionalProperties,
            snowflakeCloudCostMetricsIntegrationDataflowResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, settings, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SnowflakeCloudCostMetricsIntegrationDataflowResponse {\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    settings: ").append(toIndentedString(settings)).append("\n");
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
