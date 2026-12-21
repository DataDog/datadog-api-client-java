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
 * Archive Search settings for this Amazon S3 destination. The object and its fields are optional
 * and accept null. The API matches field names case-insensitively and can return the names as
 * submitted. Use the documented spelling with generated clients.
 */
@JsonPropertyOrder({
  ObservabilityPipelineAmazonS3DestinationArchiveSearch.JSON_PROPERTY_ACCESS_KEY_ID,
  ObservabilityPipelineAmazonS3DestinationArchiveSearch.JSON_PROPERTY_ACCOUNT_ID,
  ObservabilityPipelineAmazonS3DestinationArchiveSearch.JSON_PROPERTY_ENABLED,
  ObservabilityPipelineAmazonS3DestinationArchiveSearch.JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID,
  ObservabilityPipelineAmazonS3DestinationArchiveSearch.JSON_PROPERTY_ROLE_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ObservabilityPipelineAmazonS3DestinationArchiveSearch {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACCESS_KEY_ID = "access_key_id";
  private JsonNullable<String> accessKeyId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ACCOUNT_ID = "account_id";
  private JsonNullable<String> accountId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  private JsonNullable<Boolean> enabled = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_RECONCILED_ARCHIVE_RECORD_ID =
      "reconciledArchiveRecordId";
  private JsonNullable<String> reconciledArchiveRecordId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ROLE_NAME = "role_name";
  private JsonNullable<String> roleName = JsonNullable.<String>undefined();

  public ObservabilityPipelineAmazonS3DestinationArchiveSearch accessKeyId(String accessKeyId) {
    this.accessKeyId = JsonNullable.<String>of(accessKeyId);
    return this;
  }

  /**
   * The AWS access key ID for Archive Search.
   *
   * @return accessKeyId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getAccessKeyId() {
    return accessKeyId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCESS_KEY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAccessKeyId_JsonNullable() {
    return accessKeyId;
  }

  @JsonProperty(JSON_PROPERTY_ACCESS_KEY_ID)
  public void setAccessKeyId_JsonNullable(JsonNullable<String> accessKeyId) {
    this.accessKeyId = accessKeyId;
  }

  public void setAccessKeyId(String accessKeyId) {
    this.accessKeyId = JsonNullable.<String>of(accessKeyId);
  }

  public ObservabilityPipelineAmazonS3DestinationArchiveSearch accountId(String accountId) {
    this.accountId = JsonNullable.<String>of(accountId);
    return this;
  }

  /**
   * The AWS account ID for Archive Search.
   *
   * @return accountId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getAccountId() {
    return accountId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ACCOUNT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAccountId_JsonNullable() {
    return accountId;
  }

  @JsonProperty(JSON_PROPERTY_ACCOUNT_ID)
  public void setAccountId_JsonNullable(JsonNullable<String> accountId) {
    this.accountId = accountId;
  }

  public void setAccountId(String accountId) {
    this.accountId = JsonNullable.<String>of(accountId);
  }

  public ObservabilityPipelineAmazonS3DestinationArchiveSearch enabled(Boolean enabled) {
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

  public ObservabilityPipelineAmazonS3DestinationArchiveSearch reconciledArchiveRecordId(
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

  public ObservabilityPipelineAmazonS3DestinationArchiveSearch roleName(String roleName) {
    this.roleName = JsonNullable.<String>of(roleName);
    return this;
  }

  /**
   * The AWS IAM role name for Archive Search.
   *
   * @return roleName
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getRoleName() {
    return roleName.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_ROLE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRoleName_JsonNullable() {
    return roleName;
  }

  @JsonProperty(JSON_PROPERTY_ROLE_NAME)
  public void setRoleName_JsonNullable(JsonNullable<String> roleName) {
    this.roleName = roleName;
  }

  public void setRoleName(String roleName) {
    this.roleName = JsonNullable.<String>of(roleName);
  }

  /**
   * Return true if this ObservabilityPipelineAmazonS3DestinationArchiveSearch object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ObservabilityPipelineAmazonS3DestinationArchiveSearch
        observabilityPipelineAmazonS3DestinationArchiveSearch =
            (ObservabilityPipelineAmazonS3DestinationArchiveSearch) o;
    return Objects.equals(
            this.accessKeyId, observabilityPipelineAmazonS3DestinationArchiveSearch.accessKeyId)
        && Objects.equals(
            this.accountId, observabilityPipelineAmazonS3DestinationArchiveSearch.accountId)
        && Objects.equals(
            this.enabled, observabilityPipelineAmazonS3DestinationArchiveSearch.enabled)
        && Objects.equals(
            this.reconciledArchiveRecordId,
            observabilityPipelineAmazonS3DestinationArchiveSearch.reconciledArchiveRecordId)
        && Objects.equals(
            this.roleName, observabilityPipelineAmazonS3DestinationArchiveSearch.roleName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accessKeyId, accountId, enabled, reconciledArchiveRecordId, roleName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ObservabilityPipelineAmazonS3DestinationArchiveSearch {\n");
    sb.append("    accessKeyId: ").append(toIndentedString(accessKeyId)).append("\n");
    sb.append("    accountId: ").append(toIndentedString(accountId)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    reconciledArchiveRecordId: ")
        .append(toIndentedString(reconciledArchiveRecordId))
        .append("\n");
    sb.append("    roleName: ").append(toIndentedString(roleName)).append("\n");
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
