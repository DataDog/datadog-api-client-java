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

/** Appends text to a Page title or description. */
@JsonPropertyOrder({
  RoutingRuleAppendTransformation.JSON_PROPERTY_FIELD,
  RoutingRuleAppendTransformation.JSON_PROPERTY_STRING,
  RoutingRuleAppendTransformation.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RoutingRuleAppendTransformation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIELD = "field";
  private RoutingRuleTransformationField field;

  public static final String JSON_PROPERTY_STRING = "string";
  private String string;

  public static final String JSON_PROPERTY_TYPE = "type";
  private RoutingRuleAppendTransformationType type = RoutingRuleAppendTransformationType.APPEND;

  public RoutingRuleAppendTransformation() {}

  @JsonCreator
  public RoutingRuleAppendTransformation(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD)
          RoutingRuleTransformationField field,
      @JsonProperty(required = true, value = JSON_PROPERTY_STRING) String string,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          RoutingRuleAppendTransformationType type) {
    this.field = field;
    this.unparsed |= !field.isValid();
    this.string = string;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public RoutingRuleAppendTransformation field(RoutingRuleTransformationField field) {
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

  public RoutingRuleAppendTransformation string(String string) {
    this.string = string;
    return this;
  }

  /**
   * The non-empty text to append, up to 250 characters.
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

  public RoutingRuleAppendTransformation type(RoutingRuleAppendTransformationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Indicates that the transformation appends text to a Page field.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RoutingRuleAppendTransformationType getType() {
    return type;
  }

  public void setType(RoutingRuleAppendTransformationType type) {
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
   * @return RoutingRuleAppendTransformation
   */
  @JsonAnySetter
  public RoutingRuleAppendTransformation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RoutingRuleAppendTransformation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoutingRuleAppendTransformation routingRuleAppendTransformation =
        (RoutingRuleAppendTransformation) o;
    return Objects.equals(this.field, routingRuleAppendTransformation.field)
        && Objects.equals(this.string, routingRuleAppendTransformation.string)
        && Objects.equals(this.type, routingRuleAppendTransformation.type)
        && Objects.equals(
            this.additionalProperties, routingRuleAppendTransformation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, string, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RoutingRuleAppendTransformation {\n");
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
