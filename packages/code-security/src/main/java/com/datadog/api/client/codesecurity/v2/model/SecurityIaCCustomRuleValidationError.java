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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** An error that the Rego compiler or the scanner reports. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_CODE,
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_END_COLUMN,
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_END_LINE,
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_MESSAGE,
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_START_COLUMN,
  SecurityIaCCustomRuleValidationError.JSON_PROPERTY_START_LINE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleValidationError {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CODE = "code";
  private String code;

  public static final String JSON_PROPERTY_END_COLUMN = "end_column";
  private Long endColumn;

  public static final String JSON_PROPERTY_END_LINE = "end_line";
  private Long endLine;

  public static final String JSON_PROPERTY_MESSAGE = "message";
  private String message;

  public static final String JSON_PROPERTY_START_COLUMN = "start_column";
  private Long startColumn;

  public static final String JSON_PROPERTY_START_LINE = "start_line";
  private Long startLine;

  public SecurityIaCCustomRuleValidationError() {}

  @JsonCreator
  public SecurityIaCCustomRuleValidationError(
      @JsonProperty(required = true, value = JSON_PROPERTY_CODE) String code,
      @JsonProperty(required = true, value = JSON_PROPERTY_END_COLUMN) Long endColumn,
      @JsonProperty(required = true, value = JSON_PROPERTY_END_LINE) Long endLine,
      @JsonProperty(required = true, value = JSON_PROPERTY_MESSAGE) String message,
      @JsonProperty(required = true, value = JSON_PROPERTY_START_COLUMN) Long startColumn,
      @JsonProperty(required = true, value = JSON_PROPERTY_START_LINE) Long startLine) {
    this.code = code;
    this.endColumn = endColumn;
    this.endLine = endLine;
    this.message = message;
    this.startColumn = startColumn;
    this.startLine = startLine;
  }

  public SecurityIaCCustomRuleValidationError code(String code) {
    this.code = code;
    return this;
  }

  /**
   * The error code, for example <code>rego_parse_error</code>, <code>rego_runtime_error</code>, or
   * <code>scanner_timeout</code> when the scanner doesn't finish within 30 seconds.
   *
   * @return code
   */
  @JsonProperty(JSON_PROPERTY_CODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public SecurityIaCCustomRuleValidationError endColumn(Long endColumn) {
    this.endColumn = endColumn;
    return this;
  }

  /**
   * The column where the error ends, starting at <code>1</code>. <code>0</code> when the position
   * is unknown.
   *
   * @return endColumn
   */
  @JsonProperty(JSON_PROPERTY_END_COLUMN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEndColumn() {
    return endColumn;
  }

  public void setEndColumn(Long endColumn) {
    this.endColumn = endColumn;
  }

  public SecurityIaCCustomRuleValidationError endLine(Long endLine) {
    this.endLine = endLine;
    return this;
  }

  /**
   * The line where the error ends, starting at <code>1</code>. <code>0</code> when the position is
   * unknown.
   *
   * @return endLine
   */
  @JsonProperty(JSON_PROPERTY_END_LINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEndLine() {
    return endLine;
  }

  public void setEndLine(Long endLine) {
    this.endLine = endLine;
  }

  public SecurityIaCCustomRuleValidationError message(String message) {
    this.message = message;
    return this;
  }

  /**
   * The error message.
   *
   * @return message
   */
  @JsonProperty(JSON_PROPERTY_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public SecurityIaCCustomRuleValidationError startColumn(Long startColumn) {
    this.startColumn = startColumn;
    return this;
  }

  /**
   * The column where the error starts, starting at <code>1</code>. <code>0</code> when the position
   * is unknown.
   *
   * @return startColumn
   */
  @JsonProperty(JSON_PROPERTY_START_COLUMN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getStartColumn() {
    return startColumn;
  }

  public void setStartColumn(Long startColumn) {
    this.startColumn = startColumn;
  }

  public SecurityIaCCustomRuleValidationError startLine(Long startLine) {
    this.startLine = startLine;
    return this;
  }

  /**
   * The line where the error starts, starting at <code>1</code>. <code>0</code> when the position
   * is unknown.
   *
   * @return startLine
   */
  @JsonProperty(JSON_PROPERTY_START_LINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getStartLine() {
    return startLine;
  }

  public void setStartLine(Long startLine) {
    this.startLine = startLine;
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
   * @return SecurityIaCCustomRuleValidationError
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleValidationError putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityIaCCustomRuleValidationError object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleValidationError securityIaCCustomRuleValidationError =
        (SecurityIaCCustomRuleValidationError) o;
    return Objects.equals(this.code, securityIaCCustomRuleValidationError.code)
        && Objects.equals(this.endColumn, securityIaCCustomRuleValidationError.endColumn)
        && Objects.equals(this.endLine, securityIaCCustomRuleValidationError.endLine)
        && Objects.equals(this.message, securityIaCCustomRuleValidationError.message)
        && Objects.equals(this.startColumn, securityIaCCustomRuleValidationError.startColumn)
        && Objects.equals(this.startLine, securityIaCCustomRuleValidationError.startLine)
        && Objects.equals(
            this.additionalProperties, securityIaCCustomRuleValidationError.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        code, endColumn, endLine, message, startColumn, startLine, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleValidationError {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    endColumn: ").append(toIndentedString(endColumn)).append("\n");
    sb.append("    endLine: ").append(toIndentedString(endLine)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    startColumn: ").append(toIndentedString(startColumn)).append("\n");
    sb.append("    startLine: ").append(toIndentedString(startLine)).append("\n");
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
