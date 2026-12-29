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

/** Data for replacing a configuration policy. */
@JsonPropertyOrder({
  ConfigurationPolicyUpdateRequestData.JSON_PROPERTY_ATTRIBUTES,
  ConfigurationPolicyUpdateRequestData.JSON_PROPERTY_ID,
  ConfigurationPolicyUpdateRequestData.JSON_PROPERTY_RELATIONSHIPS,
  ConfigurationPolicyUpdateRequestData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyUpdateRequestData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private ConfigurationPolicyRequestAttributes attributes;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_RELATIONSHIPS = "relationships";
  private ConfigurationPolicyRequestRelationships relationships;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ConfigurationPolicyType type = ConfigurationPolicyType.CONFIGURATION_POLICIES;

  public ConfigurationPolicyUpdateRequestData() {}

  @JsonCreator
  public ConfigurationPolicyUpdateRequestData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          ConfigurationPolicyRequestAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) ConfigurationPolicyType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ConfigurationPolicyUpdateRequestData attributes(
      ConfigurationPolicyRequestAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Attributes for creating or replacing a configuration policy. Every attribute is required;
   * <code>false</code> and <code>0</code> are valid values.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyRequestAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(ConfigurationPolicyRequestAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public ConfigurationPolicyUpdateRequestData id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The configuration policy's unique identifier. When set, it must match <code>policy_id</code> in
   * the path.
   *
   * @return id
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ConfigurationPolicyUpdateRequestData relationships(
      ConfigurationPolicyRequestRelationships relationships) {
    this.relationships = relationships;
    this.unparsed |= relationships.unparsed;
    return this;
  }

  /**
   * Teams the configuration policy applies to. When omitted or empty, the policy applies to every
   * team with routing rules.
   *
   * @return relationships
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RELATIONSHIPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ConfigurationPolicyRequestRelationships getRelationships() {
    return relationships;
  }

  public void setRelationships(ConfigurationPolicyRequestRelationships relationships) {
    this.relationships = relationships;
    if (relationships != null) {
      this.unparsed |= relationships.unparsed;
    }
  }

  public ConfigurationPolicyUpdateRequestData type(ConfigurationPolicyType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Indicates that the resource is of type <code>configuration_policies</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConfigurationPolicyType getType() {
    return type;
  }

  public void setType(ConfigurationPolicyType type) {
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
   * @return ConfigurationPolicyUpdateRequestData
   */
  @JsonAnySetter
  public ConfigurationPolicyUpdateRequestData putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ConfigurationPolicyUpdateRequestData object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyUpdateRequestData configurationPolicyUpdateRequestData =
        (ConfigurationPolicyUpdateRequestData) o;
    return Objects.equals(this.attributes, configurationPolicyUpdateRequestData.attributes)
        && Objects.equals(this.id, configurationPolicyUpdateRequestData.id)
        && Objects.equals(this.relationships, configurationPolicyUpdateRequestData.relationships)
        && Objects.equals(this.type, configurationPolicyUpdateRequestData.type)
        && Objects.equals(
            this.additionalProperties, configurationPolicyUpdateRequestData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, id, relationships, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyUpdateRequestData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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
