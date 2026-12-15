/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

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

/** The definition of the <code>AnthropicAPIKey</code> object. */
@JsonPropertyOrder({AnthropicAPIKey.JSON_PROPERTY_API_TOKEN, AnthropicAPIKey.JSON_PROPERTY_TYPE})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AnthropicAPIKey {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_TOKEN = "api_token";
  private AnthropicAPIKeyApiToken apiToken;

  public static final String JSON_PROPERTY_TYPE = "type";
  private AnthropicAPIKeyType type;

  public AnthropicAPIKey() {}

  @JsonCreator
  public AnthropicAPIKey(
      @JsonProperty(required = true, value = JSON_PROPERTY_API_TOKEN)
          AnthropicAPIKeyApiToken apiToken,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) AnthropicAPIKeyType type) {
    this.apiToken = apiToken;
    this.unparsed |= apiToken.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public AnthropicAPIKey apiToken(AnthropicAPIKeyApiToken apiToken) {
    this.apiToken = apiToken;
    this.unparsed |= apiToken.unparsed;
    return this;
  }

  /**
   * The <code>AnthropicAPIKey</code> <code>api_token</code>.
   *
   * @return apiToken
   */
  @JsonProperty(JSON_PROPERTY_API_TOKEN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnthropicAPIKeyApiToken getApiToken() {
    return apiToken;
  }

  public void setApiToken(AnthropicAPIKeyApiToken apiToken) {
    this.apiToken = apiToken;
    if (apiToken != null) {
      this.unparsed |= apiToken.unparsed;
    }
  }

  public AnthropicAPIKey type(AnthropicAPIKeyType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The definition of the <code>AnthropicAPIKey</code> object.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public AnthropicAPIKeyType getType() {
    return type;
  }

  public void setType(AnthropicAPIKeyType type) {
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
   * @return AnthropicAPIKey
   */
  @JsonAnySetter
  public AnthropicAPIKey putAdditionalProperty(String key, Object value) {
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

  /** Return true if this AnthropicAPIKey object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AnthropicAPIKey anthropicApiKey = (AnthropicAPIKey) o;
    return Objects.equals(this.apiToken, anthropicApiKey.apiToken)
        && Objects.equals(this.type, anthropicApiKey.type)
        && Objects.equals(this.additionalProperties, anthropicApiKey.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiToken, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AnthropicAPIKey {\n");
    sb.append("    apiToken: ").append(toIndentedString(apiToken)).append("\n");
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
