/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Settings configured on the Nebius Cloud integration account. */
@JsonPropertyOrder({
  NebiusCloudIntegrationAccountSettingsResponse.JSON_PROPERTY_ACCOUNT_TAGS,
  NebiusCloudIntegrationAccountSettingsResponse.JSON_PROPERTY_METRICS_CONFIG,
  NebiusCloudIntegrationAccountSettingsResponse.JSON_PROPERTY_TENANT_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class NebiusCloudIntegrationAccountSettingsResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCOUNT_TAGS = "account_tags";
  private List<String> accountTags = null;

  public static final String JSON_PROPERTY_METRICS_CONFIG = "metrics_config";
  private NebiusCloudIntegrationAccountMetricsConfigResponse metricsConfig;

  public static final String JSON_PROPERTY_TENANT_ID = "tenant_id";
  private String tenantId;

  public NebiusCloudIntegrationAccountSettingsResponse() {}

  @JsonCreator
  public NebiusCloudIntegrationAccountSettingsResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_TENANT_ID) String tenantId) {
    this.tenantId = tenantId;
  }

  public NebiusCloudIntegrationAccountSettingsResponse accountTags(List<String> accountTags) {
    this.accountTags = accountTags;
    return this;
  }

  public NebiusCloudIntegrationAccountSettingsResponse addAccountTagsItem(String accountTagsItem) {
    if (this.accountTags == null) {
      this.accountTags = new ArrayList<>();
    }
    this.accountTags.add(accountTagsItem);
    return this;
  }

  /**
   * Tags applied to all data collected from this Nebius Cloud account.
   *
   * @return accountTags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACCOUNT_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getAccountTags() {
    return accountTags;
  }

  public void setAccountTags(List<String> accountTags) {
    this.accountTags = accountTags;
  }

  public NebiusCloudIntegrationAccountSettingsResponse metricsConfig(
      NebiusCloudIntegrationAccountMetricsConfigResponse metricsConfig) {
    this.metricsConfig = metricsConfig;
    this.unparsed |= metricsConfig.unparsed;
    return this;
  }

  /**
   * Metric collection settings configured on the Nebius Cloud integration account. Absent or empty
   * when no filters are configured.
   *
   * @return metricsConfig
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public NebiusCloudIntegrationAccountMetricsConfigResponse getMetricsConfig() {
    return metricsConfig;
  }

  public void setMetricsConfig(NebiusCloudIntegrationAccountMetricsConfigResponse metricsConfig) {
    this.metricsConfig = metricsConfig;
    if (metricsConfig != null) {
      this.unparsed |= metricsConfig.unparsed;
    }
  }

  public NebiusCloudIntegrationAccountSettingsResponse tenantId(String tenantId) {
    this.tenantId = tenantId;
    return this;
  }

  /**
   * ID of the Nebius tenant being monitored.
   *
   * @return tenantId
   */
  @JsonProperty(JSON_PROPERTY_TENANT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTenantId() {
    return tenantId;
  }

  public void setTenantId(String tenantId) {
    this.tenantId = tenantId;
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
   * @return NebiusCloudIntegrationAccountSettingsResponse
   */
  @JsonAnySetter
  public NebiusCloudIntegrationAccountSettingsResponse putAdditionalProperty(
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

  /** Return true if this NebiusCloudIntegrationAccountSettingsResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NebiusCloudIntegrationAccountSettingsResponse nebiusCloudIntegrationAccountSettingsResponse =
        (NebiusCloudIntegrationAccountSettingsResponse) o;
    return Objects.equals(
            this.accountTags, nebiusCloudIntegrationAccountSettingsResponse.accountTags)
        && Objects.equals(
            this.metricsConfig, nebiusCloudIntegrationAccountSettingsResponse.metricsConfig)
        && Objects.equals(this.tenantId, nebiusCloudIntegrationAccountSettingsResponse.tenantId)
        && Objects.equals(
            this.additionalProperties,
            nebiusCloudIntegrationAccountSettingsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountTags, metricsConfig, tenantId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NebiusCloudIntegrationAccountSettingsResponse {\n");
    sb.append("    accountTags: ").append(toIndentedString(accountTags)).append("\n");
    sb.append("    metricsConfig: ").append(toIndentedString(metricsConfig)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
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
