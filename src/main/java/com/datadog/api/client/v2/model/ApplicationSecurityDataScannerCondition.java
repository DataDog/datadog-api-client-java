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

/** A condition matched by an API data scanner. */
@JsonPropertyOrder({
  ApplicationSecurityDataScannerCondition.JSON_PROPERTY_OPERATOR,
  ApplicationSecurityDataScannerCondition.JSON_PROPERTY_PARAMETERS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityDataScannerCondition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_OPERATOR = "operator";
  private ApplicationSecurityDataScannerConditionOperator operator;

  public static final String JSON_PROPERTY_PARAMETERS = "parameters";
  private ApplicationSecurityDataScannerConditionParameters parameters;

  public ApplicationSecurityDataScannerCondition() {}

  @JsonCreator
  public ApplicationSecurityDataScannerCondition(
      @JsonProperty(required = true, value = JSON_PROPERTY_OPERATOR)
          ApplicationSecurityDataScannerConditionOperator operator,
      @JsonProperty(required = true, value = JSON_PROPERTY_PARAMETERS)
          ApplicationSecurityDataScannerConditionParameters parameters) {
    this.operator = operator;
    this.unparsed |= !operator.isValid();
    this.parameters = parameters;
    this.unparsed |= parameters.unparsed;
  }

  public ApplicationSecurityDataScannerCondition operator(
      ApplicationSecurityDataScannerConditionOperator operator) {
    this.operator = operator;
    this.unparsed |= !operator.isValid();
    return this;
  }

  /**
   * The operator used to match the parameter name (<code>key</code>) or value (<code>value</code>)
   * of an API request or response. - <code>match_regex</code>: matches when the regular expression
   * in <code>parameters.regex</code> matches. - <code>match_regex_with_checksum</code>: matches
   * when the regular expression in <code>parameters.regex</code> matches and the match also passes
   * a checksum validation. - <code>phrase_match</code>: matches when one of the phrases in <code>
   * parameters.list</code> is found. - <code>exact_match</code>: matches when the scanned string is
   * exactly one of the strings in <code>parameters.list</code>.
   *
   * @return operator
   */
  @JsonProperty(JSON_PROPERTY_OPERATOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ApplicationSecurityDataScannerConditionOperator getOperator() {
    return operator;
  }

  public void setOperator(ApplicationSecurityDataScannerConditionOperator operator) {
    if (!operator.isValid()) {
      this.unparsed = true;
    }
    this.operator = operator;
  }

  public ApplicationSecurityDataScannerCondition parameters(
      ApplicationSecurityDataScannerConditionParameters parameters) {
    this.parameters = parameters;
    this.unparsed |= parameters.unparsed;
    return this;
  }

  /**
   * The parameters of an API data scanner condition. <code>regex</code> is required by the <code>
   * match_regex</code> and <code>match_regex_with_checksum</code> operators, and <code>list</code>
   * by the <code>phrase_match</code> and <code>exact_match</code> operators.
   *
   * @return parameters
   */
  @JsonProperty(JSON_PROPERTY_PARAMETERS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ApplicationSecurityDataScannerConditionParameters getParameters() {
    return parameters;
  }

  public void setParameters(ApplicationSecurityDataScannerConditionParameters parameters) {
    this.parameters = parameters;
    if (parameters != null) {
      this.unparsed |= parameters.unparsed;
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
   * @return ApplicationSecurityDataScannerCondition
   */
  @JsonAnySetter
  public ApplicationSecurityDataScannerCondition putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ApplicationSecurityDataScannerCondition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityDataScannerCondition applicationSecurityDataScannerCondition =
        (ApplicationSecurityDataScannerCondition) o;
    return Objects.equals(this.operator, applicationSecurityDataScannerCondition.operator)
        && Objects.equals(this.parameters, applicationSecurityDataScannerCondition.parameters)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityDataScannerCondition.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(operator, parameters, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityDataScannerCondition {\n");
    sb.append("    operator: ").append(toIndentedString(operator)).append("\n");
    sb.append("    parameters: ").append(toIndentedString(parameters)).append("\n");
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
