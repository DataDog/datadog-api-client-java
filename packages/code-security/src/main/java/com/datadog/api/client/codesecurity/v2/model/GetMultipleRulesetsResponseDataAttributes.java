/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.codesecurity.v2.model;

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
 * The attributes of the get-multiple-rulesets response, containing the list of requested rulesets.
 */
@JsonPropertyOrder({GetMultipleRulesetsResponseDataAttributes.JSON_PROPERTY_RULESETS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GetMultipleRulesetsResponseDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_RULESETS = "rulesets";
  private List<GetMultipleRulesetsResponseDataAttributesRulesetsItems> rulesets = new ArrayList<>();

  public GetMultipleRulesetsResponseDataAttributes() {}

  @JsonCreator
  public GetMultipleRulesetsResponseDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_RULESETS)
          List<GetMultipleRulesetsResponseDataAttributesRulesetsItems> rulesets) {
    this.rulesets = rulesets;
    for (GetMultipleRulesetsResponseDataAttributesRulesetsItems item : rulesets) {
      this.unparsed |= item.unparsed;
    }
  }

  public GetMultipleRulesetsResponseDataAttributes rulesets(
      List<GetMultipleRulesetsResponseDataAttributesRulesetsItems> rulesets) {
    this.rulesets = rulesets;
    for (GetMultipleRulesetsResponseDataAttributesRulesetsItems item : rulesets) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GetMultipleRulesetsResponseDataAttributes addRulesetsItem(
      GetMultipleRulesetsResponseDataAttributesRulesetsItems rulesetsItem) {
    this.rulesets.add(rulesetsItem);
    this.unparsed |= rulesetsItem.unparsed;
    return this;
  }

  /**
   * The list of rulesets returned in response to the batch request.
   *
   * @return rulesets
   */
  @JsonProperty(JSON_PROPERTY_RULESETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GetMultipleRulesetsResponseDataAttributesRulesetsItems> getRulesets() {
    return rulesets;
  }

  public void setRulesets(List<GetMultipleRulesetsResponseDataAttributesRulesetsItems> rulesets) {
    this.rulesets = rulesets;
    if (rulesets != null) {
      for (GetMultipleRulesetsResponseDataAttributesRulesetsItems item : rulesets) {
        this.unparsed |= item.unparsed;
      }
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
   * @return GetMultipleRulesetsResponseDataAttributes
   */
  @JsonAnySetter
  public GetMultipleRulesetsResponseDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GetMultipleRulesetsResponseDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetMultipleRulesetsResponseDataAttributes getMultipleRulesetsResponseDataAttributes =
        (GetMultipleRulesetsResponseDataAttributes) o;
    return Objects.equals(this.rulesets, getMultipleRulesetsResponseDataAttributes.rulesets)
        && Objects.equals(
            this.additionalProperties,
            getMultipleRulesetsResponseDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(rulesets, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetMultipleRulesetsResponseDataAttributes {\n");
    sb.append("    rulesets: ").append(toIndentedString(rulesets)).append("\n");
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
