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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** How a hosted endpoint was configured during the run. */
@JsonPropertyOrder({
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_CAPTURED_AT,
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_ENGINE,
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_ENGINE_VERSION,
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_GROUPS,
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_MODEL,
  GpuBenchmarkEndpointConfigAttributes.JSON_PROPERTY_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkEndpointConfigAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CAPTURED_AT = "captured_at";
  private OffsetDateTime capturedAt;

  public static final String JSON_PROPERTY_ENGINE = "engine";
  private GpuBenchmarkInferenceEngine engine;

  public static final String JSON_PROPERTY_ENGINE_VERSION = "engine_version";
  private String engineVersion;

  public static final String JSON_PROPERTY_GROUPS = "groups";
  private List<GpuBenchmarkEndpointConfigGroup> groups = new ArrayList<>();

  public static final String JSON_PROPERTY_MODEL = "model";
  private String model;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private GpuBenchmarkEndpointConfigSource source;

  public GpuBenchmarkEndpointConfigAttributes() {}

  @JsonCreator
  public GpuBenchmarkEndpointConfigAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUPS)
          List<GpuBenchmarkEndpointConfigGroup> groups,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          GpuBenchmarkEndpointConfigSource source) {
    this.groups = groups;
    for (GpuBenchmarkEndpointConfigGroup item : groups) {
      this.unparsed |= item.unparsed;
    }
    this.source = source;
    this.unparsed |= !source.isValid();
  }

  public GpuBenchmarkEndpointConfigAttributes capturedAt(OffsetDateTime capturedAt) {
    this.capturedAt = capturedAt;
    return this;
  }

  /**
   * When the configuration was read. Defaults to when it is declared.
   *
   * @return capturedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CAPTURED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCapturedAt() {
    return capturedAt;
  }

  public void setCapturedAt(OffsetDateTime capturedAt) {
    this.capturedAt = capturedAt;
  }

  public GpuBenchmarkEndpointConfigAttributes engine(GpuBenchmarkInferenceEngine engine) {
    this.engine = engine;
    this.unparsed |= !engine.isValid();
    return this;
  }

  /**
   * Inference engine of the deployment.
   *
   * @return engine
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENGINE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkInferenceEngine getEngine() {
    return engine;
  }

  public void setEngine(GpuBenchmarkInferenceEngine engine) {
    if (!engine.isValid()) {
      this.unparsed = true;
    }
    this.engine = engine;
  }

  public GpuBenchmarkEndpointConfigAttributes engineVersion(String engineVersion) {
    this.engineVersion = engineVersion;
    return this;
  }

  /**
   * Version of the engine.
   *
   * @return engineVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENGINE_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEngineVersion() {
    return engineVersion;
  }

  public void setEngineVersion(String engineVersion) {
    this.engineVersion = engineVersion;
  }

  public GpuBenchmarkEndpointConfigAttributes groups(List<GpuBenchmarkEndpointConfigGroup> groups) {
    this.groups = groups;
    for (GpuBenchmarkEndpointConfigGroup item : groups) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkEndpointConfigAttributes addGroupsItem(
      GpuBenchmarkEndpointConfigGroup groupsItem) {
    this.groups.add(groupsItem);
    this.unparsed |= groupsItem.unparsed;
    return this;
  }

  /**
   * Groups of workers, by role, each role at most once.
   *
   * @return groups
   */
  @JsonProperty(JSON_PROPERTY_GROUPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkEndpointConfigGroup> getGroups() {
    return groups;
  }

  public void setGroups(List<GpuBenchmarkEndpointConfigGroup> groups) {
    this.groups = groups;
    if (groups != null) {
      for (GpuBenchmarkEndpointConfigGroup item : groups) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkEndpointConfigAttributes model(String model) {
    this.model = model;
    return this;
  }

  /**
   * Model served.
   *
   * @return model
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getModel() {
    return model;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public GpuBenchmarkEndpointConfigAttributes source(GpuBenchmarkEndpointConfigSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Where the declared configuration came from: written by hand (<code>declared</code>), or read
   * from the Baseten API (<code>baseten_api</code>).
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkEndpointConfigSource getSource() {
    return source;
  }

  public void setSource(GpuBenchmarkEndpointConfigSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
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
   * @return GpuBenchmarkEndpointConfigAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkEndpointConfigAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkEndpointConfigAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkEndpointConfigAttributes gpuBenchmarkEndpointConfigAttributes =
        (GpuBenchmarkEndpointConfigAttributes) o;
    return Objects.equals(this.capturedAt, gpuBenchmarkEndpointConfigAttributes.capturedAt)
        && Objects.equals(this.engine, gpuBenchmarkEndpointConfigAttributes.engine)
        && Objects.equals(this.engineVersion, gpuBenchmarkEndpointConfigAttributes.engineVersion)
        && Objects.equals(this.groups, gpuBenchmarkEndpointConfigAttributes.groups)
        && Objects.equals(this.model, gpuBenchmarkEndpointConfigAttributes.model)
        && Objects.equals(this.source, gpuBenchmarkEndpointConfigAttributes.source)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkEndpointConfigAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        capturedAt, engine, engineVersion, groups, model, source, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkEndpointConfigAttributes {\n");
    sb.append("    capturedAt: ").append(toIndentedString(capturedAt)).append("\n");
    sb.append("    engine: ").append(toIndentedString(engine)).append("\n");
    sb.append("    engineVersion: ").append(toIndentedString(engineVersion)).append("\n");
    sb.append("    groups: ").append(toIndentedString(groups)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
