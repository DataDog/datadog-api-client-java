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

/** The attributes of an effective signal grouping strategy. */
@JsonPropertyOrder({
  SignalGroupingStrategyAttributes.JSON_PROPERTY_CONFIGURATION,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_CONFIGURATION_SCHEMA,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_CREATED_AT,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_CREATED_BY,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_DEFINITION,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_DESCRIPTION,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_LONG_DESCRIPTION,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_NAME,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_SPEC,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_STRATEGY_TYPE,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_UPDATED_AT,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_UPDATED_BY,
  SignalGroupingStrategyAttributes.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SignalGroupingStrategyAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONFIGURATION = "configuration";
  private SignalGroupingStrategyConfiguration configuration;

  public static final String JSON_PROPERTY_CONFIGURATION_SCHEMA = "configuration_schema";
  private Map<String, Object> configurationSchema = null;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_DEFINITION = "definition";
  private SignalGroupingStrategyDefinition definition;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_LONG_DESCRIPTION = "long_description";
  private String longDescription;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SPEC = "spec";
  private SignalGroupingStrategySpec spec;

  public static final String JSON_PROPERTY_STRATEGY_TYPE = "strategy_type";
  private SignalGroupingStrategyType strategyType;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_UPDATED_BY = "updated_by";
  private String updatedBy;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public SignalGroupingStrategyAttributes() {}

  @JsonCreator
  public SignalGroupingStrategyAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_DEFINITION)
          SignalGroupingStrategyDefinition definition,
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_LONG_DESCRIPTION) String longDescription,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_STRATEGY_TYPE)
          SignalGroupingStrategyType strategyType,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt) {
    this.createdAt = createdAt;
    this.definition = definition;
    this.unparsed |= definition.unparsed;
    this.description = description;
    this.longDescription = longDescription;
    this.name = name;
    this.strategyType = strategyType;
    this.unparsed |= !strategyType.isValid();
    this.updatedAt = updatedAt;
  }

  public SignalGroupingStrategyAttributes configuration(
      SignalGroupingStrategyConfiguration configuration) {
    this.configuration = configuration;
    this.unparsed |= configuration.unparsed;
    return this;
  }

  /**
   * The effective configuration applied to a strategy.
   *
   * @return configuration
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIGURATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SignalGroupingStrategyConfiguration getConfiguration() {
    return configuration;
  }

  public void setConfiguration(SignalGroupingStrategyConfiguration configuration) {
    this.configuration = configuration;
    if (configuration != null) {
      this.unparsed |= configuration.unparsed;
    }
  }

  public SignalGroupingStrategyAttributes configurationSchema(
      Map<String, Object> configurationSchema) {
    this.configurationSchema = configurationSchema;
    return this;
  }

  public SignalGroupingStrategyAttributes putConfigurationSchemaItem(
      String key, Object configurationSchemaItem) {
    if (this.configurationSchema == null) {
      this.configurationSchema = new HashMap<>();
    }
    this.configurationSchema.put(key, configurationSchemaItem);
    return this;
  }

  /**
   * An object in a strategy configuration or configuration schema.
   *
   * @return configurationSchema
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIGURATION_SCHEMA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getConfigurationSchema() {
    return configurationSchema;
  }

  public void setConfigurationSchema(Map<String, Object> configurationSchema) {
    this.configurationSchema = configurationSchema;
  }

  public SignalGroupingStrategyAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the strategy was created.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public SignalGroupingStrategyAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * The user who created the user-defined strategy.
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

  public SignalGroupingStrategyAttributes definition(SignalGroupingStrategyDefinition definition) {
    this.definition = definition;
    this.unparsed |= definition.unparsed;
    return this;
  }

  /**
   * The resolved strategy definition.
   *
   * @return definition
   */
  @JsonProperty(JSON_PROPERTY_DEFINITION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SignalGroupingStrategyDefinition getDefinition() {
    return definition;
  }

  public void setDefinition(SignalGroupingStrategyDefinition definition) {
    this.definition = definition;
    if (definition != null) {
      this.unparsed |= definition.unparsed;
    }
  }

  public SignalGroupingStrategyAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * A description of how the strategy groups related security signals.
   *
   * @return description
   */
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public SignalGroupingStrategyAttributes longDescription(String longDescription) {
    this.longDescription = longDescription;
    return this;
  }

  /**
   * A detailed description of how the strategy groups related security signals. May be empty when
   * the short description is enough.
   *
   * @return longDescription
   */
  @JsonProperty(JSON_PROPERTY_LONG_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLongDescription() {
    return longDescription;
  }

  public void setLongDescription(String longDescription) {
    this.longDescription = longDescription;
  }

  public SignalGroupingStrategyAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The strategy name.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public SignalGroupingStrategyAttributes spec(SignalGroupingStrategySpec spec) {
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

  public SignalGroupingStrategyAttributes strategyType(SignalGroupingStrategyType strategyType) {
    this.strategyType = strategyType;
    this.unparsed |= !strategyType.isValid();
    return this;
  }

  /**
   * The source of a signal grouping strategy.
   *
   * @return strategyType
   */
  @JsonProperty(JSON_PROPERTY_STRATEGY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SignalGroupingStrategyType getStrategyType() {
    return strategyType;
  }

  public void setStrategyType(SignalGroupingStrategyType strategyType) {
    if (!strategyType.isValid()) {
      this.unparsed = true;
    }
    this.strategyType = strategyType;
  }

  public SignalGroupingStrategyAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the strategy was last updated.
   *
   * @return updatedAt
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public SignalGroupingStrategyAttributes updatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  /**
   * The user who last updated the user-defined strategy.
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

  public SignalGroupingStrategyAttributes version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * The stored strategy version, when the strategy is user-defined. minimum: 1 maximum: 2147483647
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
   * @return SignalGroupingStrategyAttributes
   */
  @JsonAnySetter
  public SignalGroupingStrategyAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SignalGroupingStrategyAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignalGroupingStrategyAttributes signalGroupingStrategyAttributes =
        (SignalGroupingStrategyAttributes) o;
    return Objects.equals(this.configuration, signalGroupingStrategyAttributes.configuration)
        && Objects.equals(
            this.configurationSchema, signalGroupingStrategyAttributes.configurationSchema)
        && Objects.equals(this.createdAt, signalGroupingStrategyAttributes.createdAt)
        && Objects.equals(this.createdBy, signalGroupingStrategyAttributes.createdBy)
        && Objects.equals(this.definition, signalGroupingStrategyAttributes.definition)
        && Objects.equals(this.description, signalGroupingStrategyAttributes.description)
        && Objects.equals(this.longDescription, signalGroupingStrategyAttributes.longDescription)
        && Objects.equals(this.name, signalGroupingStrategyAttributes.name)
        && Objects.equals(this.spec, signalGroupingStrategyAttributes.spec)
        && Objects.equals(this.strategyType, signalGroupingStrategyAttributes.strategyType)
        && Objects.equals(this.updatedAt, signalGroupingStrategyAttributes.updatedAt)
        && Objects.equals(this.updatedBy, signalGroupingStrategyAttributes.updatedBy)
        && Objects.equals(this.version, signalGroupingStrategyAttributes.version)
        && Objects.equals(
            this.additionalProperties, signalGroupingStrategyAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        configuration,
        configurationSchema,
        createdAt,
        createdBy,
        definition,
        description,
        longDescription,
        name,
        spec,
        strategyType,
        updatedAt,
        updatedBy,
        version,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignalGroupingStrategyAttributes {\n");
    sb.append("    configuration: ").append(toIndentedString(configuration)).append("\n");
    sb.append("    configurationSchema: ")
        .append(toIndentedString(configurationSchema))
        .append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    definition: ").append(toIndentedString(definition)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    longDescription: ").append(toIndentedString(longDescription)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    spec: ").append(toIndentedString(spec)).append("\n");
    sb.append("    strategyType: ").append(toIndentedString(strategyType)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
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
