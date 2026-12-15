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
 * Audit logs from the OpenAI API Platform, covering API key, project, service account, user,
 * invite, and login activity, along with role assignments, groups, SSO and SCIM, IP allowlist,
 * certificate, and rate limit changes. Use them to investigate administrative activity in <a
 * href="https://docs.datadoghq.com/logs/">Log Management</a> and build detections in <a
 * href="https://docs.datadoghq.com/security/cloud_siem/">Cloud SIEM</a>. Requires audit logging to
 * be enabled in the OpenAI organization. Without it, this dataflow collects no data. Events older
 * than 18 hours are not imported.
 */
@JsonPropertyOrder({OpenAIAuditLogsAuditLogsIntegrationDataflowRequest.JSON_PROPERTY_ENABLED})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OpenAIAuditLogsAuditLogsIntegrationDataflowRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private Boolean enabled;

  public OpenAIAuditLogsAuditLogsIntegrationDataflowRequest() {}

  @JsonCreator
  public OpenAIAuditLogsAuditLogsIntegrationDataflowRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENABLED) Boolean enabled) {
    this.enabled = enabled;
  }

  public OpenAIAuditLogsAuditLogsIntegrationDataflowRequest enabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether Datadog collects this data. Required on create. Set to <code>true</code> to collect
   * audit logs or <code>false</code> to stop collection.
   *
   * @return enabled
   */
  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getEnabled() {
    return enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = enabled;
  }

  /**
   * Return true if this OpenAIAuditLogsAuditLogsIntegrationDataflowRequest object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenAIAuditLogsAuditLogsIntegrationDataflowRequest
        openAiAuditLogsAuditLogsIntegrationDataflowRequest =
            (OpenAIAuditLogsAuditLogsIntegrationDataflowRequest) o;
    return Objects.equals(this.enabled, openAiAuditLogsAuditLogsIntegrationDataflowRequest.enabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OpenAIAuditLogsAuditLogsIntegrationDataflowRequest {\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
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
