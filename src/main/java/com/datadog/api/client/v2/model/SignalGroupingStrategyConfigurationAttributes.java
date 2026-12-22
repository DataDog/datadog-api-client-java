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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** The effective strategy configuration and the schema that validates it. */
@JsonPropertyOrder({
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_CONFIGURATION_SCHEMA,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_CREATED_AT,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_CREATED_BY,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_DEFAULT,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_UPDATED_AT,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_UPDATED_BY,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_VALUES,
  SignalGroupingStrategyConfigurationAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyConfigurationAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONFIGURATION_SCHEMA = "configuration_schema";
  private Map<String, Object> configurationSchema = new HashMap<String, Object>();

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DEFAULT = "default";
  private Boolean _default;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_VALUES = "values";
  private Map<String, Object> values = new HashMap<String, Object>();

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SignalGroupingStrategyConfigurationAttributes() {}

  @JsonCreator
  public SignalGroupingStrategyConfigurationAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONFIGURATION_SCHEMA)
          Map<String, Object> configurationSchema,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEFAULT) Boolean _default,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUES) Map<String, Object> values) {
    this.configurationSchema = configurationSchema;
    this._default = _default;
    this.values = values;
  }

  public SignalGroupingStrategyConfigurationAttributes configurationSchema(
      Map<String, Object> configurationSchema) {
    this.configurationSchema = configurationSchema;
    return this;
  }

  public SignalGroupingStrategyConfigurationAttributes putConfigurationSchemaItem(
      String key, Object configurationSchemaItem) {
    this.configurationSchema.put(key, configurationSchemaItem);
    return this;
  }

  /**
   * An object in a strategy configuration or configuration schema.
   *
   * @return configurationSchema
   */
  @JsonProperty(JSON_PROPERTY_CONFIGURATION_SCHEMA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Object> getConfigurationSchema() {
    return configurationSchema;
  }

  public void setConfigurationSchema(Map<String, Object> configurationSchema) {
    this.configurationSchema = configurationSchema;
  }

  public SignalGroupingStrategyConfigurationAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the stored configuration was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public SignalGroupingStrategyConfigurationAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * The user who created the stored configuration.
   *
   * @return createdBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public SignalGroupingStrategyConfigurationAttributes _default(Boolean _default) {
    this._default = _default;
    return this;
  }

  /**
   * Whether the strategy uses its default configuration values.
   *
   * @return _default
   */
  @JsonProperty(JSON_PROPERTY_DEFAULT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getDefault() {
    return _default;
  }

  public void setDefault(Boolean _default) {
    this._default = _default;
  }

  public SignalGroupingStrategyConfigurationAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the stored configuration was last updated.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public SignalGroupingStrategyConfigurationAttributes updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  /**
   * The user who last updated the stored configuration.
   *
   * @return updatedBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
  }

  public SignalGroupingStrategyConfigurationAttributes values(Map<String, Object> values) {
    this.values = values;
    return this;
  }

  public SignalGroupingStrategyConfigurationAttributes putValuesItem(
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

  public SignalGroupingStrategyConfigurationAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The stored configuration version, when an organization has customized the strategy. minimum: 1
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
   * @return SignalGroupingStrategyConfigurationAttributes
   */
  @JsonAnySetter
  public SignalGroupingStrategyConfigurationAttributes putAdditionalProperty(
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

  /** Return true if this SignalGroupingStrategyConfigurationAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyConfigurationAttributes signalGroupingStrategyConfigurationAttributes =
        (SignalGroupingStrategyConfigurationAttributes) o;
    return Objects.equals(
            this.configurationSchema,
            signalGroupingStrategyConfigurationAttributes.configurationSchema)
        && Objects.equals(this.createdAt, signalGroupingStrategyConfigurationAttributes.createdAt)
        && Objects.equals(this.createdBy, signalGroupingStrategyConfigurationAttributes.createdBy)
        && Objects.equals(this._default, signalGroupingStrategyConfigurationAttributes._default)
        && Objects.equals(this.updatedAt, signalGroupingStrategyConfigurationAttributes.updatedAt)
        && Objects.equals(this.updatedBy, signalGroupingStrategyConfigurationAttributes.updatedBy)
        && Objects.equals(this.values, signalGroupingStrategyConfigurationAttributes.values)
        && Objects.equals(this.version, signalGroupingStrategyConfigurationAttributes.version)
        && Objects.equals(
            this.additionalProperties,
            signalGroupingStrategyConfigurationAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        configurationSchema,
        createdAt,
        createdBy,
        _default,
        updatedAt,
        updatedBy,
        values,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyConfigurationAttributes {\n");
    sb.append("    configurationSchema: ")
        .append(toIndentedString(configurationSchema))
        .append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    _default: ").append(toIndentedString(_default)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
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
