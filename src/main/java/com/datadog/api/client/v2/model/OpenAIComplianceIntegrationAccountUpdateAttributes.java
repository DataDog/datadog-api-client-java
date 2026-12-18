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

/**
 * Writable attributes used to update an OpenAI Compliance integration account. Every field is
 * optional. Only the provided fields are changed. When <code>dataflows</code> is provided, only the
 * dataflow IDs in the request are modified. Dataflows omitted from the map keep their current
 * configuration.
 */
@JsonPropertyOrder({
  OpenAIComplianceIntegrationAccountUpdateAttributes.JSON_PROPERTY_AUTHENTICATION,
  OpenAIComplianceIntegrationAccountUpdateAttributes.JSON_PROPERTY_DATAFLOWS,
  OpenAIComplianceIntegrationAccountUpdateAttributes.JSON_PROPERTY_NAME,
  OpenAIComplianceIntegrationAccountUpdateAttributes.JSON_PROPERTY_SETTINGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIComplianceIntegrationAccountUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHENTICATION = "authentication";
  private OpenAIComplianceIntegrationAccountAuthenticationUpdate authentication;

  public static final String JSON_PROPERTY_DATAFLOWS = "dataflows";
  private OpenAIComplianceIntegrationDataflowsRequest dataflows;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SETTINGS = "settings";
  private OpenAIComplianceIntegrationAccountSettingsUpdate settings;

  public OpenAIComplianceIntegrationAccountUpdateAttributes authentication(
      OpenAIComplianceIntegrationAccountAuthenticationUpdate authentication) {
    this.authentication = authentication;
    this.unparsed |= authentication.unparsed;
    return this;
  }

  /**
   * Authentication for updating the OpenAI Compliance integration account. Exactly one method is
   * set.
   *
   * @return authentication
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHENTICATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceIntegrationAccountAuthenticationUpdate getAuthentication() {
    return authentication;
  }

  public void setAuthentication(
      OpenAIComplianceIntegrationAccountAuthenticationUpdate authentication) {
    this.authentication = authentication;
    if (authentication != null) {
      this.unparsed |= authentication.unparsed;
    }
  }

  public OpenAIComplianceIntegrationAccountUpdateAttributes dataflows(
      OpenAIComplianceIntegrationDataflowsRequest dataflows) {
    this.dataflows = dataflows;
    this.unparsed |= dataflows.unparsed;
    return this;
  }

  /**
   * Data Datadog collects from OpenAI Compliance, keyed by dataflow ID. Each dataflow turns on a
   * distinct type of collection. Set <code>enabled</code> to start or stop a dataflow. Every
   * dataflow defaults to <code>false</code> when the account is created. On update, omitted fields
   * keep their current values. Every dataflow requires a ChatGPT Enterprise or Edu workspace. If
   * the workspace's Compliance API IP allowlist has entries, it must include the Datadog Webhooks
   * IP ranges. If you enable a dataflow without these, Datadog stores the setting but collects no
   * data. Logs older than 18 hours are not imported.
   *
   * @return dataflows
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATAFLOWS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceIntegrationDataflowsRequest getDataflows() {
    return dataflows;
  }

  public void setDataflows(OpenAIComplianceIntegrationDataflowsRequest dataflows) {
    this.dataflows = dataflows;
    if (dataflows != null) {
      this.unparsed |= dataflows.unparsed;
    }
  }

  public OpenAIComplianceIntegrationAccountUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Human-readable name of the OpenAI Compliance integration account.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public OpenAIComplianceIntegrationAccountUpdateAttributes settings(
      OpenAIComplianceIntegrationAccountSettingsUpdate settings) {
    this.settings = settings;
    this.unparsed |= settings.unparsed;
    return this;
  }

  /**
   * Settings for updating the OpenAI Compliance integration account. Only the provided fields are
   * changed.
   *
   * @return settings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SETTINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceIntegrationAccountSettingsUpdate getSettings() {
    return settings;
  }

  public void setSettings(OpenAIComplianceIntegrationAccountSettingsUpdate settings) {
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
   * @return OpenAIComplianceIntegrationAccountUpdateAttributes
   */
  @JsonAnySetter
  public OpenAIComplianceIntegrationAccountUpdateAttributes putAdditionalProperty(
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
   * Return true if this OpenAIComplianceIntegrationAccountUpdateAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIComplianceIntegrationAccountUpdateAttributes
        openAiComplianceIntegrationAccountUpdateAttributes =
            (OpenAIComplianceIntegrationAccountUpdateAttributes) o;
    return Objects.equals(
            this.authentication, openAiComplianceIntegrationAccountUpdateAttributes.authentication)
        && Objects.equals(
            this.dataflows, openAiComplianceIntegrationAccountUpdateAttributes.dataflows)
        && Objects.equals(this.name, openAiComplianceIntegrationAccountUpdateAttributes.name)
        && Objects.equals(
            this.settings, openAiComplianceIntegrationAccountUpdateAttributes.settings)
        && Objects.equals(
            this.additionalProperties,
            openAiComplianceIntegrationAccountUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(authentication, dataflows, name, settings, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIComplianceIntegrationAccountUpdateAttributes {\n");
    sb.append("    authentication: ").append(toIndentedString(authentication)).append("\n");
    sb.append("    dataflows: ").append(toIndentedString(dataflows)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
