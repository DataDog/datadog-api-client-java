/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Attributes of a Jira account */
@JsonPropertyOrder({
  JiraAccountAttributes.JSON_PROPERTY_ATLASSIAN_OAUTH_ACCOUNT_ID,
  JiraAccountAttributes.JSON_PROPERTY_CLOUD_ID,
  JiraAccountAttributes.JSON_PROPERTY_CONSUMER_KEY,
  JiraAccountAttributes.JSON_PROPERTY_EXTERNAL_USER_ACCOUNT,
  JiraAccountAttributes.JSON_PROPERTY_INSTALLED_AT,
  JiraAccountAttributes.JSON_PROPERTY_INSTANCE_URL,
  JiraAccountAttributes.JSON_PROPERTY_LAST_WEBHOOK_TIMESTAMP,
  JiraAccountAttributes.JSON_PROPERTY_STATUS,
  JiraAccountAttributes.JSON_PROPERTY_STATUS_MESSAGE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class JiraAccountAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATLASSIAN_OAUTH_ACCOUNT_ID =
      "atlassian_oauth_account_id";
  private UUID atlassianOauthAccountId;

  public static final String JSON_PROPERTY_CLOUD_ID = "cloud_id";
  private UUID cloudId;

  public static final String JSON_PROPERTY_CONSUMER_KEY = "consumer_key";
  private String consumerKey;

  public static final String JSON_PROPERTY_EXTERNAL_USER_ACCOUNT = "external_user_account";
  private JiraAccountExternalUserAccount externalUserAccount;

  public static final String JSON_PROPERTY_INSTALLED_AT = "installed_at";
  private OffsetDateTime installedAt;

  public static final String JSON_PROPERTY_INSTANCE_URL = "instance_url";
  private String instanceUrl;

  public static final String JSON_PROPERTY_LAST_WEBHOOK_TIMESTAMP = "last_webhook_timestamp";
  private OffsetDateTime lastWebhookTimestamp;

  public static final String JSON_PROPERTY_STATUS = "status";
  private JiraAccountStatus status;

  public static final String JSON_PROPERTY_STATUS_MESSAGE = "status_message";
  private String statusMessage;

  public JiraAccountAttributes() {}

  @JsonCreator
  public JiraAccountAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONSUMER_KEY) String consumerKey,
      @JsonProperty(required = true, value = JSON_PROPERTY_INSTANCE_URL) String instanceUrl) {
    this.consumerKey = consumerKey;
    if (consumerKey != null) {}
    this.instanceUrl = instanceUrl;
  }

  public JiraAccountAttributes atlassianOauthAccountId(UUID atlassianOauthAccountId) {
    this.atlassianOauthAccountId = atlassianOauthAccountId;
    return this;
  }

  /**
   * The ID of the Atlassian OAuth 2.0 account linked to this Jira account. Only present for
   * accounts connected with OAuth 2.0.
   *
   * @return atlassianOauthAccountId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ATLASSIAN_OAUTH_ACCOUNT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getAtlassianOauthAccountId() {
    return atlassianOauthAccountId;
  }

  public void setAtlassianOauthAccountId(UUID atlassianOauthAccountId) {
    this.atlassianOauthAccountId = atlassianOauthAccountId;
  }

  public JiraAccountAttributes cloudId(UUID cloudId) {
    this.cloudId = cloudId;
    return this;
  }

  /**
   * The Atlassian cloud ID of the Jira site. Only present for accounts connected with OAuth 2.0.
   *
   * @return cloudId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CLOUD_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getCloudId() {
    return cloudId;
  }

  public void setCloudId(UUID cloudId) {
    this.cloudId = cloudId;
  }

  public JiraAccountAttributes consumerKey(String consumerKey) {
    this.consumerKey = consumerKey;
    if (consumerKey != null) {}
    return this;
  }

  /**
   * The consumer key for the Jira account. Null for accounts connected with OAuth 2.0.
   *
   * @return consumerKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONSUMER_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getConsumerKey() {
    return consumerKey;
  }

  public void setConsumerKey(String consumerKey) {
    this.consumerKey = consumerKey;
  }

  public JiraAccountAttributes externalUserAccount(
      JiraAccountExternalUserAccount externalUserAccount) {
    this.externalUserAccount = externalUserAccount;
    this.unparsed |= externalUserAccount.unparsed;
    return this;
  }

  /**
   * The Atlassian user that authorized the OAuth 2.0 connection. Only present for accounts
   * connected with OAuth 2.0.
   *
   * @return externalUserAccount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXTERNAL_USER_ACCOUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JiraAccountExternalUserAccount getExternalUserAccount() {
    return externalUserAccount;
  }

  public void setExternalUserAccount(JiraAccountExternalUserAccount externalUserAccount) {
    this.externalUserAccount = externalUserAccount;
    if (externalUserAccount != null) {
      this.unparsed |= externalUserAccount.unparsed;
    }
  }

  public JiraAccountAttributes installedAt(OffsetDateTime installedAt) {
    this.installedAt = installedAt;
    return this;
  }

  /**
   * Timestamp when the OAuth 2.0 connection was installed. Only present for accounts connected with
   * OAuth 2.0.
   *
   * @return installedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INSTALLED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getInstalledAt() {
    return installedAt;
  }

  public void setInstalledAt(OffsetDateTime installedAt) {
    this.installedAt = installedAt;
  }

  public JiraAccountAttributes instanceUrl(String instanceUrl) {
    this.instanceUrl = instanceUrl;
    return this;
  }

  /**
   * The URL of the Jira instance
   *
   * @return instanceUrl
   */
  @JsonProperty(JSON_PROPERTY_INSTANCE_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getInstanceUrl() {
    return instanceUrl;
  }

  public void setInstanceUrl(String instanceUrl) {
    this.instanceUrl = instanceUrl;
  }

  public JiraAccountAttributes lastWebhookTimestamp(OffsetDateTime lastWebhookTimestamp) {
    this.lastWebhookTimestamp = lastWebhookTimestamp;
    return this;
  }

  /**
   * Timestamp of the last webhook received
   *
   * @return lastWebhookTimestamp
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_WEBHOOK_TIMESTAMP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getLastWebhookTimestamp() {
    return lastWebhookTimestamp;
  }

  public void setLastWebhookTimestamp(OffsetDateTime lastWebhookTimestamp) {
    this.lastWebhookTimestamp = lastWebhookTimestamp;
  }

  public JiraAccountAttributes status(JiraAccountStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Status of the OAuth 2.0 connection for a Jira account. Only present for accounts connected with
   * OAuth 2.0.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JiraAccountStatus getStatus() {
    return status;
  }

  public void setStatus(JiraAccountStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public JiraAccountAttributes statusMessage(String statusMessage) {
    this.statusMessage = statusMessage;
    return this;
  }

  /**
   * Details about the status of the OAuth 2.0 connection, such as the reason for an error.
   *
   * @return statusMessage
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStatusMessage() {
    return statusMessage;
  }

  public void setStatusMessage(String statusMessage) {
    this.statusMessage = statusMessage;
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
   * @return JiraAccountAttributes
   */
  @JsonAnySetter
  public JiraAccountAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this JiraAccountAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    JiraAccountAttributes jiraAccountAttributes = (JiraAccountAttributes) o;
    return Objects.equals(
            this.atlassianOauthAccountId, jiraAccountAttributes.atlassianOauthAccountId)
        && Objects.equals(this.cloudId, jiraAccountAttributes.cloudId)
        && Objects.equals(this.consumerKey, jiraAccountAttributes.consumerKey)
        && Objects.equals(this.externalUserAccount, jiraAccountAttributes.externalUserAccount)
        && Objects.equals(this.installedAt, jiraAccountAttributes.installedAt)
        && Objects.equals(this.instanceUrl, jiraAccountAttributes.instanceUrl)
        && Objects.equals(this.lastWebhookTimestamp, jiraAccountAttributes.lastWebhookTimestamp)
        && Objects.equals(this.status, jiraAccountAttributes.status)
        && Objects.equals(this.statusMessage, jiraAccountAttributes.statusMessage)
        && Objects.equals(this.additionalProperties, jiraAccountAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        atlassianOauthAccountId,
        cloudId,
        consumerKey,
        externalUserAccount,
        installedAt,
        instanceUrl,
        lastWebhookTimestamp,
        status,
        statusMessage,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class JiraAccountAttributes {\n");
    sb.append("    atlassianOauthAccountId: ")
        .append(toIndentedString(atlassianOauthAccountId))
        .append("\n");
    sb.append("    cloudId: ").append(toIndentedString(cloudId)).append("\n");
    sb.append("    consumerKey: ").append(toIndentedString(consumerKey)).append("\n");
    sb.append("    externalUserAccount: ")
        .append(toIndentedString(externalUserAccount))
        .append("\n");
    sb.append("    installedAt: ").append(toIndentedString(installedAt)).append("\n");
    sb.append("    instanceUrl: ").append(toIndentedString(instanceUrl)).append("\n");
    sb.append("    lastWebhookTimestamp: ")
        .append(toIndentedString(lastWebhookTimestamp))
        .append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    statusMessage: ").append(toIndentedString(statusMessage)).append("\n");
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
