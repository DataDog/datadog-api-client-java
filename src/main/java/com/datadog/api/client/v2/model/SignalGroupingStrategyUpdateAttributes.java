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

/**
 * The attributes of a user-defined strategy to update. At least one of <code>name</code>, <code>
 * description</code> or <code>spec</code> is required. <code>spec</code> replaces the stored spec
 * as a whole. The API rejects explicit <code>null</code> values for <code>strategy_type</code>,
 * <code>name</code>, <code>description</code>, <code>spec</code>, <code>spec.related</code> and
 * <code>spec.related.lookback</code>. <code>definition</code> is read-only, and sending it returns
 * a 400 <code>invalid_field</code> error.
 */
@JsonPropertyOrder({
  SignalGroupingStrategyUpdateAttributes.JSON_PROPERTY_DESCRIPTION,
  SignalGroupingStrategyUpdateAttributes.JSON_PROPERTY_NAME,
  SignalGroupingStrategyUpdateAttributes.JSON_PROPERTY_SPEC,
  SignalGroupingStrategyUpdateAttributes.JSON_PROPERTY_STRATEGY_TYPE,
  SignalGroupingStrategyUpdateAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SPEC = "spec";
  private SignalGroupingStrategySpec spec;

  public static final String JSON_PROPERTY_STRATEGY_TYPE = "strategy_type";
  private SignalGroupingUserDefinedStrategyType strategyType;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SignalGroupingStrategyUpdateAttributes() {}

  @JsonCreator
  public SignalGroupingStrategyUpdateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.version = version;
  }

  public SignalGroupingStrategyUpdateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * A description of how the strategy groups related security signals. Leading and trailing spaces
   * are removed.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public SignalGroupingStrategyUpdateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The strategy name. Leading and trailing spaces are removed.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public SignalGroupingStrategyUpdateAttributes spec(SignalGroupingStrategySpec spec) {
    this.spec = spec;
    this.unparsed |= spec.unparsed;
    return this;
  }

  /**
   * The definition of a user-defined strategy, as written by the user.
   *
   * @return spec
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SPEC)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SignalGroupingStrategySpec getSpec() {
    return spec;
  }

  public void setSpec(SignalGroupingStrategySpec spec) {
    this.spec = spec;
    if (spec != null) {
      this.unparsed |= spec.unparsed;
    }
  }

  public SignalGroupingStrategyUpdateAttributes strategyType(
      SignalGroupingUserDefinedStrategyType strategyType) {
    this.strategyType = strategyType;
    this.unparsed |= !strategyType.isValid();
    return this;
  }

  /**
   * The strategy type. Only <code>user_defined</code> is accepted.
   *
   * @return strategyType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STRATEGY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SignalGroupingUserDefinedStrategyType getStrategyType() {
    return strategyType;
  }

  public void setStrategyType(SignalGroupingUserDefinedStrategyType strategyType) {
    if (!strategyType.isValid()) {
      this.unparsed = true;
    }
    this.strategyType = strategyType;
  }

  public SignalGroupingStrategyUpdateAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The current stored strategy version. minimum: 1 maximum: 2147483647
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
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
   * @return SignalGroupingStrategyUpdateAttributes
   */
  @JsonAnySetter
  public SignalGroupingStrategyUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SignalGroupingStrategyUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyUpdateAttributes signalGroupingStrategyUpdateAttributes =
        (SignalGroupingStrategyUpdateAttributes) o;
    return Objects.equals(this.description, signalGroupingStrategyUpdateAttributes.description)
        && Objects.equals(this.name, signalGroupingStrategyUpdateAttributes.name)
        && Objects.equals(this.spec, signalGroupingStrategyUpdateAttributes.spec)
        && Objects.equals(this.strategyType, signalGroupingStrategyUpdateAttributes.strategyType)
        && Objects.equals(this.version, signalGroupingStrategyUpdateAttributes.version)
        && Objects.equals(
            this.additionalProperties, signalGroupingStrategyUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, name, spec, strategyType, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyUpdateAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
    sb.append("    strategyType: ").append(toIndentedString(strategyType)).append("\n");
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
