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

/** Replaces a Page title or description with the specified text. */
@JsonPropertyOrder({
  RoutingRuleReplaceTransformation.JSON_PROPERTY_FIELD,
  RoutingRuleReplaceTransformation.JSON_PROPERTY_STRING,
  RoutingRuleReplaceTransformation.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RoutingRuleReplaceTransformation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIELD = "field";
  private RoutingRuleTransformationField field;

  public static final String JSON_PROPERTY_STRING = "string";
  private String string;

  public static final String JSON_PROPERTY_TYPE = "type";
  private RoutingRuleReplaceTransformationType type = RoutingRuleReplaceTransformationType.REPLACE;

  public RoutingRuleReplaceTransformation() {}

  @JsonCreator
  public RoutingRuleReplaceTransformation(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD)
          RoutingRuleTransformationField field,
      @JsonProperty(required = true, value = JSON_PROPERTY_STRING) String string,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          RoutingRuleReplaceTransformationType type) {
    this.field = field;
    this.unparsed |= !field.isValid();
    this.string = string;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public RoutingRuleReplaceTransformation field(RoutingRuleTransformationField field) {
    this.field = field;
    this.unparsed |= !field.isValid();
    return this;
  }

  /**
   * The Page text field to transform.
   *
   * @return field
   */
  @JsonProperty(JSON_PROPERTY_FIELD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RoutingRuleTransformationField getField() {
    return field;
  }

  public void setField(RoutingRuleTransformationField field) {
    if (!field.isValid()) {
      this.unparsed = true;
    }
    this.field = field;
  }

  public RoutingRuleReplaceTransformation string(String string) {
    this.string = string;
    return this;
  }

  /**
   * The non-empty replacement text, up to 250 characters.
   *
   * @return string
   */
  @JsonProperty(JSON_PROPERTY_STRING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getString() {
    return string;
  }

  public void setString(String string) {
    this.string = string;
  }

  public RoutingRuleReplaceTransformation type(RoutingRuleReplaceTransformationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Indicates that the transformation replaces a Page text field.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RoutingRuleReplaceTransformationType getType() {
    return type;
  }

  public void setType(RoutingRuleReplaceTransformationType type) {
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
   * @return RoutingRuleReplaceTransformation
   */
  @JsonAnySetter
  public RoutingRuleReplaceTransformation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RoutingRuleReplaceTransformation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoutingRuleReplaceTransformation routingRuleReplaceTransformation =
        (RoutingRuleReplaceTransformation) o;
    return Objects.equals(this.field, routingRuleReplaceTransformation.field)
        && Objects.equals(this.string, routingRuleReplaceTransformation.string)
        && Objects.equals(this.type, routingRuleReplaceTransformation.type)
        && Objects.equals(
            this.additionalProperties, routingRuleReplaceTransformation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, string, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RoutingRuleReplaceTransformation {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    string: ").append(toIndentedString(string)).append("\n");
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
