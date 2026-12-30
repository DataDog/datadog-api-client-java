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

/** Data object of an update custom pricing rule request. */
@JsonPropertyOrder({
  LLMObsCustomPricingRuleUpdateData.JSON_PROPERTY_ATTRIBUTES,
  LLMObsCustomPricingRuleUpdateData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingRuleUpdateData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private LLMObsCustomPricingRuleUpdateAttributes attributes;

  public static final String JSON_PROPERTY_TYPE = "type";
  private LLMObsCustomPricingRuleType type = LLMObsCustomPricingRuleType.CUSTOM_PRICING_RULES;

  public LLMObsCustomPricingRuleUpdateData() {}

  @JsonCreator
  public LLMObsCustomPricingRuleUpdateData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          LLMObsCustomPricingRuleUpdateAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) LLMObsCustomPricingRuleType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public LLMObsCustomPricingRuleUpdateData attributes(
      LLMObsCustomPricingRuleUpdateAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Fields to change on a custom pricing rule, applied as a JSON merge patch: a field left out
   * keeps its value, and <code>null</code> clears it. <code>rule_type</code>, <code>provider_id
   * </code>, <code>model_id</code>, and <code>service_tier</code> can't change; if sent, they must
   * match the stored rule. A provider-wide rule has no <code>model_id</code>, so only an omitted
   * <code>model_id</code> or <code>null</code> matches it.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingRuleUpdateAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(LLMObsCustomPricingRuleUpdateAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public LLMObsCustomPricingRuleUpdateData type(LLMObsCustomPricingRuleType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Resource type of a custom pricing rule.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsCustomPricingRuleType getType() {
    return type;
  }

  public void setType(LLMObsCustomPricingRuleType type) {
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
   * @return LLMObsCustomPricingRuleUpdateData
   */
  @JsonAnySetter
  public LLMObsCustomPricingRuleUpdateData putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingRuleUpdateData object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingRuleUpdateData llmObsCustomPricingRuleUpdateData =
        (LLMObsCustomPricingRuleUpdateData) o;
    return Objects.equals(this.attributes, llmObsCustomPricingRuleUpdateData.attributes)
        && Objects.equals(this.type, llmObsCustomPricingRuleUpdateData.type)
        && Objects.equals(
            this.additionalProperties, llmObsCustomPricingRuleUpdateData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingRuleUpdateData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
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
