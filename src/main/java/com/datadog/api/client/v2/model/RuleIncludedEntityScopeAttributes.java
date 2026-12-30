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

/** Attributes of a legacy rule scope. */
@JsonPropertyOrder({
  RuleIncludedEntityScopeAttributes.JSON_PROPERTY_ACTIVE,
  RuleIncludedEntityScopeAttributes.JSON_PROPERTY_CUSTOM,
  RuleIncludedEntityScopeAttributes.JSON_PROPERTY_REQUIRED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RuleIncludedEntityScopeAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ACTIVE = "active";
  private String active;

  public static final String JSON_PROPERTY_CUSTOM = "custom";
  private String custom;

  public static final String JSON_PROPERTY_REQUIRED = "required";
  private String required;

  public RuleIncludedEntityScopeAttributes active(String active) {
    this.active = active;
    return this;
  }

  /**
   * The scope query the rule uses.
   *
   * @return active
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ACTIVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getActive() {
    return active;
  }

  public void setActive(String active) {
    this.active = active;
  }

  public RuleIncludedEntityScopeAttributes custom(String custom) {
    this.custom = custom;
    return this;
  }

  /**
   * The scope query set on the rule.
   *
   * @return custom
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCustom() {
    return custom;
  }

  public void setCustom(String custom) {
    this.custom = custom;
  }

  public RuleIncludedEntityScopeAttributes required(String required) {
    this.required = required;
    return this;
  }

  /**
   * The scope query that a built-in rule always applies.
   *
   * @return required
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REQUIRED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRequired() {
    return required;
  }

  public void setRequired(String required) {
    this.required = required;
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
   * @return RuleIncludedEntityScopeAttributes
   */
  @JsonAnySetter
  public RuleIncludedEntityScopeAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RuleIncludedEntityScopeAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RuleIncludedEntityScopeAttributes ruleIncludedEntityScopeAttributes =
        (RuleIncludedEntityScopeAttributes) o;
    return Objects.equals(this.active, ruleIncludedEntityScopeAttributes.active)
        && Objects.equals(this.custom, ruleIncludedEntityScopeAttributes.custom)
        && Objects.equals(this.required, ruleIncludedEntityScopeAttributes.required)
        && Objects.equals(
            this.additionalProperties, ruleIncludedEntityScopeAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(active, custom, required, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RuleIncludedEntityScopeAttributes {\n");
    sb.append("    active: ").append(toIndentedString(active)).append("\n");
    sb.append("    custom: ").append(toIndentedString(custom)).append("\n");
    sb.append("    required: ").append(toIndentedString(required)).append("\n");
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
