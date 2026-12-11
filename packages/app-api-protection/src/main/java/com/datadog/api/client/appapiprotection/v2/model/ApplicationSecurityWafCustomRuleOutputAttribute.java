/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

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

/**
 * An attribute added to the trace, set either to a literal <code>value</code> or to the request
 * data at <code>address</code>.
 */
@JsonPropertyOrder({
  ApplicationSecurityWafCustomRuleOutputAttribute.JSON_PROPERTY_ADDRESS,
  ApplicationSecurityWafCustomRuleOutputAttribute.JSON_PROPERTY_KEY_PATH,
  ApplicationSecurityWafCustomRuleOutputAttribute.JSON_PROPERTY_PATH,
  ApplicationSecurityWafCustomRuleOutputAttribute.JSON_PROPERTY_TRANSFORMERS,
  ApplicationSecurityWafCustomRuleOutputAttribute.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityWafCustomRuleOutputAttribute {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ADDRESS = "address";
  private ApplicationSecurityWafCustomRuleConditionInputAddress address;

  public static final String JSON_PROPERTY_KEY_PATH = "key_path";
  private List<String> keyPath = null;

  public static final String JSON_PROPERTY_PATH = "path";
  private String path;

  public static final String JSON_PROPERTY_TRANSFORMERS = "transformers";
  private List<ApplicationSecurityWafCustomRuleTransformer> transformers = null;

  public static final String JSON_PROPERTY_VALUE = "value";
  private ApplicationSecurityWafCustomRuleOutputAttributeValue value;

  public ApplicationSecurityWafCustomRuleOutputAttribute() {}

  @JsonCreator
  public ApplicationSecurityWafCustomRuleOutputAttribute(
      @JsonProperty(required = true, value = JSON_PROPERTY_PATH) String path) {
    this.path = path;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute address(
      ApplicationSecurityWafCustomRuleConditionInputAddress address) {
    this.address = address;
    this.unparsed |= !address.isValid();
    return this;
  }

  /**
   * Input from the request on which the condition should apply.
   *
   * @return address
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ADDRESS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityWafCustomRuleConditionInputAddress getAddress() {
    return address;
  }

  public void setAddress(ApplicationSecurityWafCustomRuleConditionInputAddress address) {
    if (!address.isValid()) {
      this.unparsed = true;
    }
    this.address = address;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute keyPath(List<String> keyPath) {
    this.keyPath = keyPath;
    return this;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute addKeyPathItem(String keyPathItem) {
    if (this.keyPath == null) {
      this.keyPath = new ArrayList<>();
    }
    this.keyPath.add(keyPathItem);
    return this;
  }

  /**
   * The path to a specific value inside the request data.
   *
   * @return keyPath
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KEY_PATH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getKeyPath() {
    return keyPath;
  }

  public void setKeyPath(List<String> keyPath) {
    this.keyPath = keyPath;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute path(String path) {
    this.path = path;
    return this;
  }

  /**
   * The attribute path in the trace, in dot notation.
   *
   * @return path
   */
  @JsonProperty(JSON_PROPERTY_PATH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPath() {
    return path;
  }

  public void setPath(String path) {
    this.path = path;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute transformers(
      List<ApplicationSecurityWafCustomRuleTransformer> transformers) {
    this.transformers = transformers;
    return this;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute addTransformersItem(
      ApplicationSecurityWafCustomRuleTransformer transformersItem) {
    if (this.transformers == null) {
      this.transformers = new ArrayList<>();
    }
    this.transformers.add(transformersItem);
    this.unparsed |= !transformersItem.isValid();
    return this;
  }

  /**
   * The transformers applied to the request data. At most 10.
   *
   * @return transformers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TRANSFORMERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ApplicationSecurityWafCustomRuleTransformer> getTransformers() {
    return transformers;
  }

  public void setTransformers(List<ApplicationSecurityWafCustomRuleTransformer> transformers) {
    this.transformers = transformers;
  }

  public ApplicationSecurityWafCustomRuleOutputAttribute value(
      ApplicationSecurityWafCustomRuleOutputAttributeValue value) {
    this.value = value;
    this.unparsed |= value.unparsed;
    return this;
  }

  /**
   * A literal value, string or number.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityWafCustomRuleOutputAttributeValue getValue() {
    return value;
  }

  public void setValue(ApplicationSecurityWafCustomRuleOutputAttributeValue value) {
    this.value = value;
    if (value != null) {
      this.unparsed |= value.unparsed;
    }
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
   * @return ApplicationSecurityWafCustomRuleOutputAttribute
   */
  @JsonAnySetter
  public ApplicationSecurityWafCustomRuleOutputAttribute putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this ApplicationSecurityWafCustomRuleOutputAttribute object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityWafCustomRuleOutputAttribute
        applicationSecurityWafCustomRuleOutputAttribute =
            (ApplicationSecurityWafCustomRuleOutputAttribute) o;
    return Objects.equals(this.address, applicationSecurityWafCustomRuleOutputAttribute.address)
        && Objects.equals(this.keyPath, applicationSecurityWafCustomRuleOutputAttribute.keyPath)
        && Objects.equals(this.path, applicationSecurityWafCustomRuleOutputAttribute.path)
        && Objects.equals(
            this.transformers, applicationSecurityWafCustomRuleOutputAttribute.transformers)
        && Objects.equals(this.value, applicationSecurityWafCustomRuleOutputAttribute.value)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityWafCustomRuleOutputAttribute.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(address, keyPath, path, transformers, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityWafCustomRuleOutputAttribute {\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    keyPath: ").append(toIndentedString(keyPath)).append("\n");
    sb.append("    path: ").append(toIndentedString(path)).append("\n");
    sb.append("    transformers: ").append(toIndentedString(transformers)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
