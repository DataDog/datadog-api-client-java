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
 * Data Datadog collects from OpenAI Compliance, keyed by dataflow ID. Each dataflow turns on a
 * distinct type of collection. Set <code>enabled</code> to start or stop a dataflow. Every dataflow
 * defaults to <code>false</code> when the account is created. On update, omitted fields keep their
 * current values. Every dataflow requires a ChatGPT Enterprise or Edu workspace. If the workspace's
 * Compliance API IP allowlist has entries, it must include the Datadog Webhooks IP ranges. If you
 * enable a dataflow without these, Datadog stores the setting but collects no data. Logs older than
 * 18 hours are not imported.
 */
@JsonPropertyOrder({
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_AGENT_CONSOLE,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_APP_AUTH_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_APP_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_AUDIT_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_AUTH_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_SECURITY_LOGS,
  OpenAIComplianceIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_COMPLIANCE_CONVERSATION_MESSAGES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIComplianceIntegrationDataflowsRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AGENT_CONSOLE =
      "openai-compliance-agent-console";
  private OpenAIComplianceAgentConsoleIntegrationDataflowRequest openaiComplianceAgentConsole;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_APP_AUTH_LOGS =
      "openai-compliance-app-auth-logs";
  private OpenAIComplianceAppAuthLogsIntegrationDataflowRequest openaiComplianceAppAuthLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_APP_LOGS =
      "openai-compliance-app-logs";
  private OpenAIComplianceAppLogsIntegrationDataflowRequest openaiComplianceAppLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AUDIT_LOGS =
      "openai-compliance-audit-logs";
  private OpenAIComplianceAuditLogsIntegrationDataflowRequest openaiComplianceAuditLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_AUTH_LOGS =
      "openai-compliance-auth-logs";
  private OpenAIComplianceAuthLogsIntegrationDataflowRequest openaiComplianceAuthLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_LOGS =
      "openai-compliance-codex-logs";
  private OpenAIComplianceCodexLogsIntegrationDataflowRequest openaiComplianceCodexLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CODEX_SECURITY_LOGS =
      "openai-compliance-codex-security-logs";
  private OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest
      openaiComplianceCodexSecurityLogs;

  public static final String JSON_PROPERTY_OPENAI_COMPLIANCE_CONVERSATION_MESSAGES =
      "openai-compliance-conversation-messages";
  private OpenAIComplianceConversationMessagesIntegrationDataflowRequest
      openaiComplianceConversationMessages;

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceAgentConsole(
      OpenAIComplianceAgentConsoleIntegrationDataflowRequest openaiComplianceAgentConsole) {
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
  public OpenAIComplianceAgentConsoleIntegrationDataflowRequest getOpenaiComplianceAgentConsole() {
    return openaiComplianceAgentConsole;
  }

  public void setOpenaiComplianceAgentConsole(
      OpenAIComplianceAgentConsoleIntegrationDataflowRequest openaiComplianceAgentConsole) {
    this.openaiComplianceAgentConsole = openaiComplianceAgentConsole;
    if (openaiComplianceAgentConsole != null) {
      this.unparsed |= openaiComplianceAgentConsole.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceAppAuthLogs(
      OpenAIComplianceAppAuthLogsIntegrationDataflowRequest openaiComplianceAppAuthLogs) {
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
  public OpenAIComplianceAppAuthLogsIntegrationDataflowRequest getOpenaiComplianceAppAuthLogs() {
    return openaiComplianceAppAuthLogs;
  }

  public void setOpenaiComplianceAppAuthLogs(
      OpenAIComplianceAppAuthLogsIntegrationDataflowRequest openaiComplianceAppAuthLogs) {
    this.openaiComplianceAppAuthLogs = openaiComplianceAppAuthLogs;
    if (openaiComplianceAppAuthLogs != null) {
      this.unparsed |= openaiComplianceAppAuthLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceAppLogs(
      OpenAIComplianceAppLogsIntegrationDataflowRequest openaiComplianceAppLogs) {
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
  public OpenAIComplianceAppLogsIntegrationDataflowRequest getOpenaiComplianceAppLogs() {
    return openaiComplianceAppLogs;
  }

  public void setOpenaiComplianceAppLogs(
      OpenAIComplianceAppLogsIntegrationDataflowRequest openaiComplianceAppLogs) {
    this.openaiComplianceAppLogs = openaiComplianceAppLogs;
    if (openaiComplianceAppLogs != null) {
      this.unparsed |= openaiComplianceAppLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceAuditLogs(
      OpenAIComplianceAuditLogsIntegrationDataflowRequest openaiComplianceAuditLogs) {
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
  public OpenAIComplianceAuditLogsIntegrationDataflowRequest getOpenaiComplianceAuditLogs() {
    return openaiComplianceAuditLogs;
  }

  public void setOpenaiComplianceAuditLogs(
      OpenAIComplianceAuditLogsIntegrationDataflowRequest openaiComplianceAuditLogs) {
    this.openaiComplianceAuditLogs = openaiComplianceAuditLogs;
    if (openaiComplianceAuditLogs != null) {
      this.unparsed |= openaiComplianceAuditLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceAuthLogs(
      OpenAIComplianceAuthLogsIntegrationDataflowRequest openaiComplianceAuthLogs) {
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
  public OpenAIComplianceAuthLogsIntegrationDataflowRequest getOpenaiComplianceAuthLogs() {
    return openaiComplianceAuthLogs;
  }

  public void setOpenaiComplianceAuthLogs(
      OpenAIComplianceAuthLogsIntegrationDataflowRequest openaiComplianceAuthLogs) {
    this.openaiComplianceAuthLogs = openaiComplianceAuthLogs;
    if (openaiComplianceAuthLogs != null) {
      this.unparsed |= openaiComplianceAuthLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceCodexLogs(
      OpenAIComplianceCodexLogsIntegrationDataflowRequest openaiComplianceCodexLogs) {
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
  public OpenAIComplianceCodexLogsIntegrationDataflowRequest getOpenaiComplianceCodexLogs() {
    return openaiComplianceCodexLogs;
  }

  public void setOpenaiComplianceCodexLogs(
      OpenAIComplianceCodexLogsIntegrationDataflowRequest openaiComplianceCodexLogs) {
    this.openaiComplianceCodexLogs = openaiComplianceCodexLogs;
    if (openaiComplianceCodexLogs != null) {
      this.unparsed |= openaiComplianceCodexLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceCodexSecurityLogs(
      OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest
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
  public OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest
      getOpenaiComplianceCodexSecurityLogs() {
    return openaiComplianceCodexSecurityLogs;
  }

  public void setOpenaiComplianceCodexSecurityLogs(
      OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest
          openaiComplianceCodexSecurityLogs) {
    this.openaiComplianceCodexSecurityLogs = openaiComplianceCodexSecurityLogs;
    if (openaiComplianceCodexSecurityLogs != null) {
      this.unparsed |= openaiComplianceCodexSecurityLogs.unparsed;
    }
  }

  public OpenAIComplianceIntegrationDataflowsRequest openaiComplianceConversationMessages(
      OpenAIComplianceConversationMessagesIntegrationDataflowRequest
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
  public OpenAIComplianceConversationMessagesIntegrationDataflowRequest
      getOpenaiComplianceConversationMessages() {
    return openaiComplianceConversationMessages;
  }

  public void setOpenaiComplianceConversationMessages(
      OpenAIComplianceConversationMessagesIntegrationDataflowRequest
          openaiComplianceConversationMessages) {
    this.openaiComplianceConversationMessages = openaiComplianceConversationMessages;
    if (openaiComplianceConversationMessages != null) {
      this.unparsed |= openaiComplianceConversationMessages.unparsed;
    }
  }

  /** Return true if this OpenAIComplianceIntegrationDataflowsRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIComplianceIntegrationDataflowsRequest openAiComplianceIntegrationDataflowsRequest =
        (OpenAIComplianceIntegrationDataflowsRequest) o;
    return Objects.equals(
            this.openaiComplianceAgentConsole,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceAgentConsole)
        && Objects.equals(
            this.openaiComplianceAppAuthLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceAppAuthLogs)
        && Objects.equals(
            this.openaiComplianceAppLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceAppLogs)
        && Objects.equals(
            this.openaiComplianceAuditLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceAuditLogs)
        && Objects.equals(
            this.openaiComplianceAuthLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceAuthLogs)
        && Objects.equals(
            this.openaiComplianceCodexLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceCodexLogs)
        && Objects.equals(
            this.openaiComplianceCodexSecurityLogs,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceCodexSecurityLogs)
        && Objects.equals(
            this.openaiComplianceConversationMessages,
            openAiComplianceIntegrationDataflowsRequest.openaiComplianceConversationMessages);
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
        openaiComplianceConversationMessages);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIComplianceIntegrationDataflowsRequest {\n");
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
