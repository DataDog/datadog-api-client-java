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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Saved action resource. */
@JsonPropertyOrder({
  ActionPlatformSavedAction.JSON_PROPERTY_ATTRIBUTES,
  ActionPlatformSavedAction.JSON_PROPERTY_ID,
  ActionPlatformSavedAction.JSON_PROPERTY_META,
  ActionPlatformSavedAction.JSON_PROPERTY_RELATIONSHIPS,
  ActionPlatformSavedAction.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformSavedAction {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private ActionPlatformSavedActionAttributes attributes;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_META = "meta";
  private Map<String, Object> meta = null;

  public static final String JSON_PROPERTY_RELATIONSHIPS = "relationships";
  private Map<String, Object> relationships = null;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ActionPlatformSavedActionType type;

  public ActionPlatformSavedAction() {}

  @JsonCreator
  public ActionPlatformSavedAction(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          ActionPlatformSavedActionAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ActionPlatformSavedActionType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.id = id;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ActionPlatformSavedAction attributes(ActionPlatformSavedActionAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Saved action attributes. Property names use camel case.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ActionPlatformSavedActionAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(ActionPlatformSavedActionAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public ActionPlatformSavedAction id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Resource identifier.
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ActionPlatformSavedAction meta(Map<String, Object> meta) {
    this.meta = meta;
    return this;
  }

  public ActionPlatformSavedAction putMetaItem(String key, Object metaItem) {
    if (this.meta == null) {
      this.meta = new HashMap<>();
    }
    this.meta.put(key, metaItem);
    return this;
  }

  /**
   * Resource metadata.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getMeta() {
    return meta;
  }

  public void setMeta(Map<String, Object> meta) {
    this.meta = meta;
  }

  public ActionPlatformSavedAction relationships(Map<String, Object> relationships) {
    this.relationships = relationships;
    return this;
  }

  public ActionPlatformSavedAction putRelationshipsItem(String key, Object relationshipsItem) {
    if (this.relationships == null) {
      this.relationships = new HashMap<>();
    }
    this.relationships.put(key, relationshipsItem);
    return this;
  }

  /**
   * Related resource identifiers.
   *
   * @return relationships
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RELATIONSHIPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getRelationships() {
    return relationships;
  }

  public void setRelationships(Map<String, Object> relationships) {
    this.relationships = relationships;
  }

  public ActionPlatformSavedAction type(ActionPlatformSavedActionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Resource type.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ActionPlatformSavedActionType getType() {
    return type;
  }

  public void setType(ActionPlatformSavedActionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return ActionPlatformSavedAction
   */
  @JsonAnySetter
  public ActionPlatformSavedAction putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformSavedAction object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformSavedAction actionPlatformSavedAction = (ActionPlatformSavedAction) o;
    return Objects.equals(this.attributes, actionPlatformSavedAction.attributes)
        && Objects.equals(this.id, actionPlatformSavedAction.id)
        && Objects.equals(this.meta, actionPlatformSavedAction.meta)
        && Objects.equals(this.relationships, actionPlatformSavedAction.relationships)
        && Objects.equals(this.type, actionPlatformSavedAction.type)
        && Objects.equals(
            this.additionalProperties, actionPlatformSavedAction.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, id, meta, relationships, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformSavedAction {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    meta: ").append(toIndentedString(meta)).append("\n");
    sb.append("    relationships: ").append(toIndentedString(relationships)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
