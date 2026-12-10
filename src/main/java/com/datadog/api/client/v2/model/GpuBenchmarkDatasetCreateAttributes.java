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

/** Attributes to create a benchmark dataset with. */
@JsonPropertyOrder({
  GpuBenchmarkDatasetCreateAttributes.JSON_PROPERTY_FORMAT,
  GpuBenchmarkDatasetCreateAttributes.JSON_PROPERTY_HAS_TIMESTAMPS,
  GpuBenchmarkDatasetCreateAttributes.JSON_PROPERTY_LOCATION,
  GpuBenchmarkDatasetCreateAttributes.JSON_PROPERTY_NAME,
  GpuBenchmarkDatasetCreateAttributes.JSON_PROPERTY_VOLUME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDatasetCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FORMAT = "format";
  private GpuBenchmarkDatasetFormat format;

  public static final String JSON_PROPERTY_HAS_TIMESTAMPS = "has_timestamps";
  private Boolean hasTimestamps;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private GpuBenchmarkLocation location;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_VOLUME = "volume";
  private GpuBenchmarkDatasetVolume volume;

  public GpuBenchmarkDatasetCreateAttributes() {}

  @JsonCreator
  public GpuBenchmarkDatasetCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_FORMAT) GpuBenchmarkDatasetFormat format,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name) {
    this.format = format;
    this.unparsed |= !format.isValid();
    this.name = name;
  }

  public GpuBenchmarkDatasetCreateAttributes format(GpuBenchmarkDatasetFormat format) {
    this.format = format;
    this.unparsed |= !format.isValid();
    return this;
  }

  /**
   * The format of the records of a benchmark dataset.
   *
   * @return format
   */
  @JsonProperty(JSON_PROPERTY_FORMAT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDatasetFormat getFormat() {
    return format;
  }

  public void setFormat(GpuBenchmarkDatasetFormat format) {
    if (!format.isValid()) {
      this.unparsed = true;
    }
    this.format = format;
  }

  public GpuBenchmarkDatasetCreateAttributes hasTimestamps(Boolean hasTimestamps) {
    this.hasTimestamps = hasTimestamps;
    return this;
  }

  /**
   * For a <code>mooncake_trace</code> dataset in a cluster, declares that every record has a
   * timestamp, for <code>timestamps</code> replay. Weka traces always have them. Not allowed for an
   * uploaded dataset, whose value is computed from its records.
   *
   * @return hasTimestamps
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HAS_TIMESTAMPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getHasTimestamps() {
    return hasTimestamps;
  }

  public void setHasTimestamps(Boolean hasTimestamps) {
    this.hasTimestamps = hasTimestamps;
  }

  public GpuBenchmarkDatasetCreateAttributes location(GpuBenchmarkLocation location) {
    this.location = location;
    this.unparsed |= location.unparsed;
    return this;
  }

  /**
   * Where runs execute. Part of the run definition.
   *
   * @return location
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOCATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkLocation getLocation() {
    return location;
  }

  public void setLocation(GpuBenchmarkLocation location) {
    this.location = location;
    if (location != null) {
      this.unparsed |= location.unparsed;
    }
  }

  public GpuBenchmarkDatasetCreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the dataset, from 1 to 200 characters.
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

  public GpuBenchmarkDatasetCreateAttributes volume(GpuBenchmarkDatasetVolume volume) {
    this.volume = volume;
    this.unparsed |= volume.unparsed;
    return this;
  }

  /**
   * Where a dataset is in its cluster: a file (Mooncake traces) or a directory of per-trace JSON
   * files (Weka traces) on a PersistentVolumeClaim of the cluster's benchmark namespace, <code>
   * datadog-gpu-benchmark</code>. Runs mount it read-only; Datadog never reads it, so its records
   * are only checked when a run loads them. Required for a dataset in a cluster, and not allowed
   * otherwise.
   *
   * @return volume
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VOLUME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDatasetVolume getVolume() {
    return volume;
  }

  public void setVolume(GpuBenchmarkDatasetVolume volume) {
    this.volume = volume;
    if (volume != null) {
      this.unparsed |= volume.unparsed;
    }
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
   * @return GpuBenchmarkDatasetCreateAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkDatasetCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDatasetCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDatasetCreateAttributes gpuBenchmarkDatasetCreateAttributes =
        (GpuBenchmarkDatasetCreateAttributes) o;
    return Objects.equals(this.format, gpuBenchmarkDatasetCreateAttributes.format)
        && Objects.equals(this.hasTimestamps, gpuBenchmarkDatasetCreateAttributes.hasTimestamps)
        && Objects.equals(this.location, gpuBenchmarkDatasetCreateAttributes.location)
        && Objects.equals(this.name, gpuBenchmarkDatasetCreateAttributes.name)
        && Objects.equals(this.volume, gpuBenchmarkDatasetCreateAttributes.volume)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkDatasetCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(format, hasTimestamps, location, name, volume, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDatasetCreateAttributes {\n");
    sb.append("    format: ").append(toIndentedString(format)).append("\n");
    sb.append("    hasTimestamps: ").append(toIndentedString(hasTimestamps)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    volume: ").append(toIndentedString(volume)).append("\n");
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
