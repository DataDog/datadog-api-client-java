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
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Archive Search settings for this Google Cloud Storage destination. The object and its fields are
 * optional and accept null. The API matches field names case-insensitively and can return the names
 * as submitted. Use the documented spelling with generated clients.
 */
@JsonPropertyOrder({
  ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch.JSON_PROPERTY_CLIENT_EMAIL,
  ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch.JSON_PROPERTY_ENABLED,
  ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch.JSON_PROPERTY_PROJECT_ID,
  ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch
      .JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CLIENT_EMAIL = "client_email";
  private JsonNullable<String> clientEmail = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private JsonNullable<Boolean> enabled = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_PROJECT_ID = "project_id";
  private JsonNullable<String> projectId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID =
      "reconciledArchiveRecordId";
  private JsonNullable<String> reconciledArchiveRecordId = JsonNullable.<String>undefined();

  public ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch clientEmail(
      String clientEmail) {
    this.clientEmail = JsonNullable.<String>of(clientEmail);
    return this;
  }

  /**
   * The Google Cloud service account email for Archive Search.
   *
   * @return clientEmail
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getClientEmail() {
    return clientEmail.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLIENT_EMAIL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getClientEmail_JsonNullable() {
    return clientEmail;
  }

  @JsonProperty(JSON_PROPERTY_CLIENT_EMAIL)
  public void setClientEmail_JsonNullable(JsonNullable<String> clientEmail) {
    this.clientEmail = clientEmail;
  }

  public void setClientEmail(String clientEmail) {
    this.clientEmail = JsonNullable.<String>of(clientEmail);
  }

  public ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch enabled(Boolean enabled) {
    this.enabled = JsonNullable.<Boolean>of(enabled);
    return this;
  }

  /**
   * Whether Archive Search is enabled for this destination.
   *
   * @return enabled
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Boolean getEnabled() {
    return enabled.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getEnabled_JsonNullable() {
    return enabled;
  }

  @JsonProperty(JSON_PROPERTY_ENABLED)
  public void setEnabled_JsonNullable(JsonNullable<Boolean> enabled) {
    this.enabled = enabled;
  }

  public void setEnabled(Boolean enabled) {
    this.enabled = JsonNullable.<Boolean>of(enabled);
  }

  public ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch projectId(
      String projectId) {
    this.projectId = JsonNullable.<String>of(projectId);
    return this;
  }

  /**
   * The Google Cloud project ID for Archive Search.
   *
   * @return projectId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getProjectId() {
    return projectId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PROJECT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getProjectId_JsonNullable() {
    return projectId;
  }

  @JsonProperty(JSON_PROPERTY_PROJECT_ID)
  public void setProjectId_JsonNullable(JsonNullable<String> projectId) {
    this.projectId = projectId;
  }

  public void setProjectId(String projectId) {
    this.projectId = JsonNullable.<String>of(projectId);
  }

  public ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch reconciledArchiveRecordId(
      String reconciledArchiveRecordId) {
    this.reconciledArchiveRecordId = JsonNullable.<String>of(reconciledArchiveRecordId);
    return this;
  }

  /**
   * The Datadog archive record ID for this destination.
   *
   * @return reconciledArchiveRecordId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getReconciledArchiveRecordId() {
    return reconciledArchiveRecordId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getReconciledArchiveRecordId_JsonNullable() {
    return reconciledArchiveRecordId;
  }

  @JsonProperty(JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID)
  public void setReconciledArchiveRecordId_JsonNullable(
      JsonNullable<String> reconciledArchiveRecordId) {
    this.reconciledArchiveRecordId = reconciledArchiveRecordId;
  }

  public void setReconciledArchiveRecordId(String reconciledArchiveRecordId) {
    this.reconciledArchiveRecordId = JsonNullable.<String>of(reconciledArchiveRecordId);
  }

  /**
   * Return true if this ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch object is
   * equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch
        observabilityPipelineGoogleCloudStorageDestinationArchiveSearch =
            (ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch) o;
    return Objects.equals(
            this.clientEmail,
            observabilityPipelineGoogleCloudStorageDestinationArchiveSearch.clientEmail)
        && Objects.equals(
            this.enabled, observabilityPipelineGoogleCloudStorageDestinationArchiveSearch.enabled)
        && Objects.equals(
            this.projectId,
            observabilityPipelineGoogleCloudStorageDestinationArchiveSearch.projectId)
        && Objects.equals(
            this.reconciledArchiveRecordId,
            observabilityPipelineGoogleCloudStorageDestinationArchiveSearch
                .reconciledArchiveRecordId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(clientEmail, enabled, projectId, reconciledArchiveRecordId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch {\n");
    sb.append("    clientEmail: ").append(toIndentedString(clientEmail)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    projectId: ").append(toIndentedString(projectId)).append("\n");
    sb.append("    reconciledArchiveRecordId: ")
        .append(toIndentedString(reconciledArchiveRecordId))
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
