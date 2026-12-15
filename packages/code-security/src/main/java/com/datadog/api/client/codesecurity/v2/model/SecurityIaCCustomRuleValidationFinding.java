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

/** A resource of the sample file that the rule detects. */
@JsonPropertyOrder({
  SecurityIaCCustomRuleValidationFinding.JSON_PROPERTY_END_LINE,
  SecurityIaCCustomRuleValidationFinding.JSON_PROPERTY_RESOURCE_NAME,
  SecurityIaCCustomRuleValidationFinding.JSON_PROPERTY_RESOURCE_TYPE,
  SecurityIaCCustomRuleValidationFinding.JSON_PROPERTY_SEARCH_KEY,
  SecurityIaCCustomRuleValidationFinding.JSON_PROPERTY_START_LINE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityIaCCustomRuleValidationFinding {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_END_LINE = "end_line";
  private Long endLine;

  public static final String JSON_PROPERTY_RESOURCE_NAME = "resource_name";
  private String resourceName;

  public static final String JSON_PROPERTY_RESOURCE_TYPE = "resource_type";
  private String resourceType;

  public static final String JSON_PROPERTY_SEARCH_KEY = "search_key";
  private String searchKey;

  public static final String JSON_PROPERTY_START_LINE = "start_line";
  private Long startLine;

  public SecurityIaCCustomRuleValidationFinding() {}

  @JsonCreator
  public SecurityIaCCustomRuleValidationFinding(
      @JsonProperty(required = true, value = JSON_PROPERTY_END_LINE) Long endLine,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_NAME) String resourceName,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_TYPE) String resourceType,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEARCH_KEY) String searchKey,
      @JsonProperty(required = true, value = JSON_PROPERTY_START_LINE) Long startLine) {
    this.endLine = endLine;
    this.resourceName = resourceName;
    this.resourceType = resourceType;
    this.searchKey = searchKey;
    this.startLine = startLine;
  }

  public SecurityIaCCustomRuleValidationFinding endLine(Long endLine) {
    this.endLine = endLine;
    return this;
  }

  /**
   * The last line of the finding in <code>sample_file</code>, starting at <code>1</code>.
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

  public SecurityIaCCustomRuleValidationFinding resourceName(String resourceName) {
    this.resourceName = resourceName;
    return this;
  }

  /**
   * The name of the detected resource, as the rule reports it.
   *
   * @return resourceName
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResourceName() {
    return resourceName;
  }

  public void setResourceName(String resourceName) {
    this.resourceName = resourceName;
  }

  public SecurityIaCCustomRuleValidationFinding resourceType(String resourceType) {
    this.resourceType = resourceType;
    return this;
  }

  /**
   * The type of the detected resource, as the rule reports it.
   *
   * @return resourceType
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResourceType() {
    return resourceType;
  }

  public void setResourceType(String resourceType) {
    this.resourceType = resourceType;
  }

  public SecurityIaCCustomRuleValidationFinding searchKey(String searchKey) {
    this.searchKey = searchKey;
    return this;
  }

  /**
   * The search key that the rule reports, which locates the detected value in <code>sample_file
   * </code>.
   *
   * @return searchKey
   */
  @JsonProperty(JSON_PROPERTY_SEARCH_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSearchKey() {
    return searchKey;
  }

  public void setSearchKey(String searchKey) {
    this.searchKey = searchKey;
  }

  public SecurityIaCCustomRuleValidationFinding startLine(Long startLine) {
    this.startLine = startLine;
    return this;
  }

  /**
   * The first line of the finding in <code>sample_file</code>, starting at <code>1</code>.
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
   * @return SecurityIaCCustomRuleValidationFinding
   */
  @JsonAnySetter
  public SecurityIaCCustomRuleValidationFinding putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityIaCCustomRuleValidationFinding object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityIaCCustomRuleValidationFinding securityIaCCustomRuleValidationFinding =
        (SecurityIaCCustomRuleValidationFinding) o;
    return Objects.equals(this.endLine, securityIaCCustomRuleValidationFinding.endLine)
        && Objects.equals(this.resourceName, securityIaCCustomRuleValidationFinding.resourceName)
        && Objects.equals(this.resourceType, securityIaCCustomRuleValidationFinding.resourceType)
        && Objects.equals(this.searchKey, securityIaCCustomRuleValidationFinding.searchKey)
        && Objects.equals(this.startLine, securityIaCCustomRuleValidationFinding.startLine)
        && Objects.equals(
            this.additionalProperties, securityIaCCustomRuleValidationFinding.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        endLine, resourceName, resourceType, searchKey, startLine, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityIaCCustomRuleValidationFinding {\n");
    sb.append("    endLine: ").append(toIndentedString(endLine)).append("\n");
    sb.append("    resourceName: ").append(toIndentedString(resourceName)).append("\n");
    sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
    sb.append("    searchKey: ").append(toIndentedString(searchKey)).append("\n");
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
