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

/** The outcome of the validation. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleValidationResultAttributes.JSON_PROPERTY_ERRORS,
  SecurityIaCCustomRuleValidationResultAttributes.JSON_PROPERTY_FINDINGS,
  SecurityIaCCustomRuleValidationResultAttributes.JSON_PROPERTY_IS_VALID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleValidationResultAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ERRORS = "errors";
  private List<SecurityIaCCustomRuleValidationError> errors = new ArrayList<>();

  public static final String JSON_PROPERTY_FINDINGS = "findings";
  private List<SecurityIaCCustomRuleValidationFinding> findings = new ArrayList<>();

  public static final String JSON_PROPERTY_IS_VALID = "is_valid";
  private Boolean isValid;

  public SecurityIaCCustomRuleValidationResultAttributes() {}

  @JsonCreator
  public SecurityIaCCustomRuleValidationResultAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_ERRORS)
          List<SecurityIaCCustomRuleValidationError> errors,
      @JsonProperty(required = true, value = JSON_PROPERTY_FINDINGS)
          List<SecurityIaCCustomRuleValidationFinding> findings,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_VALID) Boolean isValid) {
    this.errors = errors;
    for (SecurityIaCCustomRuleValidationError item : errors) {
      this.unparsed |= item.unparsed;
    }
    this.findings = findings;
    for (SecurityIaCCustomRuleValidationFinding item : findings) {
      this.unparsed |= item.unparsed;
    }
    this.isValid = isValid;
  }

  public SecurityIaCCustomRuleValidationResultAttributes errors(
      List<SecurityIaCCustomRuleValidationError> errors) {
    this.errors = errors;
    for (SecurityIaCCustomRuleValidationError item : errors) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityIaCCustomRuleValidationResultAttributes addErrorsItem(
      SecurityIaCCustomRuleValidationError errorsItem) {
    this.errors.add(errorsItem);
    this.unparsed |= errorsItem.unparsed;
    return this;
  }

  /**
   * The compilation and runtime errors, ordered by position. Empty when the rule is valid.
   *
   * @return errors
   */
  @JsonProperty(JSON_PROPERTY_ERRORS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityIaCCustomRuleValidationError> getErrors() {
    return errors;
  }

  public void setErrors(List<SecurityIaCCustomRuleValidationError> errors) {
    this.errors = errors;
    if (errors != null) {
      for (SecurityIaCCustomRuleValidationError item : errors) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityIaCCustomRuleValidationResultAttributes findings(
      List<SecurityIaCCustomRuleValidationFinding> findings) {
    this.findings = findings;
    for (SecurityIaCCustomRuleValidationFinding item : findings) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public SecurityIaCCustomRuleValidationResultAttributes addFindingsItem(
      SecurityIaCCustomRuleValidationFinding findingsItem) {
    this.findings.add(findingsItem);
    this.unparsed |= findingsItem.unparsed;
    return this;
  }

  /**
   * The resources of <code>sample_file</code> that the rule detects. Empty when the request has no
   * <code>sample_file</code>, or when the rule matches nothing.
   *
   * @return findings
   */
  @JsonProperty(JSON_PROPERTY_FINDINGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SecurityIaCCustomRuleValidationFinding> getFindings() {
    return findings;
  }

  public void setFindings(List<SecurityIaCCustomRuleValidationFinding> findings) {
    this.findings = findings;
    if (findings != null) {
      for (SecurityIaCCustomRuleValidationFinding item : findings) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public SecurityIaCCustomRuleValidationResultAttributes isValid(Boolean isValid) {
    this.isValid = isValid;
    return this;
  }

  /**
   * <code>true</code> when the rule compiles, and runs on <code>sample_file</code> without errors
   * when the request has one. <code>false</code> when <code>errors</code> isn't empty.
   *
   * @return isValid
   */
  @JsonProperty(JSON_PROPERTY_IS_VALID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsValid() {
    return isValid;
  }

  public void setIsValid(Boolean isValid) {
    this.isValid = isValid;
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
   * @return SecurityIaCCustomRuleValidationResultAttributes
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleValidationResultAttributes putAdditionalProperty(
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

  /** Return true if this SecurityIaCCustomRuleValidationResultAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleValidationResultAttributes
        securityIaCCustomRuleValidationResultAttributes =
            (SecurityIaCCustomRuleValidationResultAttributes) o;
    return Objects.equals(this.errors, securityIaCCustomRuleValidationResultAttributes.errors)
        && Objects.equals(this.findings, securityIaCCustomRuleValidationResultAttributes.findings)
        && Objects.equals(this.isValid, securityIaCCustomRuleValidationResultAttributes.isValid)
        && Objects.equals(
            this.additionalProperties,
            securityIaCCustomRuleValidationResultAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(errors, findings, isValid, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleValidationResultAttributes {\n");
    sb.append("    errors: ").append(toIndentedString(errors)).append("\n");
    sb.append("    findings: ").append(toIndentedString(findings)).append("\n");
    sb.append("    isValid: ").append(toIndentedString(isValid)).append("\n");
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
