/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Settings for updating the OpenAI Compliance integration account. Only the provided fields are
 * changed.
 */
@JsonPropertyOrder({
  OpenAIComplianceIntegrationAccountSettingsUpdate.JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIComplianceIntegrationAccountSettingsUpdate {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID =
      "openai_compliance_workspace_id";
  private String openaiComplianceWorkspaceId;

  public OpenAIComplianceIntegrationAccountSettingsUpdate openaiComplianceWorkspaceId(
      String openaiComplianceWorkspaceId) {
    this.openaiComplianceWorkspaceId = openaiComplianceWorkspaceId;
    return this;
  }

  /**
   * ID of the ChatGPT workspace (a UUID), shown under <strong>Workspace details</strong> in the
   * ChatGPT workspace settings. Use the workspace ID, not the organization ID. A value that is not
   * a UUID is rejected with a <code>422</code> response.
   *
   * @return openaiComplianceWorkspaceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_WORKSPACE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOpenaiComplianceWorkspaceId() {
    return openaiComplianceWorkspaceId;
  }

  public void setOpenaiComplianceWorkspaceId(String openaiComplianceWorkspaceId) {
    this.openaiComplianceWorkspaceId = openaiComplianceWorkspaceId;
  }

  /** Return true if this OpenAIComplianceIntegrationAccountSettingsUpdate object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIComplianceIntegrationAccountSettingsUpdate
        openAiComplianceIntegrationAccountSettingsUpdate =
            (OpenAIComplianceIntegrationAccountSettingsUpdate) o;
    return Objects.equals(
        this.openaiComplianceWorkspaceId,
        openAiComplianceIntegrationAccountSettingsUpdate.openaiComplianceWorkspaceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(openaiComplianceWorkspaceId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIComplianceIntegrationAccountSettingsUpdate {\n");
    sb.append("    openaiComplianceWorkspaceId: ")
        .append(toIndentedString(openaiComplianceWorkspaceId))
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
