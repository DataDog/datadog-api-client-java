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

/** Data of the hygiene actions to record. */
@JsonPropertyOrder({
  SecurityMonitoringRuleHygieneActionBatchRequestData.JSON_PROPERTY_ATTRIBUTES,
  SecurityMonitoringRuleHygieneActionBatchRequestData.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityMonitoringRuleHygieneActionBatchRequestData {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ATTRIBUTES = "attributes";
  private SecurityMonitoringRuleHygieneActionBatchRequestAttributes attributes;

  public static final String JSON_PROPERTY_TYPE = "type";
  private SecurityMonitoringRuleHygieneActionBatchRequestType type =
      SecurityMonitoringRuleHygieneActionBatchRequestType.BATCH_RULE_HYGIENE_ACTION_REQUEST;

  public SecurityMonitoringRuleHygieneActionBatchRequestData() {}

  @JsonCreator
  public SecurityMonitoringRuleHygieneActionBatchRequestData(
      @JsonProperty(required = true, value = JSON_PROPERTY_ATTRIBUTES)
          SecurityMonitoringRuleHygieneActionBatchRequestAttributes attributes,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          SecurityMonitoringRuleHygieneActionBatchRequestType type) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public SecurityMonitoringRuleHygieneActionBatchRequestData attributes(
      SecurityMonitoringRuleHygieneActionBatchRequestAttributes attributes) {
    this.attributes = attributes;
    this.unparsed |= attributes.unparsed;
    return this;
  }

  /**
   * Attributes of the hygiene actions to record.
   *
   * @return attributes
   */
  @JsonProperty(JSON_PROPERTY_ATTRIBUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringRuleHygieneActionBatchRequestAttributes getAttributes() {
    return attributes;
  }

  public void setAttributes(SecurityMonitoringRuleHygieneActionBatchRequestAttributes attributes) {
    this.attributes = attributes;
    if (attributes != null) {
      this.unparsed |= attributes.unparsed;
    }
  }

  public SecurityMonitoringRuleHygieneActionBatchRequestData type(
      SecurityMonitoringRuleHygieneActionBatchRequestType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The batch hygiene action request resource type. The value is always <code>
   * batch_rule_hygiene_action_request</code>.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SecurityMonitoringRuleHygieneActionBatchRequestType getType() {
    return type;
  }

  public void setType(SecurityMonitoringRuleHygieneActionBatchRequestType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return SecurityMonitoringRuleHygieneActionBatchRequestData
   */
  @JsonAnySetter
  public SecurityMonitoringRuleHygieneActionBatchRequestData putAdditionalProperty(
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
   * Return true if this SecurityMonitoringRuleHygieneActionBatchRequestData object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityMonitoringRuleHygieneActionBatchRequestData
        securityMonitoringRuleHygieneActionBatchRequestData =
            (SecurityMonitoringRuleHygieneActionBatchRequestData) o;
    return Objects.equals(
            this.attributes, securityMonitoringRuleHygieneActionBatchRequestData.attributes)
        && Objects.equals(this.type, securityMonitoringRuleHygieneActionBatchRequestData.type)
        && Objects.equals(
            this.additionalProperties,
            securityMonitoringRuleHygieneActionBatchRequestData.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attributes, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityMonitoringRuleHygieneActionBatchRequestData {\n");
    sb.append("    attributes: ").append(toIndentedString(attributes)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
