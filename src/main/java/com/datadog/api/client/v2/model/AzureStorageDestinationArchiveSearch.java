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
 * Archive Search settings for this Azure Blob Storage destination. The object and its fields are
 * optional and accept null. The API matches field names case-insensitively and can return the names
 * as submitted. Use the documented spelling with generated clients.
 */
@JsonPropertyOrder({
  AzureStorageDestinationArchiveSearch.JSON_PROPERTY_CLIENT_ID,
  AzureStorageDestinationArchiveSearch.JSON_PROPERTY_ENABLED,
  AzureStorageDestinationArchiveSearch.JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID,
  AzureStorageDestinationArchiveSearch.JSON_PROPERTY_STORAGE_ACCOUNT,
  AzureStorageDestinationArchiveSearch.JSON_PROPERTY_TENANT_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AzureStorageDestinationArchiveSearch {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CLIENT_ID = "client_id";
  private JsonNullable<String> clientId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private JsonNullable<Boolean> enabled = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID =
      "reconciledArchiveRecordId";
  private JsonNullable<String> reconciledArchiveRecordId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_STORAGE_ACCOUNT = "storage_account";
  private JsonNullable<String> storageAccount = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TENANT_ID = "tenant_id";
  private JsonNullable<String> tenantId = JsonNullable.<String>undefined();

  public AzureStorageDestinationArchiveSearch clientId(String clientId) {
    this.clientId = JsonNullable.<String>of(clientId);
    return this;
  }

  /**
   * The Microsoft Entra application client ID for Archive Search.
   *
   * @return clientId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getClientId() {
    return clientId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CLIENT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getClientId_JsonNullable() {
    return clientId;
  }

  @JsonProperty(JSON_PROPERTY_CLIENT_ID)
  public void setClientId_JsonNullable(JsonNullable<String> clientId) {
    this.clientId = clientId;
  }

  public void setClientId(String clientId) {
    this.clientId = JsonNullable.<String>of(clientId);
  }

  public AzureStorageDestinationArchiveSearch enabled(Boolean enabled) {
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

  public AzureStorageDestinationArchiveSearch reconciledArchiveRecordId(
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

  public AzureStorageDestinationArchiveSearch storageAccount(String storageAccount) {
    this.storageAccount = JsonNullable.<String>of(storageAccount);
    return this;
  }

  /**
   * The Azure storage account name for Archive Search.
   *
   * @return storageAccount
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getStorageAccount() {
    return storageAccount.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_STORAGE_ACCOUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getStorageAccount_JsonNullable() {
    return storageAccount;
  }

  @JsonProperty(JSON_PROPERTY_STORAGE_ACCOUNT)
  public void setStorageAccount_JsonNullable(JsonNullable<String> storageAccount) {
    this.storageAccount = storageAccount;
  }

  public void setStorageAccount(String storageAccount) {
    this.storageAccount = JsonNullable.<String>of(storageAccount);
  }

  public AzureStorageDestinationArchiveSearch tenantId(String tenantId) {
    this.tenantId = JsonNullable.<String>of(tenantId);
    return this;
  }

  /**
   * The Microsoft Entra tenant ID for Archive Search.
   *
   * @return tenantId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getTenantId() {
    return tenantId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TENANT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTenantId_JsonNullable() {
    return tenantId;
  }

  @JsonProperty(JSON_PROPERTY_TENANT_ID)
  public void setTenantId_JsonNullable(JsonNullable<String> tenantId) {
    this.tenantId = tenantId;
  }

  public void setTenantId(String tenantId) {
    this.tenantId = JsonNullable.<String>of(tenantId);
  }

  /** Return true if this AzureStorageDestinationArchiveSearch object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AzureStorageDestinationArchiveSearch azureStorageDestinationArchiveSearch =
        (AzureStorageDestinationArchiveSearch) o;
    return Objects.equals(this.clientId, azureStorageDestinationArchiveSearch.clientId)
        && Objects.equals(this.enabled, azureStorageDestinationArchiveSearch.enabled)
        && Objects.equals(
            this.reconciledArchiveRecordId,
            azureStorageDestinationArchiveSearch.reconciledArchiveRecordId)
        && Objects.equals(this.storageAccount, azureStorageDestinationArchiveSearch.storageAccount)
        && Objects.equals(this.tenantId, azureStorageDestinationArchiveSearch.tenantId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(clientId, enabled, reconciledArchiveRecordId, storageAccount, tenantId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AzureStorageDestinationArchiveSearch {\n");
    sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    reconciledArchiveRecordId: ")
        .append(toIndentedString(reconciledArchiveRecordId))
        .append("\n");
    sb.append("    storageAccount: ").append(toIndentedString(storageAccount)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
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
