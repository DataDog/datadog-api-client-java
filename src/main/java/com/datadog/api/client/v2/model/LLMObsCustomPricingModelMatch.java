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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Additional model names that a <code>custom_model</code> rule applies to. Set exactly one key:
 * <code>equals</code>, <code>starts_with</code>, <code>ends_with</code>, or <code>contains</code>
 * with a non-empty string, or <code>or</code> with a flat list of those conditions. Regular
 * expressions, <code>and</code>, and nested <code>or</code> are not supported. The compact JSON
 * must be at most 1 KiB. Only allowed on <code>custom_model</code> rules.
 */
@JsonPropertyOrder({
  LLMObsCustomPricingModelMatch.JSON_PROPERTY_CONTAINS,
  LLMObsCustomPricingModelMatch.JSON_PROPERTY_ENDS_WITH,
  LLMObsCustomPricingModelMatch.JSON_PROPERTY_EQUALS,
  LLMObsCustomPricingModelMatch.JSON_PROPERTY_OR,
  LLMObsCustomPricingModelMatch.JSON_PROPERTY_STARTS_WITH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCustomPricingModelMatch {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTAINS = "contains";
  private String contains;

  public static final String JSON_PROPERTY_ENDS_WITH = "ends_with";
  private String endsWith;

  public static final String JSON_PROPERTY_EQUALS = "equals";
  private String _equals;

  public static final String JSON_PROPERTY_OR = "or";
  private List<LLMObsCustomPricingModelMatchClause> or = null;

  public static final String JSON_PROPERTY_STARTS_WITH = "starts_with";
  private String startsWith;

  public LLMObsCustomPricingModelMatch contains(String contains) {
    this.contains = contains;
    return this;
  }

  /**
   * Matches model names that contain this string.
   *
   * @return contains
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONTAINS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getContains() {
    return contains;
  }

  public void setContains(String contains) {
    this.contains = contains;
  }

  public LLMObsCustomPricingModelMatch endsWith(String endsWith) {
    this.endsWith = endsWith;
    return this;
  }

  /**
   * Matches model names that end with this string.
   *
   * @return endsWith
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENDS_WITH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEndsWith() {
    return endsWith;
  }

  public void setEndsWith(String endsWith) {
    this.endsWith = endsWith;
  }

  public LLMObsCustomPricingModelMatch _equals(String _equals) {
    this._equals = _equals;
    return this;
  }

  /**
   * Matches model names equal to this string.
   *
   * @return _equals
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EQUALS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEquals() {
    return _equals;
  }

  public void setEquals(String _equals) {
    this._equals = _equals;
  }

  public LLMObsCustomPricingModelMatch or(List<LLMObsCustomPricingModelMatchClause> or) {
    this.or = or;
    if (or != null) {
      for (LLMObsCustomPricingModelMatchClause item : or) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public LLMObsCustomPricingModelMatch addOrItem(LLMObsCustomPricingModelMatchClause orItem) {
    if (this.or == null) {
      this.or = new ArrayList<>();
    }
    this.or.add(orItem);
    this.unparsed |= orItem.unparsed;
    return this;
  }

  /**
   * A list of model name conditions, any one of which matches.
   *
   * @return or
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<LLMObsCustomPricingModelMatchClause> getOr() {
    return or;
  }

  public void setOr(List<LLMObsCustomPricingModelMatchClause> or) {
    this.or = or;
    if (or != null) {
      for (LLMObsCustomPricingModelMatchClause item : or) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public LLMObsCustomPricingModelMatch startsWith(String startsWith) {
    this.startsWith = startsWith;
    return this;
  }

  /**
   * Matches model names that start with this string.
   *
   * @return startsWith
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STARTS_WITH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStartsWith() {
    return startsWith;
  }

  public void setStartsWith(String startsWith) {
    this.startsWith = startsWith;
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
   * @return LLMObsCustomPricingModelMatch
   */
  @JsonAnySetter
  public LLMObsCustomPricingModelMatch putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCustomPricingModelMatch object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCustomPricingModelMatch llmObsCustomPricingModelMatch = (LLMObsCustomPricingModelMatch) o;
    return Objects.equals(this.contains, llmObsCustomPricingModelMatch.contains)
        && Objects.equals(this.endsWith, llmObsCustomPricingModelMatch.endsWith)
        && Objects.equals(this._equals, llmObsCustomPricingModelMatch._equals)
        && Objects.equals(this.or, llmObsCustomPricingModelMatch.or)
        && Objects.equals(this.startsWith, llmObsCustomPricingModelMatch.startsWith)
        && Objects.equals(
            this.additionalProperties, llmObsCustomPricingModelMatch.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contains, endsWith, _equals, or, startsWith, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCustomPricingModelMatch {\n");
    sb.append("    contains: ").append(toIndentedString(contains)).append("\n");
    sb.append("    endsWith: ").append(toIndentedString(endsWith)).append("\n");
    sb.append("    _equals: ").append(toIndentedString(_equals)).append("\n");
    sb.append("    or: ").append(toIndentedString(or)).append("\n");
    sb.append("    startsWith: ").append(toIndentedString(startsWith)).append("\n");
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
