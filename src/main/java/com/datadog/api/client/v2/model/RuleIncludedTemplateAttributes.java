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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Attributes of a built-in rule template. */
@JsonPropertyOrder({
  RuleIncludedTemplateAttributes.JSON_PROPERTY_POLICY_DEFINITION,
  RuleIncludedTemplateAttributes.JSON_PROPERTY_POLICY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RuleIncludedTemplateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_POLICY_DEFINITION = "policy_definition";
  private String policyDefinition;

  public static final String JSON_PROPERTY_POLICY_TYPE = "policy_type";
  private String policyType;

  public RuleIncludedTemplateAttributes policyDefinition(String policyDefinition) {
    this.policyDefinition = policyDefinition;
    return this;
  }

  /**
   * The default DDSQL query of the built-in rule.
   *
   * @return policyDefinition
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_DEFINITION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPolicyDefinition() {
    return policyDefinition;
  }

  public void setPolicyDefinition(String policyDefinition) {
    this.policyDefinition = policyDefinition;
  }

  public RuleIncludedTemplateAttributes policyType(String policyType) {
    this.policyType = policyType;
    return this;
  }

  /**
   * How the built-in rule is evaluated by default.
   *
   * @return policyType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POLICY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPolicyType() {
    return policyType;
  }

  public void setPolicyType(String policyType) {
    this.policyType = policyType;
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
   * @return RuleIncludedTemplateAttributes
   */
  @JsonAnySetter
  public RuleIncludedTemplateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RuleIncludedTemplateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RuleIncludedTemplateAttributes ruleIncludedTemplateAttributes =
        (RuleIncludedTemplateAttributes) o;
    return Objects.equals(this.policyDefinition, ruleIncludedTemplateAttributes.policyDefinition)
        && Objects.equals(this.policyType, ruleIncludedTemplateAttributes.policyType)
        && Objects.equals(
            this.additionalProperties, ruleIncludedTemplateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(policyDefinition, policyType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RuleIncludedTemplateAttributes {\n");
    sb.append("    policyDefinition: ").append(toIndentedString(policyDefinition)).append("\n");
    sb.append("    policyType: ").append(toIndentedString(policyType)).append("\n");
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
