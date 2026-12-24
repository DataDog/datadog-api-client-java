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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Action connection attributes. */
@JsonPropertyOrder({
  ActionPlatformConnectionAttributes.JSON_PROPERTY_ACTING_USER_CAN_RESOLVE,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_CREATED_AT,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_DESCRIPTION,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_ENVIRONMENT,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_INTEGRATION,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_IS_FAVORITE,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_LAST_UPDATED,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_NAME,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_RUNNER_ID,
  ActionPlatformConnectionAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformConnectionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTING_USER_CAN_RESOLVE = "acting_user_can_resolve";
  private Boolean actingUserCanResolve;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private String createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_ENVIRONMENT = "environment";
  private String environment;

  public static final String JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER = "external_secrets_manager";
  private JsonNullable<Map<String, Object>> externalSecretsManager =
      JsonNullable.<Map<String, Object>>undefined();

  public static final String JSON_PROPERTY_INTEGRATION = "integration";
  private Map<String, Object> integration = null;

  public static final String JSON_PROPERTY_IS_FAVORITE = "is_favorite";
  private Boolean isFavorite;

  public static final String JSON_PROPERTY_LAST_UPDATED = "last_updated";
  private String lastUpdated;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_RUNNER_ID = "runner_id";
  private JsonNullable<String> runnerId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public ActionPlatformConnectionAttributes actingUserCanResolve(Boolean actingUserCanResolve) {
    this.actingUserCanResolve = actingUserCanResolve;
    return this;
  }

  /**
   * Whether the caller may resolve credentials.
   *
   * @return actingUserCanResolve
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTING_USER_CAN_RESOLVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getActingUserCanResolve() {
    return actingUserCanResolve;
  }

  public void setActingUserCanResolve(Boolean actingUserCanResolve) {
    this.actingUserCanResolve = actingUserCanResolve;
  }

  public ActionPlatformConnectionAttributes createdAt(String createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation timestamp.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }

  public ActionPlatformConnectionAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Connection description.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public ActionPlatformConnectionAttributes environment(String environment) {
    this.environment = environment;
    return this;
  }

  /**
   * Connection environment.
   *
   * @return environment
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENVIRONMENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEnvironment() {
    return environment;
  }

  public void setEnvironment(String environment) {
    this.environment = environment;
  }

  public ActionPlatformConnectionAttributes externalSecretsManager(
      Map<String, Object> externalSecretsManager) {
    this.externalSecretsManager = JsonNullable.<Map<String, Object>>of(externalSecretsManager);
    return this;
  }

  public ActionPlatformConnectionAttributes putExternalSecretsManagerItem(
      String key, Object externalSecretsManagerItem) {
    if (this.externalSecretsManager == null || !this.externalSecretsManager.isPresent()) {
      this.externalSecretsManager = JsonNullable.<Map<String, Object>>of(new HashMap<>());
    }
    try {
      this.externalSecretsManager.get().put(key, externalSecretsManagerItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * External secrets manager configuration.
   *
   * @return externalSecretsManager
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Map<String, Object> getExternalSecretsManager() {
    return externalSecretsManager.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Map<String, Object>> getExternalSecretsManager_JsonNullable() {
    return externalSecretsManager;
  }

  @JsonProperty(JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER)
  public void setExternalSecretsManager_JsonNullable(
      JsonNullable<Map<String, Object>> externalSecretsManager) {
    this.externalSecretsManager = externalSecretsManager;
  }

  public void setExternalSecretsManager(Map<String, Object> externalSecretsManager) {
    this.externalSecretsManager = JsonNullable.<Map<String, Object>>of(externalSecretsManager);
  }

  public ActionPlatformConnectionAttributes integration(Map<String, Object> integration) {
    this.integration = integration;
    return this;
  }

  public ActionPlatformConnectionAttributes putIntegrationItem(String key, Object integrationItem) {
    if (this.integration == null) {
      this.integration = new HashMap<>();
    }
    this.integration.put(key, integrationItem);
    return this;
  }

  /**
   * Integration-specific connection configuration.
   *
   * @return integration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INTEGRATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getIntegration() {
    return integration;
  }

  public void setIntegration(Map<String, Object> integration) {
    this.integration = integration;
  }

  public ActionPlatformConnectionAttributes isFavorite(Boolean isFavorite) {
    this.isFavorite = isFavorite;
    return this;
  }

  /**
   * Whether the connection is a favorite.
   *
   * @return isFavorite
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IS_FAVORITE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIsFavorite() {
    return isFavorite;
  }

  public void setIsFavorite(Boolean isFavorite) {
    this.isFavorite = isFavorite;
  }

  public ActionPlatformConnectionAttributes lastUpdated(String lastUpdated) {
    this.lastUpdated = lastUpdated;
    return this;
  }

  /**
   * Last update timestamp.
   *
   * @return lastUpdated
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_UPDATED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLastUpdated() {
    return lastUpdated;
  }

  public void setLastUpdated(String lastUpdated) {
    this.lastUpdated = lastUpdated;
  }

  public ActionPlatformConnectionAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Connection name.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ActionPlatformConnectionAttributes runnerId(String runnerId) {
    this.runnerId = JsonNullable.<String>of(runnerId);
    return this;
  }

  /**
   * Runner identifier.
   *
   * @return runnerId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getRunnerId() {
    return runnerId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_RUNNER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRunnerId_JsonNullable() {
    return runnerId;
  }

  @JsonProperty(JSON_PROPERTY_RUNNER_ID)
  public void setRunnerId_JsonNullable(JsonNullable<String> runnerId) {
    this.runnerId = runnerId;
  }

  public void setRunnerId(String runnerId) {
    this.runnerId = JsonNullable.<String>of(runnerId);
  }

  public ActionPlatformConnectionAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public ActionPlatformConnectionAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Connection tags.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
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
   * @return ActionPlatformConnectionAttributes
   */
  @JsonAnySetter
  public ActionPlatformConnectionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformConnectionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformConnectionAttributes actionPlatformConnectionAttributes =
        (ActionPlatformConnectionAttributes) o;
    return Objects.equals(
            this.actingUserCanResolve, actionPlatformConnectionAttributes.actingUserCanResolve)
        && Objects.equals(this.createdAt, actionPlatformConnectionAttributes.createdAt)
        && Objects.equals(this.description, actionPlatformConnectionAttributes.description)
        && Objects.equals(this.environment, actionPlatformConnectionAttributes.environment)
        && Objects.equals(
            this.externalSecretsManager, actionPlatformConnectionAttributes.externalSecretsManager)
        && Objects.equals(this.integration, actionPlatformConnectionAttributes.integration)
        && Objects.equals(this.isFavorite, actionPlatformConnectionAttributes.isFavorite)
        && Objects.equals(this.lastUpdated, actionPlatformConnectionAttributes.lastUpdated)
        && Objects.equals(this.name, actionPlatformConnectionAttributes.name)
        && Objects.equals(this.runnerId, actionPlatformConnectionAttributes.runnerId)
        && Objects.equals(this.tags, actionPlatformConnectionAttributes.tags)
        && Objects.equals(
            this.additionalProperties, actionPlatformConnectionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actingUserCanResolve,
        createdAt,
        description,
        environment,
        externalSecretsManager,
        integration,
        isFavorite,
        lastUpdated,
        name,
        runnerId,
        tags,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformConnectionAttributes {\n");
    sb.append("    actingUserCanResolve: ")
        .append(toIndentedString(actingUserCanResolve))
        .append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    environment: ").append(toIndentedString(environment)).append("\n");
    sb.append("    externalSecretsManager: ")
        .append(toIndentedString(externalSecretsManager))
        .append("\n");
    sb.append("    integration: ").append(toIndentedString(integration)).append("\n");
    sb.append("    isFavorite: ").append(toIndentedString(isFavorite)).append("\n");
    sb.append("    lastUpdated: ").append(toIndentedString(lastUpdated)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    runnerId: ").append(toIndentedString(runnerId)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
