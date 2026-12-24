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

/** Action bundle resource. */
@JsonPropertyOrder({
  ActionPlatformCatalogBundle.JSON_PROPERTY_ATTRIBUTES,
  ActionPlatformCatalogBundle.JSON_PROPERTY_ID,
  ActionPlatformCatalogBundle.JSON_PROPERTY_META,
  ActionPlatformCatalogBundle.JSON_PROPERTY_RELATIONSHIPS,
  ActionPlatformCatalogBundle.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformCatalogBundle {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private ActionPlatformCatalogBundleAttributes attributes;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_META = "meta";
  private Map<String, Object> meta = null;

  public static final String JSON_PROPERTY_RELATIONSHIPS = "relationships";
  private Map<String, Object> relationships = null;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ActionPlatformCatalogBundleType type;

  public ActionPlatformCatalogBundle() {}

  @JsonCreator
  public ActionPlatformCatalogBundle(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          ActionPlatformCatalogBundleAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ActionPlatformCatalogBundleType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.id = id;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ActionPlatformCatalogBundle attributes(ActionPlatformCatalogBundleAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Action bundle attributes. Property names use camel case.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ActionPlatformCatalogBundleAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(ActionPlatformCatalogBundleAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public ActionPlatformCatalogBundle id(String id) {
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

  public ActionPlatformCatalogBundle meta(Map<String, Object> meta) {
    this.meta = meta;
    return this;
  }

  public ActionPlatformCatalogBundle putMetaItem(String key, Object metaItem) {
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

  public ActionPlatformCatalogBundle relationships(Map<String, Object> relationships) {
    this.relationships = relationships;
    return this;
  }

  public ActionPlatformCatalogBundle putRelationshipsItem(String key, Object relationshipsItem) {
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

  public ActionPlatformCatalogBundle type(ActionPlatformCatalogBundleType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Bundle resource type returned by the catalog API.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ActionPlatformCatalogBundleType getType() {
    return type;
  }

  public void setType(ActionPlatformCatalogBundleType type) {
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
   * @return ActionPlatformCatalogBundle
   */
  @JsonAnySetter
  public ActionPlatformCatalogBundle putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformCatalogBundle object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformCatalogBundle actionPlatformCatalogBundle = (ActionPlatformCatalogBundle) o;
    return Objects.equals(this.attributes, actionPlatformCatalogBundle.attributes)
        && Objects.equals(this.id, actionPlatformCatalogBundle.id)
        && Objects.equals(this.meta, actionPlatformCatalogBundle.meta)
        && Objects.equals(this.relationships, actionPlatformCatalogBundle.relationships)
        && Objects.equals(this.type, actionPlatformCatalogBundle.type)
        && Objects.equals(
            this.additionalProperties, actionPlatformCatalogBundle.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, id, meta, relationships, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformCatalogBundle {\n");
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
