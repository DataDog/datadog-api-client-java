/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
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

/** The definition of <code>ActionConnectionAttributes</code> object. */
@JsonPropertyOrder({
  ActionConnectionAttributes.JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER,
  ActionConnectionAttributes.JSON_PROPERTY_INTEGRATION,
  ActionConnectionAttributes.JSON_PROPERTY_NAME,
  ActionConnectionAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionConnectionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER = "external_secrets_manager";
  private JsonNullable<ActionConnectionAWSSecretsManager> externalSecretsManager =
      JsonNullable.<ActionConnectionAWSSecretsManager>undefined();

  public static final String JSON_PROPERTY_INTEGRATION = "integration";
  private ActionConnectionIntegration integration;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public ActionConnectionAttributes() {}

  @JsonCreator
  public ActionConnectionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_INTEGRATION)
          ActionConnectionIntegration integration,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.integration = integration;
    this.unparsed |= integration.unparsed;
    this.name = name;
  }

  public ActionConnectionAttributes externalSecretsManager(
      ActionConnectionAWSSecretsManager externalSecretsManager) {
    this.externalSecretsManager =
        JsonNullable.<ActionConnectionAWSSecretsManager>of(externalSecretsManager);
    return this;
  }

  /**
   * AWS Secrets Manager settings shared by the credential references on a <code>DATACENTER</code>
   * connection. These settings are required whenever a field uses an AWS Secrets Manager reference.
   *
   * @return externalSecretsManager
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public ActionConnectionAWSSecretsManager getExternalSecretsManager() {
    return externalSecretsManager.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<ActionConnectionAWSSecretsManager> getExternalSecretsManager_JsonNullable() {
    return externalSecretsManager;
  }

  @JsonProperty(JSON_PROPERTY_EXTERNAL_SECRETS_MANAGER)
  public void setExternalSecretsManager_JsonNullable(
      JsonNullable<ActionConnectionAWSSecretsManager> externalSecretsManager) {
    this.externalSecretsManager = externalSecretsManager;
  }

  public void setExternalSecretsManager(ActionConnectionAWSSecretsManager externalSecretsManager) {
    this.externalSecretsManager =
        JsonNullable.<ActionConnectionAWSSecretsManager>of(externalSecretsManager);
  }

  public ActionConnectionAttributes integration(ActionConnectionIntegration integration) {
    this.integration = integration;
    this.unparsed |= integration.unparsed;
    return this;
  }

  /**
   * The definition of <code>ActionConnectionIntegration</code> object.
   *
   * @return integration
   */
  @JsonProperty(JSON_PROPERTY_INTEGRATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ActionConnectionIntegration getIntegration() {
    return integration;
  }

  public void setIntegration(ActionConnectionIntegration integration) {
    this.integration = integration;
    if (integration != null) {
      this.unparsed |= integration.unparsed;
    }
  }

  public ActionConnectionAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the connection
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ActionConnectionAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public ActionConnectionAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags associated with the connection. Each tag must follow the <code>key:value</code> format.
   * The <code>default</code> tag key is reserved.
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
   * @return ActionConnectionAttributes
   */
  @JsonAnySetter
  public ActionConnectionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionConnectionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionConnectionAttributes actionConnectionAttributes = (ActionConnectionAttributes) o;
    return Objects.equals(
            this.externalSecretsManager, actionConnectionAttributes.externalSecretsManager)
        && Objects.equals(this.integration, actionConnectionAttributes.integration)
        && Objects.equals(this.name, actionConnectionAttributes.name)
        && Objects.equals(this.tags, actionConnectionAttributes.tags)
        && Objects.equals(
            this.additionalProperties, actionConnectionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(externalSecretsManager, integration, name, tags, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionConnectionAttributes {\n");
    sb.append("    externalSecretsManager: ")
        .append(toIndentedString(externalSecretsManager))
        .append("\n");
    sb.append("    integration: ").append(toIndentedString(integration)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
