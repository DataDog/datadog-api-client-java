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

/** Action bundle attributes. Property names use camel case. */
@JsonPropertyOrder({
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_ACTIONS,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_AZURE_SCOPE,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_DEPRECATED,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_DESCRIPTION,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_DOCUMENTATION_URL,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_ENVIRONMENTS,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_ICON_DATA,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_INTEGRATION,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_OBO_AUTH_REGISTRATION,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_SCHEMA_VERSION,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_TAGS,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_TITLE,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_TYPES,
  ActionPlatformCatalogBundleAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformCatalogBundleAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTIONS = "actions";
  private List<Map<String, Object>> actions = null;

  public static final String JSON_PROPERTY_AZURE_SCOPE = "azureScope";
  private String azureScope;

  public static final String JSON_PROPERTY_DEPRECATED = "deprecated";
  private String deprecated;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_DOCUMENTATION_URL = "documentationUrl";
  private String documentationUrl;

  public static final String JSON_PROPERTY_ENVIRONMENTS = "environments";
  private List<String> environments = null;

  public static final String JSON_PROPERTY_ICON_DATA = "iconData";
  private Map<String, Object> iconData = null;

  public static final String JSON_PROPERTY_INTEGRATION = "integration";
  private String integration;

  public static final String JSON_PROPERTY_OBO_AUTH_REGISTRATION = "oboAuthRegistration";
  private Map<String, Object> oboAuthRegistration = null;

  public static final String JSON_PROPERTY_SCHEMA_VERSION = "schemaVersion";
  private String schemaVersion;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TYPES = "types";
  private Map<String, Object> types = null;

  public static final String JSON_PROPERTY_VERSION = "version";
  private String version;

  public ActionPlatformCatalogBundleAttributes actions(List<Map<String, Object>> actions) {
    this.actions = actions;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes addActionsItem(Map<String, Object> actionsItem) {
    if (this.actions == null) {
      this.actions = new ArrayList<>();
    }
    this.actions.add(actionsItem);
    return this;
  }

  /**
   * Actions in this bundle.
   *
   * @return actions
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Map<String, Object>> getActions() {
    return actions;
  }

  public void setActions(List<Map<String, Object>> actions) {
    this.actions = actions;
  }

  public ActionPlatformCatalogBundleAttributes azureScope(String azureScope) {
    this.azureScope = azureScope;
    return this;
  }

  /**
   * Azure authorization scope.
   *
   * @return azureScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AZURE_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAzureScope() {
    return azureScope;
  }

  public void setAzureScope(String azureScope) {
    this.azureScope = azureScope;
  }

  public ActionPlatformCatalogBundleAttributes deprecated(String deprecated) {
    this.deprecated = deprecated;
    return this;
  }

  /**
   * Deprecation message.
   *
   * @return deprecated
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPRECATED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeprecated() {
    return deprecated;
  }

  public void setDeprecated(String deprecated) {
    this.deprecated = deprecated;
  }

  public ActionPlatformCatalogBundleAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Bundle description.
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

  public ActionPlatformCatalogBundleAttributes documentationUrl(String documentationUrl) {
    this.documentationUrl = documentationUrl;
    return this;
  }

  /**
   * Documentation URL.
   *
   * @return documentationUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DOCUMENTATION_URL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDocumentationUrl() {
    return documentationUrl;
  }

  public void setDocumentationUrl(String documentationUrl) {
    this.documentationUrl = documentationUrl;
  }

  public ActionPlatformCatalogBundleAttributes environments(List<String> environments) {
    this.environments = environments;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes addEnvironmentsItem(String environmentsItem) {
    if (this.environments == null) {
      this.environments = new ArrayList<>();
    }
    this.environments.add(environmentsItem);
    return this;
  }

  /**
   * Supported environments.
   *
   * @return environments
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENVIRONMENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getEnvironments() {
    return environments;
  }

  public void setEnvironments(List<String> environments) {
    this.environments = environments;
  }

  public ActionPlatformCatalogBundleAttributes iconData(Map<String, Object> iconData) {
    this.iconData = iconData;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes putIconDataItem(String key, Object iconDataItem) {
    if (this.iconData == null) {
      this.iconData = new HashMap<>();
    }
    this.iconData.put(key, iconDataItem);
    return this;
  }

  /**
   * Bundle icon data.
   *
   * @return iconData
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ICON_DATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getIconData() {
    return iconData;
  }

  public void setIconData(Map<String, Object> iconData) {
    this.iconData = iconData;
  }

  public ActionPlatformCatalogBundleAttributes integration(String integration) {
    this.integration = integration;
    return this;
  }

  /**
   * Integration enum name.
   *
   * @return integration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INTEGRATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getIntegration() {
    return integration;
  }

  public void setIntegration(String integration) {
    this.integration = integration;
  }

  public ActionPlatformCatalogBundleAttributes oboAuthRegistration(
      Map<String, Object> oboAuthRegistration) {
    this.oboAuthRegistration = oboAuthRegistration;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes putOboAuthRegistrationItem(
      String key, Object oboAuthRegistrationItem) {
    if (this.oboAuthRegistration == null) {
      this.oboAuthRegistration = new HashMap<>();
    }
    this.oboAuthRegistration.put(key, oboAuthRegistrationItem);
    return this;
  }

  /**
   * On-behalf-of authorization metadata.
   *
   * @return oboAuthRegistration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OBO_AUTH_REGISTRATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getOboAuthRegistration() {
    return oboAuthRegistration;
  }

  public void setOboAuthRegistration(Map<String, Object> oboAuthRegistration) {
    this.oboAuthRegistration = oboAuthRegistration;
  }

  public ActionPlatformCatalogBundleAttributes schemaVersion(String schemaVersion) {
    this.schemaVersion = schemaVersion;
    return this;
  }

  /**
   * Manifest schema version.
   *
   * @return schemaVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCHEMA_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSchemaVersion() {
    return schemaVersion;
  }

  public void setSchemaVersion(String schemaVersion) {
    this.schemaVersion = schemaVersion;
  }

  public ActionPlatformCatalogBundleAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Bundle tags.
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

  public ActionPlatformCatalogBundleAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Bundle title.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public ActionPlatformCatalogBundleAttributes types(Map<String, Object> types) {
    this.types = types;
    return this;
  }

  public ActionPlatformCatalogBundleAttributes putTypesItem(String key, Object typesItem) {
    if (this.types == null) {
      this.types = new HashMap<>();
    }
    this.types.put(key, typesItem);
    return this;
  }

  /**
   * Named JSON schema definitions.
   *
   * @return types
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getTypes() {
    return types;
  }

  public void setTypes(Map<String, Object> types) {
    this.types = types;
  }

  public ActionPlatformCatalogBundleAttributes version(String version) {
    this.version = version;
    return this;
  }

  /**
   * Bundle version.
   *
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getVersion() {
    return version;
  }

  public void setVersion(String version) {
    this.version = version;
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
   * @return ActionPlatformCatalogBundleAttributes
   */
  @JsonAnySetter
  public ActionPlatformCatalogBundleAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformCatalogBundleAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformCatalogBundleAttributes actionPlatformCatalogBundleAttributes =
        (ActionPlatformCatalogBundleAttributes) o;
    return Objects.equals(this.actions, actionPlatformCatalogBundleAttributes.actions)
        && Objects.equals(this.azureScope, actionPlatformCatalogBundleAttributes.azureScope)
        && Objects.equals(this.deprecated, actionPlatformCatalogBundleAttributes.deprecated)
        && Objects.equals(this.description, actionPlatformCatalogBundleAttributes.description)
        && Objects.equals(
            this.documentationUrl, actionPlatformCatalogBundleAttributes.documentationUrl)
        && Objects.equals(this.environments, actionPlatformCatalogBundleAttributes.environments)
        && Objects.equals(this.iconData, actionPlatformCatalogBundleAttributes.iconData)
        && Objects.equals(this.integration, actionPlatformCatalogBundleAttributes.integration)
        && Objects.equals(
            this.oboAuthRegistration, actionPlatformCatalogBundleAttributes.oboAuthRegistration)
        && Objects.equals(this.schemaVersion, actionPlatformCatalogBundleAttributes.schemaVersion)
        && Objects.equals(this.tags, actionPlatformCatalogBundleAttributes.tags)
        && Objects.equals(this.title, actionPlatformCatalogBundleAttributes.title)
        && Objects.equals(this.types, actionPlatformCatalogBundleAttributes.types)
        && Objects.equals(this.version, actionPlatformCatalogBundleAttributes.version)
        && Objects.equals(
            this.additionalProperties, actionPlatformCatalogBundleAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actions,
        azureScope,
        deprecated,
        description,
        documentationUrl,
        environments,
        iconData,
        integration,
        oboAuthRegistration,
        schemaVersion,
        tags,
        title,
        types,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformCatalogBundleAttributes {\n");
    sb.append("    actions: ").append(toIndentedString(actions)).append("\n");
    sb.append("    azureScope: ").append(toIndentedString(azureScope)).append("\n");
    sb.append("    deprecated: ").append(toIndentedString(deprecated)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    documentationUrl: ").append(toIndentedString(documentationUrl)).append("\n");
    sb.append("    environments: ").append(toIndentedString(environments)).append("\n");
    sb.append("    iconData: ").append(toIndentedString(iconData)).append("\n");
    sb.append("    integration: ").append(toIndentedString(integration)).append("\n");
    sb.append("    oboAuthRegistration: ")
        .append(toIndentedString(oboAuthRegistration))
        .append("\n");
    sb.append("    schemaVersion: ").append(toIndentedString(schemaVersion)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    types: ").append(toIndentedString(types)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
