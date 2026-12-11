/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Settings of the Data Observability dataflow. Only the fields provided are changed. */
@JsonPropertyOrder({
  DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
      .JSON_PROPERTY_DO_CRAWLERS_CRON,
  DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
      .JSON_PROPERTY_SYNC_SYSTEM_CATALOG
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DO_CRAWLERS_CRON = "do_crawlers_cron";
  private String doCrawlersCron;

  public static final String JSON_PROPERTY_SYNC_SYSTEM_CATALOG = "sync_system_catalog";
  private Boolean syncSystemCatalog;

  public DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
      doCrawlersCron(String doCrawlersCron) {
    this.doCrawlersCron = doCrawlersCron;
    return this;
  }

  /**
   * Cron expression setting how often Datadog connects to your Databricks warehouse to collect
   * metadata. Currently, only hourly (<code>0 * * * *</code>) and daily (<code>0 0 * * *</code>)
   * are supported. Defaults to hourly (<code>0 * * * *</code>).
   *
   * @return doCrawlersCron
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DO_CRAWLERS_CRON)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDoCrawlersCron() {
    return doCrawlersCron;
  }

  public void setDoCrawlersCron(String doCrawlersCron) {
    this.doCrawlersCron = doCrawlersCron;
  }

  public DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
      syncSystemCatalog(Boolean syncSystemCatalog) {
    this.syncSystemCatalog = syncSystemCatalog;
    return this;
  }

  /**
   * Whether metadata from the Databricks <code>system</code> catalog is included in Data
   * Observability alongside your data catalogs. Defaults to <code>false</code>.
   *
   * @return syncSystemCatalog
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SYNC_SYSTEM_CATALOG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getSyncSystemCatalog() {
    return syncSystemCatalog;
  }

  public void setSyncSystemCatalog(Boolean syncSystemCatalog) {
    this.syncSystemCatalog = syncSystemCatalog;
  }

  /**
   * Return true if this
   * DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest object is equal
   * to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
        databricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest =
            (DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest) o;
    return Objects.equals(
            this.doCrawlersCron,
            databricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
                .doCrawlersCron)
        && Objects.equals(
            this.syncSystemCatalog,
            databricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest
                .syncSystemCatalog);
  }

  @Override
  public int hashCode() {
    return Objects.hash(doCrawlersCron, syncSystemCatalog);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(
        "class DatabricksDataObservabilityQualityMonitoringIntegrationDataflowSettingsRequest {\n");
    sb.append("    doCrawlersCron: ").append(toIndentedString(doCrawlersCron)).append("\n");
    sb.append("    syncSystemCatalog: ").append(toIndentedString(syncSystemCatalog)).append("\n");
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
