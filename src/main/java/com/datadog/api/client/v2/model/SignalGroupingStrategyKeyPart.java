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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** A value extracted from the triggering security signal for the query template. */
@JsonPropertyOrder({
  SignalGroupingStrategyKeyPart.JSON_PROPERTY_NAME,
  SignalGroupingStrategyKeyPart.JSON_PROPERTY_SOURCE_ATTRIBUTES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyKeyPart {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SOURCE_ATTRIBUTES = "source_attributes";
  private List<String> sourceAttributes = new ArrayList<>();

  public SignalGroupingStrategyKeyPart() {}

  @JsonCreator
  public SignalGroupingStrategyKeyPart(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE_ATTRIBUTES)
          List<String> sourceAttributes) {
    this.name = name;
    this.sourceAttributes = sourceAttributes;
  }

  public SignalGroupingStrategyKeyPart name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The variable name used in the strategy query template.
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

  public SignalGroupingStrategyKeyPart sourceAttributes(List<String> sourceAttributes) {
    this.sourceAttributes = sourceAttributes;
    return this;
  }

  public SignalGroupingStrategyKeyPart addSourceAttributesItem(String sourceAttributesItem) {
    this.sourceAttributes.add(sourceAttributesItem);
    return this;
  }

  /**
   * Security signal attributes checked to resolve the variable.
   *
   * @return sourceAttributes
   */
  @JsonProperty(JSON_PROPERTY_SOURCE_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getSourceAttributes() {
    return sourceAttributes;
  }

  public void setSourceAttributes(List<String> sourceAttributes) {
    this.sourceAttributes = sourceAttributes;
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
   * @return SignalGroupingStrategyKeyPart
   */
  @JsonAnySetter
  public SignalGroupingStrategyKeyPart putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SignalGroupingStrategyKeyPart object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyKeyPart signalGroupingStrategyKeyPart = (SignalGroupingStrategyKeyPart) o;
    return Objects.equals(this.name, signalGroupingStrategyKeyPart.name)
        && Objects.equals(this.sourceAttributes, signalGroupingStrategyKeyPart.sourceAttributes)
        && Objects.equals(
            this.additionalProperties, signalGroupingStrategyKeyPart.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, sourceAttributes, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyKeyPart {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    sourceAttributes: ").append(toIndentedString(sourceAttributes)).append("\n");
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
