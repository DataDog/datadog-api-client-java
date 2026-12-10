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

/** The deployment's configuration at one phase of the run. */
@JsonPropertyOrder({
  GpuBenchmarkConfigCapture.JSON_PROPERTY_CAPTURED_AT,
  GpuBenchmarkConfigCapture.JSON_PROPERTY_ENGINE,
  GpuBenchmarkConfigCapture.JSON_PROPERTY_ENGINE_VERSION,
  GpuBenchmarkConfigCapture.JSON_PROPERTY_GROUPS,
  GpuBenchmarkConfigCapture.JSON_PROPERTY_MODEL,
  GpuBenchmarkConfigCapture.JSON_PROPERTY_STATUS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkConfigCapture {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CAPTURED_AT = "captured_at";
  private OffsetDateTime capturedAt;

  public static final String JSON_PROPERTY_ENGINE = "engine";
  private GpuBenchmarkInferenceEngine engine;

  public static final String JSON_PROPERTY_ENGINE_VERSION = "engine_version";
  private String engineVersion;

  public static final String JSON_PROPERTY_GROUPS = "groups";
  private List<GpuBenchmarkConfigGroup> groups = new ArrayList<>();

  public static final String JSON_PROPERTY_MODEL = "model";
  private String model;

  public static final String JSON_PROPERTY_STATUS = "status";
  private GpuBenchmarkConfigCaptureStatus status;

  public GpuBenchmarkConfigCapture() {}

  @JsonCreator
  public GpuBenchmarkConfigCapture(
      @JsonProperty(required = true, value = JSON_PROPERTY_CAPTURED_AT) OffsetDateTime capturedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENGINE)
          GpuBenchmarkInferenceEngine engine,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUPS)
          List<GpuBenchmarkConfigGroup> groups,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          GpuBenchmarkConfigCaptureStatus status) {
    this.capturedAt = capturedAt;
    this.engine = engine;
    this.unparsed |= !engine.isValid();
    this.groups = groups;
    for (GpuBenchmarkConfigGroup item : groups) {
      this.unparsed |= item.unparsed;
    }
    this.status = status;
    this.unparsed |= !status.isValid();
  }

  public GpuBenchmarkConfigCapture capturedAt(OffsetDateTime capturedAt) {
    this.capturedAt = capturedAt;
    return this;
  }

  /**
   * When the configuration was read.
   *
   * @return capturedAt
   */
  @JsonProperty(JSON_PROPERTY_CAPTURED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCapturedAt() {
    return capturedAt;
  }

  public void setCapturedAt(OffsetDateTime capturedAt) {
    this.capturedAt = capturedAt;
  }

  public GpuBenchmarkConfigCapture engine(GpuBenchmarkInferenceEngine engine) {
    this.engine = engine;
    this.unparsed |= !engine.isValid();
    return this;
  }

  /**
   * Inference engine of the deployment.
   *
   * @return engine
   */
  @JsonProperty(JSON_PROPERTY_ENGINE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkInferenceEngine getEngine() {
    return engine;
  }

  public void setEngine(GpuBenchmarkInferenceEngine engine) {
    if (!engine.isValid()) {
      this.unparsed = true;
    }
    this.engine = engine;
  }

  public GpuBenchmarkConfigCapture engineVersion(String engineVersion) {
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

  public GpuBenchmarkConfigCapture groups(List<GpuBenchmarkConfigGroup> groups) {
    this.groups = groups;
    for (GpuBenchmarkConfigGroup item : groups) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GpuBenchmarkConfigCapture addGroupsItem(GpuBenchmarkConfigGroup groupsItem) {
    this.groups.add(groupsItem);
    this.unparsed |= groupsItem.unparsed;
    return this;
  }

  /**
   * Groups of workers, by role.
   *
   * @return groups
   */
  @JsonProperty(JSON_PROPERTY_GROUPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GpuBenchmarkConfigGroup> getGroups() {
    return groups;
  }

  public void setGroups(List<GpuBenchmarkConfigGroup> groups) {
    this.groups = groups;
    if (groups != null) {
      for (GpuBenchmarkConfigGroup item : groups) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GpuBenchmarkConfigCapture model(String model) {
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

  public GpuBenchmarkConfigCapture status(GpuBenchmarkConfigCaptureStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Whether every source of the configuration was read: <code>complete</code>, <code>partial</code>
   * (a source could not be read) or <code>failed</code> (none could).
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkConfigCaptureStatus getStatus() {
    return status;
  }

  public void setStatus(GpuBenchmarkConfigCaptureStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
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
   * @return GpuBenchmarkConfigCapture
   */
  @JsonAnySetter
  public GpuBenchmarkConfigCapture putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkConfigCapture object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkConfigCapture gpuBenchmarkConfigCapture = (GpuBenchmarkConfigCapture) o;
    return Objects.equals(this.capturedAt, gpuBenchmarkConfigCapture.capturedAt)
        && Objects.equals(this.engine, gpuBenchmarkConfigCapture.engine)
        && Objects.equals(this.engineVersion, gpuBenchmarkConfigCapture.engineVersion)
        && Objects.equals(this.groups, gpuBenchmarkConfigCapture.groups)
        && Objects.equals(this.model, gpuBenchmarkConfigCapture.model)
        && Objects.equals(this.status, gpuBenchmarkConfigCapture.status)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkConfigCapture.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        capturedAt, engine, engineVersion, groups, model, status, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkConfigCapture {\n");
    sb.append("    capturedAt: ").append(toIndentedString(capturedAt)).append("\n");
    sb.append("    engine: ").append(toIndentedString(engine)).append("\n");
    sb.append("    engineVersion: ").append(toIndentedString(engineVersion)).append("\n");
    sb.append("    groups: ").append(toIndentedString(groups)).append("\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
