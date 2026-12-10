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

/**
 * A dataset of the organization, replayed instead of synthetic prompts: <code>input_tokens</code>,
 * <code>output_tokens</code>, <code>turns</code> and <code>dataset_entries</code> keep their values
 * but are ignored. Not allowed with a scenario. The dataset must be ready, and where the benchmark
 * runs: an uploaded dataset for runs from Datadog, a dataset in the same cluster for runs in a
 * cluster.
 */
@JsonPropertyOrder({
  GpuBenchmarkWorkloadDataset.JSON_PROPERTY_DATASET_ID,
  GpuBenchmarkWorkloadDataset.JSON_PROPERTY_NAME,
  GpuBenchmarkWorkloadDataset.JSON_PROPERTY_REPLAY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkWorkloadDataset {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATASET_ID = "dataset_id";
  private UUID datasetId;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_REPLAY = "replay";
  private GpuBenchmarkDatasetReplay replay = GpuBenchmarkDatasetReplay.CONCURRENCY;

  public GpuBenchmarkWorkloadDataset() {}

  @JsonCreator
  public GpuBenchmarkWorkloadDataset(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATASET_ID) UUID datasetId) {
    this.datasetId = datasetId;
  }

  public GpuBenchmarkWorkloadDataset datasetId(UUID datasetId) {
    this.datasetId = datasetId;
    return this;
  }

  /**
   * The ID of the dataset.
   *
   * @return datasetId
   */
  @JsonProperty(JSON_PROPERTY_DATASET_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getDatasetId() {
    return datasetId;
  }

  public void setDatasetId(UUID datasetId) {
    this.datasetId = datasetId;
  }

  /**
   * The name of the dataset when the run started. Only returned on runs.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public GpuBenchmarkWorkloadDataset replay(GpuBenchmarkDatasetReplay replay) {
    this.replay = replay;
    this.unparsed |= !replay.isValid();
    return this;
  }

  /**
   * How a dataset is replayed: <code>concurrency</code> has <code>concurrency</code> users replay
   * its sessions, honoring their recorded delays; <code>timestamps</code> sends each request at its
   * recorded time, with <code>concurrency</code> as a cap and no warm-up, and needs a dataset whose
   * records all have a timestamp.
   *
   * @return replay
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REPLAY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GpuBenchmarkDatasetReplay getReplay() {
    return replay;
  }

  public void setReplay(GpuBenchmarkDatasetReplay replay) {
    if (!replay.isValid()) {
      this.unparsed = true;
    }
    this.replay = replay;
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
   * @return GpuBenchmarkWorkloadDataset
   */
  @JsonAnySetter
  public GpuBenchmarkWorkloadDataset putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkWorkloadDataset object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkWorkloadDataset gpuBenchmarkWorkloadDataset = (GpuBenchmarkWorkloadDataset) o;
    return Objects.equals(this.datasetId, gpuBenchmarkWorkloadDataset.datasetId)
        && Objects.equals(this.name, gpuBenchmarkWorkloadDataset.name)
        && Objects.equals(this.replay, gpuBenchmarkWorkloadDataset.replay)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkWorkloadDataset.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(datasetId, name, replay, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkWorkloadDataset {\n");
    sb.append("    datasetId: ").append(toIndentedString(datasetId)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    replay: ").append(toIndentedString(replay)).append("\n");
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
