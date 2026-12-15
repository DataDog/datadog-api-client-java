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

/** The definition of the <code>StatsigAPIKey</code> object. */
@JsonPropertyOrder({StatsigAPIKey.JSON_PROPERTY_API_KEY, StatsigAPIKey.JSON_PROPERTY_TYPE})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class StatsigAPIKey {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_KEY = "api_key";
  private StatsigAPIKeyApiKey apiKey;

  public static final String JSON_PROPERTY_TYPE = "type";
  private StatsigAPIKeyType type;

  public StatsigAPIKey() {}

  @JsonCreator
  public StatsigAPIKey(
      @JsonProperty(required = true, value = JSON_PROPERTY_API_KEY) StatsigAPIKeyApiKey apiKey,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) StatsigAPIKeyType type) {
    this.apiKey = apiKey;
    this.unparsed |= apiKey.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public StatsigAPIKey apiKey(StatsigAPIKeyApiKey apiKey) {
    this.apiKey = apiKey;
    this.unparsed |= apiKey.unparsed;
    return this;
  }

  /**
   * The <code>StatsigAPIKey</code> <code>api_key</code>.
   *
   * @return apiKey
   */
  @JsonProperty(JSON_PROPERTY_API_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public StatsigAPIKeyApiKey getApiKey() {
    return apiKey;
  }

  public void setApiKey(StatsigAPIKeyApiKey apiKey) {
    this.apiKey = apiKey;
    if (apiKey != null) {
      this.unparsed |= apiKey.unparsed;
    }
  }

  public StatsigAPIKey type(StatsigAPIKeyType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The definition of the <code>StatsigAPIKey</code> object.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public StatsigAPIKeyType getType() {
    return type;
  }

  public void setType(StatsigAPIKeyType type) {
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
   * @return StatsigAPIKey
   */
  @JsonAnySetter
  public StatsigAPIKey putAdditionalProperty(String key, Object value) {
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

  /** Return true if this StatsigAPIKey object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    StatsigAPIKey statsigApiKey = (StatsigAPIKey) o;
    return Objects.equals(this.apiKey, statsigApiKey.apiKey)
        && Objects.equals(this.type, statsigApiKey.type)
        && Objects.equals(this.additionalProperties, statsigApiKey.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiKey, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class StatsigAPIKey {\n");
    sb.append("    apiKey: ").append(toIndentedString(apiKey)).append("\n");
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
