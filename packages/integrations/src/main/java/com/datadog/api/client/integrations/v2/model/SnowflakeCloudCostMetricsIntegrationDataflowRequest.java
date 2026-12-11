/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Cost data aggregated from the Snowflake <code>ORGANIZATION_USAGE</code> schema. <a
 * href="https://docs.datadoghq.com/cloud_cost_management/">Cloud Cost Management</a> must be
 * enabled for your organization while this dataflow is enabled. Any request that enables this
 * dataflow without Cloud Cost Management is rejected with a <code>422</code> response. The
 * Snowflake role also needs the ORGANIZATION_BILLING_VIEWER database role to read the underlying
 * cost views; without that role this dataflow collects no data.
 */
@JsonPropertyOrder({
  SnowflakeCloudCostMetricsIntegrationDataflowRequest.JSON_PROPERTY_ENABLED,
  SnowflakeCloudCostMetricsIntegrationDataflowRequest.JSON_PROPERTY_SETTINGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SnowflakeCloudCostMetricsIntegrationDataflowRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_SETTINGS = "settings";
  private SnowflakeCloudCostMetricsIntegrationDataflowSettingsRequest settings;

  public SnowflakeCloudCostMetricsIntegrationDataflowRequest enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether Datadog collects this data. Defaults to <code>false</code>; set to <code>true</code> to
   * start collection.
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

  public SnowflakeCloudCostMetricsIntegrationDataflowRequest settings(
      SnowflakeCloudCostMetricsIntegrationDataflowSettingsRequest settings) {
    this.settings = settings;
    this.unparsed |= settings.unparsed;
    return this;
  }

  /**
   * Settings of the Cloud Cost Management dataflow. Only the fields provided are changed.
   *
   * @return settings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SnowflakeCloudCostMetricsIntegrationDataflowSettingsRequest getSettings() {
    return settings;
  }

  public void setSettings(SnowflakeCloudCostMetricsIntegrationDataflowSettingsRequest settings) {
    this.settings = settings;
    if (settings != null) {
      this.unparsed |= settings.unparsed;
    }
  }

  /**
   * Return true if this SnowflakeCloudCostMetricsIntegrationDataflowRequest object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SnowflakeCloudCostMetricsIntegrationDataflowRequest
        snowflakeCloudCostMetricsIntegrationDataflowRequest =
            (SnowflakeCloudCostMetricsIntegrationDataflowRequest) o;
    return Objects.equals(this.enabled, snowflakeCloudCostMetricsIntegrationDataflowRequest.enabled)
        && Objects.equals(
            this.settings, snowflakeCloudCostMetricsIntegrationDataflowRequest.settings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, settings);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SnowflakeCloudCostMetricsIntegrationDataflowRequest {\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    settings: ").append(toIndentedString(settings)).append("\n");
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
