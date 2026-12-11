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

/** The definition of the <code>VirusTotalAPIKey</code> object. */
@JsonPropertyOrder({
  VirusTotalAPIKeyUpdate.JSON_PROPERTY_API_KEY,
  VirusTotalAPIKeyUpdate.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class VirusTotalAPIKeyUpdate {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_API_KEY = "api_key";
  private VirusTotalAPIKeyUpdateApiKey apiKey;

  public static final String JSON_PROPERTY_TYPE = "type";
  private VirusTotalAPIKeyType type;

  public VirusTotalAPIKeyUpdate() {}

  @JsonCreator
  public VirusTotalAPIKeyUpdate(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) VirusTotalAPIKeyType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public VirusTotalAPIKeyUpdate apiKey(VirusTotalAPIKeyUpdateApiKey apiKey) {
    this.apiKey = apiKey;
    this.unparsed |= apiKey.unparsed;
    return this;
  }

  /**
   * The <code>VirusTotalAPIKeyUpdate</code> <code>api_key</code>.
   *
   * @return apiKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_API_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public VirusTotalAPIKeyUpdateApiKey getApiKey() {
    return apiKey;
  }

  public void setApiKey(VirusTotalAPIKeyUpdateApiKey apiKey) {
    this.apiKey = apiKey;
    if (apiKey != null) {
      this.unparsed |= apiKey.unparsed;
    }
  }

  public VirusTotalAPIKeyUpdate type(VirusTotalAPIKeyType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The definition of the <code>VirusTotalAPIKey</code> object.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public VirusTotalAPIKeyType getType() {
    return type;
  }

  public void setType(VirusTotalAPIKeyType type) {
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
   * @return VirusTotalAPIKeyUpdate
   */
  @JsonAnySetter
  public VirusTotalAPIKeyUpdate putAdditionalProperty(String key, Object value) {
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

  /** Return true if this VirusTotalAPIKeyUpdate object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VirusTotalAPIKeyUpdate virusTotalApiKeyUpdate = (VirusTotalAPIKeyUpdate) o;
    return Objects.equals(this.apiKey, virusTotalApiKeyUpdate.apiKey)
        && Objects.equals(this.type, virusTotalApiKeyUpdate.type)
        && Objects.equals(this.additionalProperties, virusTotalApiKeyUpdate.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiKey, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VirusTotalAPIKeyUpdate {\n");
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
