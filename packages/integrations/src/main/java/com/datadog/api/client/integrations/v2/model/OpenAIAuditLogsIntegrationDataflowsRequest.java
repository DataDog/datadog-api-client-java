/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Data Datadog collects from OpenAI Audit Logs, keyed by dataflow ID. Set <code>enabled</code> to
 * start or stop a dataflow. Creating an account requires <code>openai-audit-logs</code> with <code>
 * enabled</code> set explicitly. On update, omitted fields keep their current values. Every
 * dataflow requires audit logging to be enabled in your OpenAI organization. If you enable a
 * dataflow without it, Datadog stores the setting but collects no data.
 */
@JsonPropertyOrder({OpenAIAuditLogsIntegrationDataflowsRequest.JSON_PROPERTY_OPENAI_AUDIT_LOGS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIAuditLogsIntegrationDataflowsRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_AUDIT_LOGS = "openai-audit-logs";
  private OpenAIAuditLogsAuditLogsIntegrationDataflowRequest openaiAuditLogs;

  public OpenAIAuditLogsIntegrationDataflowsRequest() {}

  @JsonCreator
  public OpenAIAuditLogsIntegrationDataflowsRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_OPENAI_AUDIT_LOGS)
          OpenAIAuditLogsAuditLogsIntegrationDataflowRequest openaiAuditLogs) {
    this.openaiAuditLogs = openaiAuditLogs;
    this.unparsed |= openaiAuditLogs.unparsed;
  }

  public OpenAIAuditLogsIntegrationDataflowsRequest openaiAuditLogs(
      OpenAIAuditLogsAuditLogsIntegrationDataflowRequest openaiAuditLogs) {
    this.openaiAuditLogs = openaiAuditLogs;
    this.unparsed |= openaiAuditLogs.unparsed;
    return this;
  }

  /**
   * Audit logs from the OpenAI API Platform, covering API key, project, service account, user,
   * invite, and login activity, along with role assignments, groups, SSO and SCIM, IP allowlist,
   * certificate, and rate limit changes. Use them to investigate administrative activity in <a
   * href="https://docs.datadoghq.com/logs/">Log Management</a> and build detections in <a
   * href="https://docs.datadoghq.com/security/cloud_siem/">Cloud SIEM</a>. Requires audit logging
   * to be enabled in the OpenAI organization. Without it, this dataflow collects no data. Events
   * older than 18 hours are not imported.
   *
   * @return openaiAuditLogs
   */
  @JsonProperty(JSON_PROPERTY_OPENAI_AUDIT_LOGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OpenAIAuditLogsAuditLogsIntegrationDataflowRequest getOpenaiAuditLogs() {
    return openaiAuditLogs;
  }

  public void setOpenaiAuditLogs(
      OpenAIAuditLogsAuditLogsIntegrationDataflowRequest openaiAuditLogs) {
    this.openaiAuditLogs = openaiAuditLogs;
    if (openaiAuditLogs != null) {
      this.unparsed |= openaiAuditLogs.unparsed;
    }
  }

  /** Return true if this OpenAIAuditLogsIntegrationDataflowsRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIAuditLogsIntegrationDataflowsRequest openAiAuditLogsIntegrationDataflowsRequest =
        (OpenAIAuditLogsIntegrationDataflowsRequest) o;
    return Objects.equals(
        this.openaiAuditLogs, openAiAuditLogsIntegrationDataflowsRequest.openaiAuditLogs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(openaiAuditLogs);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIAuditLogsIntegrationDataflowsRequest {\n");
    sb.append("    openaiAuditLogs: ").append(toIndentedString(openaiAuditLogs)).append("\n");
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
