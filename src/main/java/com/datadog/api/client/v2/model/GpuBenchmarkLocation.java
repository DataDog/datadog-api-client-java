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
import java.util.UUID;

/** Where runs execute. Part of the run definition. */
@JsonPropertyOrder({
  GpuBenchmarkLocation.JSON_PROPERTY_ORCH_CLUSTER_ID,
  GpuBenchmarkLocation.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkLocation {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ORCH_CLUSTER_ID = "orch_cluster_id";
  private UUID orchClusterId;

  public static final String JSON_PROPERTY_TYPE = "type";
  private GpuBenchmarkLocationType type = GpuBenchmarkLocationType.DATADOG;

  public GpuBenchmarkLocation() {}

  @JsonCreator
  public GpuBenchmarkLocation(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) GpuBenchmarkLocationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public GpuBenchmarkLocation orchClusterId(UUID orchClusterId) {
    this.orchClusterId = orchClusterId;
    return this;
  }

  /**
   * The cluster's ID in Datadog's Kubernetes orchestrator data. Required when the type is <code>
   * cluster</code>, and not allowed otherwise.
   *
   * @return orchClusterId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ORCH_CLUSTER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getOrchClusterId() {
    return orchClusterId;
  }

  public void setOrchClusterId(UUID orchClusterId) {
    this.orchClusterId = orchClusterId;
  }

  public GpuBenchmarkLocation type(GpuBenchmarkLocationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Where runs execute: <code>datadog</code> sends traffic from Datadog's infrastructure to a
   * public endpoint; <code>cluster</code> runs a Kubernetes Job in your cluster, through the
   * Private Action Runner of its Cluster Agent.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkLocationType getType() {
    return type;
  }

  public void setType(GpuBenchmarkLocationType type) {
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
   * @return GpuBenchmarkLocation
   */
  @JsonAnySetter
  public GpuBenchmarkLocation putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkLocation object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkLocation gpuBenchmarkLocation = (GpuBenchmarkLocation) o;
    return Objects.equals(this.orchClusterId, gpuBenchmarkLocation.orchClusterId)
        && Objects.equals(this.type, gpuBenchmarkLocation.type)
        && Objects.equals(this.additionalProperties, gpuBenchmarkLocation.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(orchClusterId, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkLocation {\n");
    sb.append("    orchClusterId: ").append(toIndentedString(orchClusterId)).append("\n");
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
