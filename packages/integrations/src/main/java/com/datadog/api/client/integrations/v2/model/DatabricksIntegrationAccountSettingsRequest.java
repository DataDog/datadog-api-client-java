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

/** Settings for creating the Databricks integration account. */
@JsonPropertyOrder({
  DatabricksIntegrationAccountSettingsRequest.JSON_PROPERTY_SYSTEM_TABLES_SQL_WAREHOUSE_ID,
  DatabricksIntegrationAccountSettingsRequest.JSON_PROPERTY_WORKSPACE_URL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DatabricksIntegrationAccountSettingsRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_SYSTEM_TABLES_SQL_WAREHOUSE_ID =
      "system_tables_sql_warehouse_id";
  private String systemTablesSqlWarehouseId;

  public static final String JSON_PROPERTY_WORKSPACE_URL = "workspace_url";
  private String workspaceUrl;

  public DatabricksIntegrationAccountSettingsRequest() {}

  @JsonCreator
  public DatabricksIntegrationAccountSettingsRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_WORKSPACE_URL) String workspaceUrl) {
    this.workspaceUrl = workspaceUrl;
  }

  public DatabricksIntegrationAccountSettingsRequest systemTablesSqlWarehouseId(
      String systemTablesSqlWarehouseId) {
    this.systemTablesSqlWarehouseId = systemTablesSqlWarehouseId;
    return this;
  }

  /**
   * ID of the SQL warehouse used to query the Databricks system tables. Find it at the end of the
   * HTTP Path under Warehouses &gt; Connection Details in the Databricks console. Required when the
   * cloud cost metrics or the Data Observability dataflow is enabled, or when <code>
   * serverless_jobs_enabled</code> is on; since serverless jobs are on unless explicitly disabled,
   * omitting this field otherwise causes the request to be rejected with a <code>422</code>
   * response.
   *
   * @return systemTablesSqlWarehouseId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SYSTEM_TABLES_SQL_WAREHOUSE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSystemTablesSqlWarehouseId() {
    return systemTablesSqlWarehouseId;
  }

  public void setSystemTablesSqlWarehouseId(String systemTablesSqlWarehouseId) {
    this.systemTablesSqlWarehouseId = systemTablesSqlWarehouseId;
  }

  public DatabricksIntegrationAccountSettingsRequest workspaceUrl(String workspaceUrl) {
    this.workspaceUrl = workspaceUrl;
    return this;
  }

  /**
   * URL of the Databricks workspace.
   *
   * @return workspaceUrl
   */
  @JsonProperty(JSON_PROPERTY_WORKSPACE_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getWorkspaceUrl() {
    return workspaceUrl;
  }

  public void setWorkspaceUrl(String workspaceUrl) {
    this.workspaceUrl = workspaceUrl;
  }

  /** Return true if this DatabricksIntegrationAccountSettingsRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DatabricksIntegrationAccountSettingsRequest databricksIntegrationAccountSettingsRequest =
        (DatabricksIntegrationAccountSettingsRequest) o;
    return Objects.equals(
            this.systemTablesSqlWarehouseId,
            databricksIntegrationAccountSettingsRequest.systemTablesSqlWarehouseId)
        && Objects.equals(
            this.workspaceUrl, databricksIntegrationAccountSettingsRequest.workspaceUrl);
  }

  @Override
  public int hashCode() {
    return Objects.hash(systemTablesSqlWarehouseId, workspaceUrl);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DatabricksIntegrationAccountSettingsRequest {\n");
    sb.append("    systemTablesSqlWarehouseId: ")
        .append(toIndentedString(systemTablesSqlWarehouseId))
        .append("\n");
    sb.append("    workspaceUrl: ").append(toIndentedString(workspaceUrl)).append("\n");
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
