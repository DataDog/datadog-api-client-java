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

/** Saved action attributes. Property names use camel case. */
@JsonPropertyOrder({
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_ACTION_DISPLAY_NAME,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_ACTION_FQN,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_CREATED_AT,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_DESCRIPTION,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_NAME,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_SNIPPET_DATA,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_UPDATED_AT,
  ActionPlatformSavedActionAttributes.JSON_PROPERTY_VISIBILITY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformSavedActionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTION_DISPLAY_NAME = "actionDisplayName";
  private String actionDisplayName;

  public static final String JSON_PROPERTY_ACTION_FQN = "actionFqn";
  private String actionFqn;

  public static final String JSON_PROPERTY_CREATED_AT = "createdAt";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SNIPPET_DATA = "snippetData";
  private ActionPlatformSavedActionSnippet snippetData;

  public static final String JSON_PROPERTY_UPDATED_AT = "updatedAt";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_VISIBILITY = "visibility";
  private ActionPlatformSavedActionAttributesVisibility visibility;

  public ActionPlatformSavedActionAttributes actionDisplayName(String actionDisplayName) {
    this.actionDisplayName = actionDisplayName;
    return this;
  }

  /**
   * Action display name.
   *
   * @return actionDisplayName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_DISPLAY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getActionDisplayName() {
    return actionDisplayName;
  }

  public void setActionDisplayName(String actionDisplayName) {
    this.actionDisplayName = actionDisplayName;
  }

  public ActionPlatformSavedActionAttributes actionFqn(String actionFqn) {
    this.actionFqn = actionFqn;
    return this;
  }

  /**
   * Fully qualified action name.
   *
   * @return actionFqn
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTION_FQN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getActionFqn() {
    return actionFqn;
  }

  public void setActionFqn(String actionFqn) {
    this.actionFqn = actionFqn;
  }

  public ActionPlatformSavedActionAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation time.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public ActionPlatformSavedActionAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Saved action description.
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

  public ActionPlatformSavedActionAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Saved action name.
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

  public ActionPlatformSavedActionAttributes snippetData(
      ActionPlatformSavedActionSnippet snippetData) {
    this.snippetData = snippetData;
    this.unparsed |= snippetData.unparsed;
    return this;
  }

  /**
   * Reusable action configuration.
   *
   * @return snippetData
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SNIPPET_DATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ActionPlatformSavedActionSnippet getSnippetData() {
    return snippetData;
  }

  public void setSnippetData(ActionPlatformSavedActionSnippet snippetData) {
    this.snippetData = snippetData;
    if (snippetData != null) {
      this.unparsed |= snippetData.unparsed;
    }
  }

  public ActionPlatformSavedActionAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * Last update time.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public ActionPlatformSavedActionAttributes visibility(
      ActionPlatformSavedActionAttributesVisibility visibility) {
    this.visibility = visibility;
    this.unparsed |= !visibility.isValid();
    return this;
  }

  /**
   * Saved action visibility.
   *
   * @return visibility
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VISIBILITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ActionPlatformSavedActionAttributesVisibility getVisibility() {
    return visibility;
  }

  public void setVisibility(ActionPlatformSavedActionAttributesVisibility visibility) {
    if (!visibility.isValid()) {
      this.unparsed = true;
    }
    this.visibility = visibility;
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
   * @return ActionPlatformSavedActionAttributes
   */
  @JsonAnySetter
  public ActionPlatformSavedActionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformSavedActionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformSavedActionAttributes actionPlatformSavedActionAttributes =
        (ActionPlatformSavedActionAttributes) o;
    return Objects.equals(
            this.actionDisplayName, actionPlatformSavedActionAttributes.actionDisplayName)
        && Objects.equals(this.actionFqn, actionPlatformSavedActionAttributes.actionFqn)
        && Objects.equals(this.createdAt, actionPlatformSavedActionAttributes.createdAt)
        && Objects.equals(this.description, actionPlatformSavedActionAttributes.description)
        && Objects.equals(this.name, actionPlatformSavedActionAttributes.name)
        && Objects.equals(this.snippetData, actionPlatformSavedActionAttributes.snippetData)
        && Objects.equals(this.updatedAt, actionPlatformSavedActionAttributes.updatedAt)
        && Objects.equals(this.visibility, actionPlatformSavedActionAttributes.visibility)
        && Objects.equals(
            this.additionalProperties, actionPlatformSavedActionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actionDisplayName,
        actionFqn,
        createdAt,
        description,
        name,
        snippetData,
        updatedAt,
        visibility,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformSavedActionAttributes {\n");
    sb.append("    actionDisplayName: ").append(toIndentedString(actionDisplayName)).append("\n");
    sb.append("    actionFqn: ").append(toIndentedString(actionFqn)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    snippetData: ").append(toIndentedString(snippetData)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    visibility: ").append(toIndentedString(visibility)).append("\n");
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
