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
 * The parameters of an API data scanner condition. <code>regex</code> is required by the <code>
 * match_regex</code> and <code>match_regex_with_checksum</code> operators, and <code>list</code> by
 * the <code>phrase_match</code> and <code>exact_match</code> operators.
 */
@JsonPropertyOrder({
  ApplicationSecurityDataScannerConditionParameters.JSON_PROPERTY_LIST,
  ApplicationSecurityDataScannerConditionParameters.JSON_PROPERTY_OPTIONS,
  ApplicationSecurityDataScannerConditionParameters.JSON_PROPERTY_REGEX
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityDataScannerConditionParameters {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LIST = "list";
  private List<String> list = null;

  public static final String JSON_PROPERTY_OPTIONS = "options";
  private ApplicationSecurityDataScannerConditionOptions options;

  public static final String JSON_PROPERTY_REGEX = "regex";
  private String regex;

  public ApplicationSecurityDataScannerConditionParameters list(List<String> list) {
    this.list = list;
    return this;
  }

  public ApplicationSecurityDataScannerConditionParameters addListItem(String listItem) {
    if (this.list == null) {
      this.list = new ArrayList<>();
    }
    this.list.add(listItem);
    return this;
  }

  /**
   * The strings used by the <code>phrase_match</code> and <code>exact_match</code> operators.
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

  public ApplicationSecurityDataScannerConditionParameters options(
      ApplicationSecurityDataScannerConditionOptions options) {
    this.options = options;
    this.unparsed |= options.unparsed;
    return this;
  }

  /**
   * Options of an API data scanner condition.
   *
   * @return options
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OPTIONS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityDataScannerConditionOptions getOptions() {
    return options;
  }

  public void setOptions(ApplicationSecurityDataScannerConditionOptions options) {
    this.options = options;
    if (options != null) {
      this.unparsed |= options.unparsed;
    }
  }

  public ApplicationSecurityDataScannerConditionParameters regex(String regex) {
    this.regex = regex;
    return this;
  }

  /**
   * The regular expression used by the <code>match_regex</code> and <code>match_regex_with_checksum
   * </code> operators.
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
   * @return ApplicationSecurityDataScannerConditionParameters
   */
  @JsonAnySetter
  public ApplicationSecurityDataScannerConditionParameters putAdditionalProperty(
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

  /** Return true if this ApplicationSecurityDataScannerConditionParameters object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityDataScannerConditionParameters
        applicationSecurityDataScannerConditionParameters =
            (ApplicationSecurityDataScannerConditionParameters) o;
    return Objects.equals(this.list, applicationSecurityDataScannerConditionParameters.list)
        && Objects.equals(this.options, applicationSecurityDataScannerConditionParameters.options)
        && Objects.equals(this.regex, applicationSecurityDataScannerConditionParameters.regex)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityDataScannerConditionParameters.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(list, options, regex, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityDataScannerConditionParameters {\n");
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
