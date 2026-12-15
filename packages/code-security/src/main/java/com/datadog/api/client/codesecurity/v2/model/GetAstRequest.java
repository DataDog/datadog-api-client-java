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

/** The request payload for parsing source code into an abstract syntax tree. */
@JsonPropertyOrder({
  GetAstRequest.JSON_PROPERTY__AUTHENTICATION_TOKEN,
  GetAstRequest.JSON_PROPERTY_DATA
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GetAstRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY__AUTHENTICATION_TOKEN = "_authentication_token";
  private String AuthenticationToken;

  public static final String JSON_PROPERTY_DATA = "data";
  private GetAstRequestData data;

  public GetAstRequest() {}

  @JsonCreator
  public GetAstRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA) GetAstRequestData data) {
    this.data = data;
    this.unparsed |= data.unparsed;
  }

  public GetAstRequest AuthenticationToken(String AuthenticationToken) {
    this.AuthenticationToken = AuthenticationToken;
    return this;
  }

  /**
   * CSRF token for security, sent by browser-based clients. Ignored by the API when absent.
   *
   * @return AuthenticationToken
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY__AUTHENTICATION_TOKEN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAuthenticationToken() {
    return AuthenticationToken;
  }

  public void setAuthenticationToken(String AuthenticationToken) {
    this.AuthenticationToken = AuthenticationToken;
  }

  public GetAstRequest data(GetAstRequestData data) {
    this.data = data;
    this.unparsed |= data.unparsed;
    return this;
  }

  /**
   * The primary data object in the get-AST request.
   *
   * @return data
   */
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GetAstRequestData getData() {
    return data;
  }

  public void setData(GetAstRequestData data) {
    this.data = data;
    if (data != null) {
      this.unparsed |= data.unparsed;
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
   * @return GetAstRequest
   */
  @JsonAnySetter
  public GetAstRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GetAstRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetAstRequest getAstRequest = (GetAstRequest) o;
    return Objects.equals(this.AuthenticationToken, getAstRequest.AuthenticationToken)
        && Objects.equals(this.data, getAstRequest.data)
        && Objects.equals(this.additionalProperties, getAstRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(AuthenticationToken, data, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetAstRequest {\n");
    sb.append("    AuthenticationToken: ")
        .append(toIndentedString(AuthenticationToken))
        .append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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
