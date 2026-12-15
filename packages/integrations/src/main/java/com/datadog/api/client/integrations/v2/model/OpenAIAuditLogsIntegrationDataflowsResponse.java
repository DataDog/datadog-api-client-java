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

/** Data Datadog collects from OpenAI Audit Logs, keyed by dataflow ID. */
@JsonPropertyOrder({OpenAIAuditLogsIntegrationDataflowsResponse.JSON_PROPERTY_OPENAI_AUDIT_LOGS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIAuditLogsIntegrationDataflowsResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPENAI_AUDIT_LOGS = "openai-audit-logs";
  private OpenAIAuditLogsAuditLogsIntegrationDataflowResponse openaiAuditLogs;

  public OpenAIAuditLogsIntegrationDataflowsResponse openaiAuditLogs(
      OpenAIAuditLogsAuditLogsIntegrationDataflowResponse openaiAuditLogs) {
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
   * to be enabled in the OpenAI organization. Without it, this dataflow collects no data.
   *
   * @return openaiAuditLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPENAI_AUDIT_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OpenAIAuditLogsAuditLogsIntegrationDataflowResponse getOpenaiAuditLogs() {
    return openaiAuditLogs;
  }

  public void setOpenaiAuditLogs(
      OpenAIAuditLogsAuditLogsIntegrationDataflowResponse openaiAuditLogs) {
    this.openaiAuditLogs = openaiAuditLogs;
    if (openaiAuditLogs != null) {
      this.unparsed |= openaiAuditLogs.unparsed;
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
   * @return OpenAIAuditLogsIntegrationDataflowsResponse
   */
  @JsonAnySetter
  public OpenAIAuditLogsIntegrationDataflowsResponse putAdditionalProperty(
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

  /** Return true if this OpenAIAuditLogsIntegrationDataflowsResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIAuditLogsIntegrationDataflowsResponse openAiAuditLogsIntegrationDataflowsResponse =
        (OpenAIAuditLogsIntegrationDataflowsResponse) o;
    return Objects.equals(
            this.openaiAuditLogs, openAiAuditLogsIntegrationDataflowsResponse.openaiAuditLogs)
        && Objects.equals(
            this.additionalProperties,
            openAiAuditLogsIntegrationDataflowsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(openaiAuditLogs, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIAuditLogsIntegrationDataflowsResponse {\n");
    sb.append("    openaiAuditLogs: ").append(toIndentedString(openaiAuditLogs)).append("\n");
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
