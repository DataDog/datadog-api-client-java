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
 * A setting of the deployment's start capture (<code>deployment_config.start</code>) that differs
 * between the two runs.
 */
@JsonPropertyOrder({
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_FIELD,
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_FROM,
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_FROM_SOURCE,
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_ROLE,
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_TO,
  GpuBenchmarkDeploymentSettingDiff.JSON_PROPERTY_TO_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDeploymentSettingDiff {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIELD = "field";
  private String field;

  public static final String JSON_PROPERTY_FROM = "from";
  private String from;

  public static final String JSON_PROPERTY_FROM_SOURCE = "from_source";
  private String fromSource;

  public static final String JSON_PROPERTY_ROLE = "role";
  private String role;

  public static final String JSON_PROPERTY_TO = "to";
  private String to;

  public static final String JSON_PROPERTY_TO_SOURCE = "to_source";
  private String toSource;

  public GpuBenchmarkDeploymentSettingDiff() {}

  @JsonCreator
  public GpuBenchmarkDeploymentSettingDiff(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIELD) String field,
      @JsonProperty(required = true, value = JSON_PROPERTY_FROM) String from,
      @JsonProperty(required = true, value = JSON_PROPERTY_TO) String to) {
    this.field = field;
    this.from = from;
    this.to = to;
  }

  public GpuBenchmarkDeploymentSettingDiff field(String field) {
    this.field = field;
    return this;
  }

  /**
   * <code>engine</code>, <code>engine_version</code>, <code>model</code>, a group field such as
   * <code>tensor_parallel</code>, or <code>settings.&lt;name&gt;</code> for an engine setting.
   *
   * @return field
   */
  @JsonProperty(JSON_PROPERTY_FIELD)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getField() {
    return field;
  }

  public void setField(String field) {
    this.field = field;
  }

  public GpuBenchmarkDeploymentSettingDiff from(String from) {
    this.from = from;
    return this;
  }

  /**
   * The value of the run compared with, empty when it was not reported.
   *
   * @return from
   */
  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFrom() {
    return from;
  }

  public void setFrom(String from) {
    this.from = from;
  }

  public GpuBenchmarkDeploymentSettingDiff fromSource(String fromSource) {
    this.fromSource = fromSource;
    return this;
  }

  /**
   * Where the engine setting of the run compared with was read: <code>manifest</code>, <code>
   * metrics</code>, <code>endpoint</code>, <code>declared</code> or <code>baseten_api</code>.
   *
   * @return fromSource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FROM_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFromSource() {
    return fromSource;
  }

  public void setFromSource(String fromSource) {
    this.fromSource = fromSource;
  }

  public GpuBenchmarkDeploymentSettingDiff role(String role) {
    this.role = role;
    return this;
  }

  /**
   * The group's role, matched between the runs. Omitted for the capture's own fields.
   *
   * @return role
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRole() {
    return role;
  }

  public void setRole(String role) {
    this.role = role;
  }

  public GpuBenchmarkDeploymentSettingDiff to(String to) {
    this.to = to;
    return this;
  }

  /**
   * The value of the run, empty when it was not reported.
   *
   * @return to
   */
  @JsonProperty(JSON_PROPERTY_TO)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTo() {
    return to;
  }

  public void setTo(String to) {
    this.to = to;
  }

  public GpuBenchmarkDeploymentSettingDiff toSource(String toSource) {
    this.toSource = toSource;
    return this;
  }

  /**
   * Where the engine setting of the run was read.
   *
   * @return toSource
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TO_SOURCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getToSource() {
    return toSource;
  }

  public void setToSource(String toSource) {
    this.toSource = toSource;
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
   * @return GpuBenchmarkDeploymentSettingDiff
   */
  @JsonAnySetter
  public GpuBenchmarkDeploymentSettingDiff putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDeploymentSettingDiff object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDeploymentSettingDiff gpuBenchmarkDeploymentSettingDiff =
        (GpuBenchmarkDeploymentSettingDiff) o;
    return Objects.equals(this.field, gpuBenchmarkDeploymentSettingDiff.field)
        && Objects.equals(this.from, gpuBenchmarkDeploymentSettingDiff.from)
        && Objects.equals(this.fromSource, gpuBenchmarkDeploymentSettingDiff.fromSource)
        && Objects.equals(this.role, gpuBenchmarkDeploymentSettingDiff.role)
        && Objects.equals(this.to, gpuBenchmarkDeploymentSettingDiff.to)
        && Objects.equals(this.toSource, gpuBenchmarkDeploymentSettingDiff.toSource)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkDeploymentSettingDiff.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, from, fromSource, role, to, toSource, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDeploymentSettingDiff {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    fromSource: ").append(toIndentedString(fromSource)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    toSource: ").append(toIndentedString(toSource)).append("\n");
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
