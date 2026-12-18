/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of a full API key. */
@JsonPropertyOrder({
  FullAPIKeyAttributes.JSON_PROPERTY_CATEGORY,
  FullAPIKeyAttributes.JSON_PROPERTY_CREATED_AT,
  FullAPIKeyAttributes.JSON_PROPERTY_DATE_LAST_USED,
  FullAPIKeyAttributes.JSON_PROPERTY_KEY,
  FullAPIKeyAttributes.JSON_PROPERTY_LAST4,
  FullAPIKeyAttributes.JSON_PROPERTY_MODIFIED_AT,
  FullAPIKeyAttributes.JSON_PROPERTY_NAME,
  FullAPIKeyAttributes.JSON_PROPERTY_PRIVATE_ACTION_RUNNER_ENROLL_ENABLED,
  FullAPIKeyAttributes.JSON_PROPERTY_REMOTE_CONFIG_READ_ENABLED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FullAPIKeyAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private String category;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DATE_LAST_USED = "date_last_used";
  private JsonNullable<OffsetDateTime> dateLastUsed = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_LAST4 = "last4";
  private String last4;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NAME = "name";
  private JsonNullable<String> name = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PRIVATE_ACTION_RUNNER_ENROLL_ENABLED =
      "private_action_runner_enroll_enabled";
  private Boolean privateActionRunnerEnrollEnabled;

  public static final String JSON_PROPERTY_REMOTE_CONFIG_READ_ENABLED =
      "remote_config_read_enabled";
  private Boolean remoteConfigReadEnabled;

  public FullAPIKeyAttributes category(String category) {
    this.category = category;
    return this;
  }

  /**
   * The category of the API key.
   *
   * @return category
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  /**
   * Creation date of the API key.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Date the API Key was last used
   *
   * @return dateLastUsed
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getDateLastUsed() {

    if (dateLastUsed == null) {
      dateLastUsed = JsonNullable.<OffsetDateTime>undefined();
    }
    return dateLastUsed.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_DATE_LAST_USED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getDateLastUsed_JsonNullable() {
    return dateLastUsed;
  }

  @JsonProperty(JSON_PROPERTY_DATE_LAST_USED)
  private void setDateLastUsed_JsonNullable(JsonNullable<OffsetDateTime> dateLastUsed) {
    this.dateLastUsed = dateLastUsed;
  }

  /**
   * The API key.
   *
   * @return key
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getKey() {
    return key;
  }

  /**
   * The last four characters of the API key.
   *
   * @return last4
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST4)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLast4() {
    return last4;
  }

  /**
   * Date the API key was last modified.
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public FullAPIKeyAttributes name(String name) {
    this.name = JsonNullable.<String>of(name);
    return this;
  }

  /**
   * Name of the API key.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getName() {
    return name.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getName_JsonNullable() {
    return name;
  }

  @JsonProperty(JSON_PROPERTY_NAME)
  public void setName_JsonNullable(JsonNullable<String> name) {
    this.name = name;
  }

  public void setName(String name) {
    this.name = JsonNullable.<String>of(name);
  }

  public FullAPIKeyAttributes privateActionRunnerEnrollEnabled(
      Boolean privateActionRunnerEnrollEnabled) {
    this.privateActionRunnerEnrollEnabled = privateActionRunnerEnrollEnabled;
    return this;
  }

  /**
   * Whether the API key can enroll a Private Action Runner.
   *
   * @return privateActionRunnerEnrollEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PRIVATE_ACTION_RUNNER_ENROLL_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getPrivateActionRunnerEnrollEnabled() {
    return privateActionRunnerEnrollEnabled;
  }

  public void setPrivateActionRunnerEnrollEnabled(Boolean privateActionRunnerEnrollEnabled) {
    this.privateActionRunnerEnrollEnabled = privateActionRunnerEnrollEnabled;
  }

  public FullAPIKeyAttributes remoteConfigReadEnabled(Boolean remoteConfigReadEnabled) {
    this.remoteConfigReadEnabled = remoteConfigReadEnabled;
    return this;
  }

  /**
   * The remote config read enabled status.
   *
   * @return remoteConfigReadEnabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REMOTE_CONFIG_READ_ENABLED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getRemoteConfigReadEnabled() {
    return remoteConfigReadEnabled;
  }

  public void setRemoteConfigReadEnabled(Boolean remoteConfigReadEnabled) {
    this.remoteConfigReadEnabled = remoteConfigReadEnabled;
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
   * @return FullAPIKeyAttributes
   */
  @JsonAnySetter
  public FullAPIKeyAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FullAPIKeyAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FullAPIKeyAttributes fullApiKeyAttributes = (FullAPIKeyAttributes) o;
    return Objects.equals(this.category, fullApiKeyAttributes.category)
        && Objects.equals(this.createdAt, fullApiKeyAttributes.createdAt)
        && Objects.equals(this.dateLastUsed, fullApiKeyAttributes.dateLastUsed)
        && Objects.equals(this.key, fullApiKeyAttributes.key)
        && Objects.equals(this.last4, fullApiKeyAttributes.last4)
        && Objects.equals(this.modifiedAt, fullApiKeyAttributes.modifiedAt)
        && Objects.equals(this.name, fullApiKeyAttributes.name)
        && Objects.equals(
            this.privateActionRunnerEnrollEnabled,
            fullApiKeyAttributes.privateActionRunnerEnrollEnabled)
        && Objects.equals(
            this.remoteConfigReadEnabled, fullApiKeyAttributes.remoteConfigReadEnabled)
        && Objects.equals(this.additionalProperties, fullApiKeyAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        createdAt,
        dateLastUsed,
        key,
        last4,
        modifiedAt,
        name,
        privateActionRunnerEnrollEnabled,
        remoteConfigReadEnabled,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FullAPIKeyAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    dateLastUsed: ").append(toIndentedString(dateLastUsed)).append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    last4: ").append(toIndentedString(last4)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    privateActionRunnerEnrollEnabled: ")
        .append(toIndentedString(privateActionRunnerEnrollEnabled))
        .append("\n");
    sb.append("    remoteConfigReadEnabled: ")
        .append(toIndentedString(remoteConfigReadEnabled))
        .append("\n");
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
