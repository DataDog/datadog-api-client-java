/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.appapiprotection.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The parameters of the action. Required when the action is <code>block_request</code> or <code>
 * redirect_request</code>.
 */
@JsonPropertyOrder({
  ApplicationSecurityWafCustomRuleActionParameters.JSON_PROPERTY_GRPC_STATUS_CODE,
  ApplicationSecurityWafCustomRuleActionParameters.JSON_PROPERTY_LOCATION,
  ApplicationSecurityWafCustomRuleActionParameters.JSON_PROPERTY_STATUS_CODE,
  ApplicationSecurityWafCustomRuleActionParameters.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityWafCustomRuleActionParameters {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_GRPC_STATUS_CODE = "grpc_status_code";
  private Long grpcStatusCode;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private String location;

  public static final String JSON_PROPERTY_STATUS_CODE = "status_code";
  private Long statusCode = 403l;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public ApplicationSecurityWafCustomRuleActionParameters grpcStatusCode(Long grpcStatusCode) {
    this.grpcStatusCode = grpcStatusCode;
    return this;
  }

  /**
   * The gRPC status code to return when the WAF custom rule blocks a gRPC request. Used only with
   * <code>block_request</code>.
   *
   * @return grpcStatusCode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GRPC_STATUS_CODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getGrpcStatusCode() {
    return grpcStatusCode;
  }

  public void setGrpcStatusCode(Long grpcStatusCode) {
    this.grpcStatusCode = grpcStatusCode;
  }

  public ApplicationSecurityWafCustomRuleActionParameters location(String location) {
    this.location = location;
    return this;
  }

  /**
   * The location to redirect to when the WAF custom rule triggers. Used only with <code>
   * redirect_request</code>, where it is required. Must be a path starting with <code>/</code> or
   * an <code>http</code> or <code>https</code> URL.
   *
   * @return location
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOCATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLocation() {
    return location;
  }

  public void setLocation(String location) {
    this.location = location;
  }

  public ApplicationSecurityWafCustomRuleActionParameters statusCode(Long statusCode) {
    this.statusCode = statusCode;
    return this;
  }

  /**
   * The status code to return when the WAF custom rule triggers. With <code>redirect_request</code>
   * , it must be 301, 302, 303, or 307.
   *
   * @return statusCode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS_CODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getStatusCode() {
    return statusCode;
  }

  public void setStatusCode(Long statusCode) {
    this.statusCode = statusCode;
  }

  public ApplicationSecurityWafCustomRuleActionParameters type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of the blocking response body. Used only with <code>block_request</code>. Tracers
   * support <code>auto</code>, <code>html</code>, and <code>json</code>.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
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
   * @return ApplicationSecurityWafCustomRuleActionParameters
   */
  @JsonAnySetter
  public ApplicationSecurityWafCustomRuleActionParameters putAdditionalProperty(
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

  /** Return true if this ApplicationSecurityWafCustomRuleActionParameters object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityWafCustomRuleActionParameters
        applicationSecurityWafCustomRuleActionParameters =
            (ApplicationSecurityWafCustomRuleActionParameters) o;
    return Objects.equals(
            this.grpcStatusCode, applicationSecurityWafCustomRuleActionParameters.grpcStatusCode)
        && Objects.equals(this.location, applicationSecurityWafCustomRuleActionParameters.location)
        && Objects.equals(
            this.statusCode, applicationSecurityWafCustomRuleActionParameters.statusCode)
        && Objects.equals(this.type, applicationSecurityWafCustomRuleActionParameters.type)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityWafCustomRuleActionParameters.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(grpcStatusCode, location, statusCode, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityWafCustomRuleActionParameters {\n");
    sb.append("    grpcStatusCode: ").append(toIndentedString(grpcStatusCode)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    statusCode: ").append(toIndentedString(statusCode)).append("\n");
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
