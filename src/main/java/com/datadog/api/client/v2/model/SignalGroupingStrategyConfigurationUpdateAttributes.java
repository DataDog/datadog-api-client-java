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

/** Values used to create or update a stored strategy configuration. */
@JsonPropertyOrder({
  SignalGroupingStrategyConfigurationUpdateAttributes.JSON_PROPERTY_VALUES,
  SignalGroupingStrategyConfigurationUpdateAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyConfigurationUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_VALUES = "values";
  private Map<String, Object> values = new HashMap<String, Object>();

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SignalGroupingStrategyConfigurationUpdateAttributes() {}

  @JsonCreator
  public SignalGroupingStrategyConfigurationUpdateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUES) Map<String, Object> values) {
    this.values = values;
  }

  public SignalGroupingStrategyConfigurationUpdateAttributes values(Map<String, Object> values) {
    this.values = values;
    return this;
  }

  public SignalGroupingStrategyConfigurationUpdateAttributes putValuesItem(
      String key, Object valuesItem) {
    this.values.put(key, valuesItem);
    return this;
  }

  /**
   * An object in a strategy configuration or configuration schema.
   *
   * @return values
   */
  @JsonProperty(JSON_PROPERTY_VALUES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Object> getValues() {
    return values;
  }

  public void setValues(Map<String, Object> values) {
    this.values = values;
  }

  public SignalGroupingStrategyConfigurationUpdateAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The current stored configuration version. Omit it to create the configuration, and send it to
   * update the configuration. The API returns a 409 <code>version_conflict</code> error if it is
   * omitted while a configuration exists, or if it does not match the stored version. minimum: 1
   * maximum: 2147483647
   *
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getVersion() {
    return version;
  }

  public void setVersion(Long version) {
    this.version = version;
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
   * @return SignalGroupingStrategyConfigurationUpdateAttributes
   */
  @JsonAnySetter
  public SignalGroupingStrategyConfigurationUpdateAttributes putAdditionalProperty(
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
   * Return true if this SignalGroupingStrategyConfigurationUpdateAttributes object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyConfigurationUpdateAttributes
        signalGroupingStrategyConfigurationUpdateAttributes =
            (SignalGroupingStrategyConfigurationUpdateAttributes) o;
    return Objects.equals(this.values, signalGroupingStrategyConfigurationUpdateAttributes.values)
        && Objects.equals(this.version, signalGroupingStrategyConfigurationUpdateAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            signalGroupingStrategyConfigurationUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(values, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyConfigurationUpdateAttributes {\n");
    sb.append("    values: ").append(toIndentedString(values)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
