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

/** Data Datadog collects from OpenAI Compliance, keyed by dataflow ID. */
@JsonPropertyOrder({
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_AGENT_CONSOLE,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_APP_AUTH_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_APP_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_AUDIT_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_AUTH_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_SECURITY_LOGS,
  OpenAIComplianceIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_COMPLIANCE_CONVERSATION_MESSAGES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIComplianceIntegrationDataflowsResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AGENT_CONSOLE =
      "openai-compliance-agent-console";
  private OpenAIComplianceAgentConsoleIntegrationDataflowResponse openaiComplianceAgentConsole;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_APP_AUTH_LOGS =
      "openai-compliance-app-auth-logs";
  private OpenAIComplianceAppAuthLogsIntegrationDataflowResponse openaiComplianceAppAuthLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_APP_LOGS =
      "openai-compliance-app-logs";
  private OpenAIComplianceAppLogsIntegrationDataflowResponse openaiComplianceAppLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AUDIT_LOGS =
      "openai-compliance-audit-logs";
  private OpenAIComplianceAuditLogsIntegrationDataflowResponse openaiComplianceAuditLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AUTH_LOGS =
      "openai-compliance-auth-logs";
  private OpenAIComplianceAuthLogsIntegrationDataflowResponse openaiComplianceAuthLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_LOGS =
      "openai-compliance-codex-logs";
  private OpenAIComplianceCodexLogsIntegrationDataflowResponse openaiComplianceCodexLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_SECURITY_LOGS =
      "openai-compliance-codex-security-logs";
  private OpenAIComplianceCodexSecurityLogsIntegrationDataflowResponse
      openaiComplianceCodexSecurityLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CONVERSATION_MESSAGES =
      "openai-compliance-conversation-messages";
  private OpenAIComplianceConversationMessagesIntegrationDataflowResponse
      openaiComplianceConversationMessages;

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceAgentConsole(
      OpenAIComplianceAgentConsoleIntegrationDataflowResponse openaiComplianceAgentConsole) {
    this.openaiComplianceAgentConsole = openaiComplianceAgentConsole;
    this.unparsed |= openaiComplianceAgentConsole.unparsed;
    return this;
  }

  /**
   * ChatGPT conversation messages, shown in Agent Console. Requires the <code>
   * chatgpt.enterprise.compliance_logs_platform.conversation_message.read</code> scope on the API
   * key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceAgentConsole
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_AGENT_CONSOLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceAgentConsoleIntegrationDataflowResponse getOpenaiComplianceAgentConsole() {
    return openaiComplianceAgentConsole;
  }

  public void setOpenaiComplianceAgentConsole(
      OpenAIComplianceAgentConsoleIntegrationDataflowResponse openaiComplianceAgentConsole) {
    this.openaiComplianceAgentConsole = openaiComplianceAgentConsole;
    if (openaiComplianceAgentConsole != null) {
      this.unparsed |= openaiComplianceAgentConsole.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceAppAuthLogs(
      OpenAIComplianceAppAuthLogsIntegrationDataflowResponse openaiComplianceAppAuthLogs) {
    this.openaiComplianceAppAuthLogs = openaiComplianceAppAuthLogs;
    this.unparsed |= openaiComplianceAppAuthLogs.unparsed;
    return this;
  }

  /**
   * Connector linking and unlinking activity, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Logs appear only when the corresponding activity occurs in the
   * workspace. Requires the <code>chatgpt.enterprise.compliance_logs_platform.app_auth_log.read
   * </code> scope on the API key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceAppAuthLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_APP_AUTH_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceAppAuthLogsIntegrationDataflowResponse getOpenaiComplianceAppAuthLogs() {
    return openaiComplianceAppAuthLogs;
  }

  public void setOpenaiComplianceAppAuthLogs(
      OpenAIComplianceAppAuthLogsIntegrationDataflowResponse openaiComplianceAppAuthLogs) {
    this.openaiComplianceAppAuthLogs = openaiComplianceAppAuthLogs;
    if (openaiComplianceAppAuthLogs != null) {
      this.unparsed |= openaiComplianceAppAuthLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceAppLogs(
      OpenAIComplianceAppLogsIntegrationDataflowResponse openaiComplianceAppLogs) {
    this.openaiComplianceAppLogs = openaiComplianceAppLogs;
    this.unparsed |= openaiComplianceAppLogs.unparsed;
    return this;
  }

  /**
   * Requests and responses for apps used in ChatGPT, such as MCP connectors, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Logs appear only when the corresponding activity occurs in the
   * workspace. Requires the <code>chatgpt.enterprise.compliance_logs_platform.app_log.read</code>
   * scope on the API key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceAppLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_APP_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceAppLogsIntegrationDataflowResponse getOpenaiComplianceAppLogs() {
    return openaiComplianceAppLogs;
  }

  public void setOpenaiComplianceAppLogs(
      OpenAIComplianceAppLogsIntegrationDataflowResponse openaiComplianceAppLogs) {
    this.openaiComplianceAppLogs = openaiComplianceAppLogs;
    if (openaiComplianceAppLogs != null) {
      this.unparsed |= openaiComplianceAppLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceAuditLogs(
      OpenAIComplianceAuditLogsIntegrationDataflowResponse openaiComplianceAuditLogs) {
    this.openaiComplianceAuditLogs = openaiComplianceAuditLogs;
    this.unparsed |= openaiComplianceAuditLogs.unparsed;
    return this;
  }

  /**
   * Workspace administration and configuration activity, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Requires the <code>
   * chatgpt.enterprise.compliance_logs_platform.audit_log.read</code> scope on the API key. Without
   * it, this dataflow collects no data.
   *
   * @return openaiComplianceAuditLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_AUDIT_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceAuditLogsIntegrationDataflowResponse getOpenaiComplianceAuditLogs() {
    return openaiComplianceAuditLogs;
  }

  public void setOpenaiComplianceAuditLogs(
      OpenAIComplianceAuditLogsIntegrationDataflowResponse openaiComplianceAuditLogs) {
    this.openaiComplianceAuditLogs = openaiComplianceAuditLogs;
    if (openaiComplianceAuditLogs != null) {
      this.unparsed |= openaiComplianceAuditLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceAuthLogs(
      OpenAIComplianceAuthLogsIntegrationDataflowResponse openaiComplianceAuthLogs) {
    this.openaiComplianceAuthLogs = openaiComplianceAuthLogs;
    this.unparsed |= openaiComplianceAuthLogs.unparsed;
    return this;
  }

  /**
   * User sign-in and authentication activity, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Requires the <code>
   * chatgpt.enterprise.compliance_logs_platform.auth_log.read</code> scope on the API key. Without
   * it, this dataflow collects no data.
   *
   * @return openaiComplianceAuthLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_AUTH_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceAuthLogsIntegrationDataflowResponse getOpenaiComplianceAuthLogs() {
    return openaiComplianceAuthLogs;
  }

  public void setOpenaiComplianceAuthLogs(
      OpenAIComplianceAuthLogsIntegrationDataflowResponse openaiComplianceAuthLogs) {
    this.openaiComplianceAuthLogs = openaiComplianceAuthLogs;
    if (openaiComplianceAuthLogs != null) {
      this.unparsed |= openaiComplianceAuthLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceCodexLogs(
      OpenAIComplianceCodexLogsIntegrationDataflowResponse openaiComplianceCodexLogs) {
    this.openaiComplianceCodexLogs = openaiComplianceCodexLogs;
    this.unparsed |= openaiComplianceCodexLogs.unparsed;
    return this;
  }

  /**
   * Codex activity, including prompts, model responses, and tool and MCP calls, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Logs appear only when the corresponding activity occurs in the
   * workspace. Requires the <code>chatgpt.enterprise.compliance_logs_platform.codex_log.read</code>
   * scope on the API key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceCodexLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceCodexLogsIntegrationDataflowResponse getOpenaiComplianceCodexLogs() {
    return openaiComplianceCodexLogs;
  }

  public void setOpenaiComplianceCodexLogs(
      OpenAIComplianceCodexLogsIntegrationDataflowResponse openaiComplianceCodexLogs) {
    this.openaiComplianceCodexLogs = openaiComplianceCodexLogs;
    if (openaiComplianceCodexLogs != null) {
      this.unparsed |= openaiComplianceCodexLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceCodexSecurityLogs(
      OpenAIComplianceCodexSecurityLogsIntegrationDataflowResponse
          openaiComplianceCodexSecurityLogs) {
    this.openaiComplianceCodexSecurityLogs = openaiComplianceCodexSecurityLogs;
    this.unparsed |= openaiComplianceCodexSecurityLogs.unparsed;
    return this;
  }

  /**
   * Findings from Codex code scanning, collected into <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Produces data only for workspaces that run Codex code scanning.
   * Requires the <code>chatgpt.enterprise.compliance_logs_platform.codex_security_log.read</code>
   * scope on the API key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceCodexSecurityLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_SECURITY_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceCodexSecurityLogsIntegrationDataflowResponse
      getOpenaiComplianceCodexSecurityLogs() {
    return openaiComplianceCodexSecurityLogs;
  }

  public void setOpenaiComplianceCodexSecurityLogs(
      OpenAIComplianceCodexSecurityLogsIntegrationDataflowResponse
          openaiComplianceCodexSecurityLogs) {
    this.openaiComplianceCodexSecurityLogs = openaiComplianceCodexSecurityLogs;
    if (openaiComplianceCodexSecurityLogs != null) {
      this.unparsed |= openaiComplianceCodexSecurityLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsResponse openaiComplianceConversationMessages(
      OpenAIComplianceConversationMessagesIntegrationDataflowResponse
          openaiComplianceConversationMessages) {
    this.openaiComplianceConversationMessages = openaiComplianceConversationMessages;
    this.unparsed |= openaiComplianceConversationMessages.unparsed;
    return this;
  }

  /**
   * User and assistant messages in ChatGPT conversations, including message content, collected into
   * <a href="https://docs.datadoghq.com/logs/">Log Management</a> with the source <code>
   * openai-compliance</code>. Requires the <code>
   * chatgpt.enterprise.compliance_logs_platform.conversation_message.read</code> scope on the API
   * key. Without it, this dataflow collects no data.
   *
   * @return openaiComplianceConversationMessages
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_COMPLIANCE_CONVERSATION_MESSAGES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIComplianceConversationMessagesIntegrationDataflowResponse
      getOpenaiComplianceConversationMessages() {
    return openaiComplianceConversationMessages;
  }

  public void setOpenaiComplianceConversationMessages(
      OpenAIComplianceConversationMessagesIntegrationDataflowResponse
          openaiComplianceConversationMessages) {
    this.openaiComplianceConversationMessages = openaiComplianceConversationMessages;
    if (openaiComplianceConversationMessages != null) {
      this.unparsed |= openaiComplianceConversationMessages.unparsed;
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
   * @return OpenAIComplianceIntegrationDataflowsResponse
   */
  @JsonAnySetter
  public OpenAIComplianceIntegrationDataflowsResponse putAdditionalProperty(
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

  /** Return true if this OpenAIComplianceIntegrationDataflowsResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIComplianceIntegrationDataflowsResponse openAiComplianceIntegrationDataflowsResponse =
        (OpenAIComplianceIntegrationDataflowsResponse) o;
    return Objects.equals(
            this.openaiComplianceAgentConsole,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceAgentConsole)
        && Objects.equals(
            this.openaiComplianceAppAuthLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceAppAuthLogs)
        && Objects.equals(
            this.openaiComplianceAppLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceAppLogs)
        && Objects.equals(
            this.openaiComplianceAuditLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceAuditLogs)
        && Objects.equals(
            this.openaiComplianceAuthLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceAuthLogs)
        && Objects.equals(
            this.openaiComplianceCodexLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceCodexLogs)
        && Objects.equals(
            this.openaiComplianceCodexSecurityLogs,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceCodexSecurityLogs)
        && Objects.equals(
            this.openaiComplianceConversationMessages,
            openAiComplianceIntegrationDataflowsResponse.openaiComplianceConversationMessages)
        && Objects.equals(
            this.additionalProperties,
            openAiComplianceIntegrationDataflowsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        openaiComplianceAgentConsole,
        openaiComplianceAppAuthLogs,
        openaiComplianceAppLogs,
        openaiComplianceAuditLogs,
        openaiComplianceAuthLogs,
        openaiComplianceCodexLogs,
        openaiComplianceCodexSecurityLogs,
        openaiComplianceConversationMessages,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIComplianceIntegrationDataflowsResponse {\n");
    sb.append("    openaiComplianceAgentConsole: ")
        .append(toIndentedString(openaiComplianceAgentConsole))
        .append("\n");
    sb.append("    openaiComplianceAppAuthLogs: ")
        .append(toIndentedString(openaiComplianceAppAuthLogs))
        .append("\n");
    sb.append("    openaiComplianceAppLogs: ")
        .append(toIndentedString(openaiComplianceAppLogs))
        .append("\n");
    sb.append("    openaiComplianceAuditLogs: ")
        .append(toIndentedString(openaiComplianceAuditLogs))
        .append("\n");
    sb.append("    openaiComplianceAuthLogs: ")
        .append(toIndentedString(openaiComplianceAuthLogs))
        .append("\n");
    sb.append("    openaiComplianceCodexLogs: ")
        .append(toIndentedString(openaiComplianceCodexLogs))
        .append("\n");
    sb.append("    openaiComplianceCodexSecurityLogs: ")
        .append(toIndentedString(openaiComplianceCodexSecurityLogs))
        .append("\n");
    sb.append("    openaiComplianceConversationMessages: ")
        .append(toIndentedString(openaiComplianceConversationMessages))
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
