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
 * Where a dataset is in its cluster: a file (Mooncake traces) or a directory of per-trace JSON
 * files (Weka traces) on a PersistentVolumeClaim of the cluster's benchmark namespace, <code>
 * datadog-gpu-benchmark</code>. Runs mount it read-only; Datadog never reads it, so its records are
 * only checked when a run loads them. Required for a dataset in a cluster, and not allowed
 * otherwise.
 */
@JsonPropertyOrder({
  GpuBenchmarkDatasetVolume.JSON_PROPERTY_CLAIM_NAME,
  GpuBenchmarkDatasetVolume.JSON_PROPERTY_PATH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDatasetVolume {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CLAIM_NAME = "claim_name";
  private String claimName;

  public static final String JSON_PROPERTY_PATH = "path";
  private String path;

  public GpuBenchmarkDatasetVolume() {}

  @JsonCreator
  public GpuBenchmarkDatasetVolume(
      @JsonProperty(required = true, value = JSON_PROPERTY_CLAIM_NAME) String claimName,
      @JsonProperty(required = true, value = JSON_PROPERTY_PATH) String path) {
    this.claimName = claimName;
    this.path = path;
  }

  public GpuBenchmarkDatasetVolume claimName(String claimName) {
    this.claimName = claimName;
    return this;
  }

  /**
   * The name of the PersistentVolumeClaim, a DNS-1123 subdomain. The <code>datadog-gpu-benchmark
   * </code> Helm chart creates <code>datadog-gpu-benchmark-datasets</code> with <code>
   * datasetVolume.enabled</code>.
   *
   * @return claimName
   */
  @JsonProperty(JSON_PROPERTY_CLAIM_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getClaimName() {
    return claimName;
  }

  public void setClaimName(String claimName) {
    this.claimName = claimName;
  }

  public GpuBenchmarkDatasetVolume path(String path) {
    this.path = path;
    return this;
  }

  /**
   * The path of the dataset, relative to the volume's root, already clean and without <code>..
   * </code> segments.
   *
   * @return path
   */
  @JsonProperty(JSON_PROPERTY_PATH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPath() {
    return path;
  }

  public void setPath(String path) {
    this.path = path;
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
   * @return GpuBenchmarkDatasetVolume
   */
  @JsonAnySetter
  public GpuBenchmarkDatasetVolume putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDatasetVolume object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDatasetVolume gpuBenchmarkDatasetVolume = (GpuBenchmarkDatasetVolume) o;
    return Objects.equals(this.claimName, gpuBenchmarkDatasetVolume.claimName)
        && Objects.equals(this.path, gpuBenchmarkDatasetVolume.path)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkDatasetVolume.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(claimName, path, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDatasetVolume {\n");
    sb.append("    claimName: ").append(toIndentedString(claimName)).append("\n");
    sb.append("    path: ").append(toIndentedString(path)).append("\n");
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
