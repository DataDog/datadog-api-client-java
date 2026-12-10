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
 * One of the engine's other settings: an argument, an engine environment variable (named <code>
 * env.&lt;NAME&gt;</code>), or a value the engine reported.
 */
@JsonPropertyOrder({
  GpuBenchmarkConfigSetting.JSON_PROPERTY_NAME,
  GpuBenchmarkConfigSetting.JSON_PROPERTY_SOURCE,
  GpuBenchmarkConfigSetting.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkConfigSetting {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkConfigSettingSource source;

  public static final String JSON_PROPERTY_VALUE = "value";
  private String value;

  public GpuBenchmarkConfigSetting() {}

  @JsonCreator
  public GpuBenchmarkConfigSetting(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          GpuBenchmarkConfigSettingSource source,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUE) String value) {
    this.name = name;
    this.source = source;
    this.unparsed |= !source.isValid();
    this.value = value;
  }

  public GpuBenchmarkConfigSetting name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the setting.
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

  public GpuBenchmarkConfigSetting source(GpuBenchmarkConfigSettingSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Where a setting was read: the deployment's manifest, its metrics, or its endpoint; or, for a
   * configuration the client declared, <code>declared</code> or <code>baseten_api</code> (read from
   * the Baseten API).
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkConfigSettingSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkConfigSettingSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public GpuBenchmarkConfigSetting value(String value) {
    this.value = value;
    return this;
  }

  /**
   * Value of the setting.
   *
   * @return value
   */
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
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
   * @return GpuBenchmarkConfigSetting
   */
  @JsonAnySetter
  public GpuBenchmarkConfigSetting putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkConfigSetting object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkConfigSetting gpuBenchmarkConfigSetting = (GpuBenchmarkConfigSetting) o;
    return Objects.equals(this.name, gpuBenchmarkConfigSetting.name)
        && Objects.equals(this.source, gpuBenchmarkConfigSetting.source)
        && Objects.equals(this.value, gpuBenchmarkConfigSetting.value)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkConfigSetting.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, source, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkConfigSetting {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
