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
 * Anthropic usage metrics, such as input, output, and cache token consumption by model, workspace,
 * and service tier. With an Analytics API key, usage is also broken down by user, product, context
 * window, inference geography, and speed. This dataflow is always on and cannot be turned off,
 * which is why it appears in responses only.
 */
@JsonPropertyOrder({
  AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse.JSON_PROPERTY_ENABLED,
  AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public static final String JSON_PROPERTY_STATUS = "status";
  private IntegrationAccountDataflowStatus status;

  /**
   * Whether Datadog collects this data. Always <code>true</code>, because this collection cannot be
   * turned off.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getEnabled() {
    return enabled;
  }

  /**
   * Read-only collection status of a dataflow.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IntegrationAccountDataflowStatus getStatus() {
    return status;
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
   * @return AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse
   */
  @JsonAnySetter
  public AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse putAdditionalProperty(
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
   * Return true if this AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse object is
   * equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse
        anthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse =
            (AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse) o;
    return Objects.equals(
            this.enabled, anthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse.enabled)
        && Objects.equals(
            this.status, anthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse.status)
        && Objects.equals(
            this.additionalProperties,
            anthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnthropicUsageAndCostsUsageMetricsIntegrationDataflowResponse {\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
