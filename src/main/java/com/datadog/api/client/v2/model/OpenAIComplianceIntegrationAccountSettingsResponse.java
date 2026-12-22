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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Settings configured on the OpenAI Compliance integration account. */
@JsonPropertyOrder({
  OpenAIComplianceIntegrationAccountSettingsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIComplianceIntegrationAccountSettingsResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID =
      "openai_compliance_workspace_id";
  private String openaiComplianceWorkspaceId;

  public OpenAIComplianceIntegrationAccountSettingsResponse() {}

  @JsonCreator
  public OpenAIComplianceIntegrationAccountSettingsResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID)
          String openaiComplianceWorkspaceId) {
    this.openaiComplianceWorkspaceId = openaiComplianceWorkspaceId;
  }

  public OpenAIComplianceIntegrationAccountSettingsResponse openaiComplianceWorkspaceId(
      String openaiComplianceWorkspaceId) {
    this.openaiComplianceWorkspaceId = openaiComplianceWorkspaceId;
    return this;
  }

  /**
   * ID of the ChatGPT workspace (a UUID), shown under <strong>Workspace details</strong> in the
   * ChatGPT workspace settings. Use the workspace ID, not the organization ID.
   *
   * @return openaiComplianceWorkspaceId
   */
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOpenaiComplianceWorkspaceId() {
    return openaiComplianceWorkspaceId;
  }

  public void setOpenaiComplianceWorkspaceId(String openaiComplianceWorkspaceId) {
    this.openaiComplianceWorkspaceId = openaiComplianceWorkspaceId;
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
   * @return OpenAIComplianceIntegrationAccountSettingsResponse
   */
  @JsonAnySetter
  public OpenAIComplianceIntegrationAccountSettingsResponse putAdditionalProperty(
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
   * Return true if this OpenAIComplianceIntegrationAccountSettingsResponse object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIComplianceIntegrationAccountSettingsResponse
        openAiComplianceIntegrationAccountSettingsResponse =
            (OpenAIComplianceIntegrationAccountSettingsResponse) o;
    return Objects.equals(
            this.openaiComplianceWorkspaceId,
            openAiComplianceIntegrationAccountSettingsResponse.openaiComplianceWorkspaceId)
        && Objects.equals(
            this.additionalProperties,
            openAiComplianceIntegrationAccountSettingsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(openaiComplianceWorkspaceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIComplianceIntegrationAccountSettingsResponse {\n");
    sb.append("    openaiComplianceWorkspaceId: ")
        .append(toIndentedString(openaiComplianceWorkspaceId))
        .append("\n");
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
