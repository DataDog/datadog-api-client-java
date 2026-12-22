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

/** The definition of the <code>OktaAPIToken</code> object. */
@JsonPropertyOrder({
  OktaAPITokenUpdate.JSON_PROPERTY_API_TOKEN,
  OktaAPITokenUpdate.JSON_PROPERTY_DOMAIN,
  OktaAPITokenUpdate.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class OktaAPITokenUpdate {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_TOKEN = "api_token";
  private OktaAPITokenUpdateApiToken apiToken;

  public static final String JSON_PROPERTY_DOMAIN = "domain";
  private OktaAPITokenUpdateDomain domain;

  public static final String JSON_PROPERTY_TYPE = "type";
  private OktaAPITokenType type;

  public OktaAPITokenUpdate() {}

  @JsonCreator
  public OktaAPITokenUpdate(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) OktaAPITokenType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public OktaAPITokenUpdate apiToken(OktaAPITokenUpdateApiToken apiToken) {
    this.apiToken = apiToken;
    this.unparsed |= apiToken.unparsed;
    return this;
  }

  /**
   * Your <a href="https://developer.okta.com/docs/guides/create-an-api-token/main/">Okta API
   * token</a>. Note: don't provide the <code>SSWS</code> prefix.
   *
   * @return apiToken
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_API_TOKEN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OktaAPITokenUpdateApiToken getApiToken() {
    return apiToken;
  }

  public void setApiToken(OktaAPITokenUpdateApiToken apiToken) {
    this.apiToken = apiToken;
    if (apiToken != null) {
      this.unparsed |= apiToken.unparsed;
    }
  }

  public OktaAPITokenUpdate domain(OktaAPITokenUpdateDomain domain) {
    this.domain = domain;
    this.unparsed |= domain.unparsed;
    return this;
  }

  /**
   * <a href="https://developer.okta.com/docs/guides/find-your-domain/main/">Locate the domain</a>
   * associated with your Okta organization (e.g., <code>example.okta.com</code>)
   *
   * @return domain
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DOMAIN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OktaAPITokenUpdateDomain getDomain() {
    return domain;
  }

  public void setDomain(OktaAPITokenUpdateDomain domain) {
    this.domain = domain;
    if (domain != null) {
      this.unparsed |= domain.unparsed;
    }
  }

  public OktaAPITokenUpdate type(OktaAPITokenType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The definition of the <code>OktaAPIToken</code> object.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OktaAPITokenType getType() {
    return type;
  }

  public void setType(OktaAPITokenType type) {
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
   * @return OktaAPITokenUpdate
   */
  @JsonAnySetter
  public OktaAPITokenUpdate putAdditionalProperty(String key, Object value) {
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

  /** Return true if this OktaAPITokenUpdate object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OktaAPITokenUpdate oktaApiTokenUpdate = (OktaAPITokenUpdate) o;
    return Objects.equals(this.apiToken, oktaApiTokenUpdate.apiToken)
        && Objects.equals(this.domain, oktaApiTokenUpdate.domain)
        && Objects.equals(this.type, oktaApiTokenUpdate.type)
        && Objects.equals(this.additionalProperties, oktaApiTokenUpdate.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiToken, domain, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OktaAPITokenUpdate {\n");
    sb.append("    apiToken: ").append(toIndentedString(apiToken)).append("\n");
    sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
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
