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

/** The parameters of an exclusion filter condition. */
@JsonPropertyOrder({
  ApplicationSecurityWafExclusionFilterConditionParameters.JSON_PROPERTY_INPUTS,
  ApplicationSecurityWafExclusionFilterConditionParameters.JSON_PROPERTY_LIST,
  ApplicationSecurityWafExclusionFilterConditionParameters.JSON_PROPERTY_OPTIONS,
  ApplicationSecurityWafExclusionFilterConditionParameters.JSON_PROPERTY_REGEX
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityWafExclusionFilterConditionParameters {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_INPUTS = "inputs";
  private List<ApplicationSecurityWafExclusionFilterInput> inputs = new ArrayList<>();

  public static final String JSON_PROPERTY_LIST = "list";
  private List<String> list = null;

  public static final String JSON_PROPERTY_OPTIONS = "options";
  private ApplicationSecurityWafCustomRuleConditionOptions options;

  public static final String JSON_PROPERTY_REGEX = "regex";
  private String regex;

  public ApplicationSecurityWafExclusionFilterConditionParameters() {}

  @JsonCreator
  public ApplicationSecurityWafExclusionFilterConditionParameters(
      @JsonProperty(required = true, value = JSON_PROPERTY_INPUTS)
          List<ApplicationSecurityWafExclusionFilterInput> inputs) {
    this.inputs = inputs;
    for (ApplicationSecurityWafExclusionFilterInput item : inputs) {
      this.unparsed |= item.unparsed;
    }
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters inputs(
      List<ApplicationSecurityWafExclusionFilterInput> inputs) {
    this.inputs = inputs;
    for (ApplicationSecurityWafExclusionFilterInput item : inputs) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters addInputsItem(
      ApplicationSecurityWafExclusionFilterInput inputsItem) {
    this.inputs.add(inputsItem);
    this.unparsed |= inputsItem.unparsed;
    return this;
  }

  /**
   * The request inputs on which the condition is evaluated.
   *
   * @return inputs
   */
  @JsonProperty(JSON_PROPERTY_INPUTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ApplicationSecurityWafExclusionFilterInput> getInputs() {
    return inputs;
  }

  public void setInputs(List<ApplicationSecurityWafExclusionFilterInput> inputs) {
    this.inputs = inputs;
    if (inputs != null) {
      for (ApplicationSecurityWafExclusionFilterInput item : inputs) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters list(List<String> list) {
    this.list = list;
    return this;
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters addListItem(String listItem) {
    if (this.list == null) {
      this.list = new ArrayList<>();
    }
    this.list.add(listItem);
    return this;
  }

  /**
   * The values used by list operators such as <code>phrase_match</code>, <code>exact_match</code>,
   * and <code>ip_match</code>.
   *
   * @return list
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIST)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getList() {
    return list;
  }

  public void setList(List<String> list) {
    this.list = list;
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters options(
      ApplicationSecurityWafCustomRuleConditionOptions options) {
    this.options = options;
    this.unparsed |= options.unparsed;
    return this;
  }

  /**
   * Options for the operator of this condition.
   *
   * @return options
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityWafCustomRuleConditionOptions getOptions() {
    return options;
  }

  public void setOptions(ApplicationSecurityWafCustomRuleConditionOptions options) {
    this.options = options;
    if (options != null) {
      this.unparsed |= options.unparsed;
    }
  }

  public ApplicationSecurityWafExclusionFilterConditionParameters regex(String regex) {
    this.regex = regex;
    return this;
  }

  /**
   * The regular expression used by the <code>match_regex</code> and <code>!match_regex</code>
   * operators.
   *
   * @return regex
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REGEX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRegex() {
    return regex;
  }

  public void setRegex(String regex) {
    this.regex = regex;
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
   * @return ApplicationSecurityWafExclusionFilterConditionParameters
   */
  @JsonAnySetter
  public ApplicationSecurityWafExclusionFilterConditionParameters putAdditionalProperty(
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

  /**
   * Return true if this ApplicationSecurityWafExclusionFilterConditionParameters object is equal to
   * o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityWafExclusionFilterConditionParameters
        applicationSecurityWafExclusionFilterConditionParameters =
            (ApplicationSecurityWafExclusionFilterConditionParameters) o;
    return Objects.equals(
            this.inputs, applicationSecurityWafExclusionFilterConditionParameters.inputs)
        && Objects.equals(this.list, applicationSecurityWafExclusionFilterConditionParameters.list)
        && Objects.equals(
            this.options, applicationSecurityWafExclusionFilterConditionParameters.options)
        && Objects.equals(
            this.regex, applicationSecurityWafExclusionFilterConditionParameters.regex)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityWafExclusionFilterConditionParameters.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(inputs, list, options, regex, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityWafExclusionFilterConditionParameters {\n");
    sb.append("    inputs: ").append(toIndentedString(inputs)).append("\n");
    sb.append("    list: ").append(toIndentedString(list)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
    sb.append("    regex: ").append(toIndentedString(regex)).append("\n");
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
