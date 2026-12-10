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

/** Attributes of a benchmark dataset. Its content is never returned. */
@JsonPropertyOrder({
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_COMPLETED_AT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_CREATED_AT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_CREATED_BY,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_FORMAT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_HAS_TIMESTAMPS,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_LOCATION,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_NAME,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_PART_COUNT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_RECORD_COUNT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_SIZE_BYTES,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_STATUS,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_UPDATED_AT,
  GpuBenchmarkDatasetAttributes.JSON_PROPERTY_VOLUME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDatasetAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPLETED_AT = "completed_at";
  private OffsetDateTime completedAt;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_CREATED_BY = "created_by";
  private String createdBy;

  public static final String JSON_PROPERTY_FORMAT = "format";
  private GpuBenchmarkDatasetFormat format;

  public static final String JSON_PROPERTY_HAS_TIMESTAMPS = "has_timestamps";
  private Boolean hasTimestamps;

  public static final String JSON_PROPERTY_LOCATION = "location";
  private GpuBenchmarkLocation location;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PART_COUNT = "part_count";
  private Long partCount;

  public static final String JSON_PROPERTY_RECORD_COUNT = "record_count";
  private Long recordCount;

  public static final String JSON_PROPERTY_SIZE_BYTES = "size_bytes";
  private Long sizeBytes;

  public static final String JSON_PROPERTY_STATUS = "status";
  private GpuBenchmarkDatasetStatus status;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_VOLUME = "volume";
  private GpuBenchmarkDatasetVolume volume;

  public GpuBenchmarkDatasetAttributes() {}

  @JsonCreator
  public GpuBenchmarkDatasetAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_BY) String createdBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_FORMAT) GpuBenchmarkDatasetFormat format,
      @JsonProperty(required = true, value = JSON_PROPERTY_HAS_TIMESTAMPS) Boolean hasTimestamps,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECORD_COUNT) Long recordCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SIZE_BYTES) Long sizeBytes,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) GpuBenchmarkDatasetStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_AT) OffsetDateTime updatedAt) {
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.format = format;
    this.unparsed |= !format.isValid();
    this.hasTimestamps = hasTimestamps;
    this.name = name;
    this.recordCount = recordCount;
    this.sizeBytes = sizeBytes;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.updatedAt = updatedAt;
  }

  public GpuBenchmarkDatasetAttributes completedAt(OffsetDateTime completedAt) {
    this.completedAt = completedAt;
    return this;
  }

  /**
   * When the upload of the dataset completed. Set once the dataset is ready.
   *
   * @return completedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPLETED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCompletedAt() {
    return completedAt;
  }

  public void setCompletedAt(OffsetDateTime completedAt) {
    this.completedAt = completedAt;
  }

  public GpuBenchmarkDatasetAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the dataset was created.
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

  public GpuBenchmarkDatasetAttributes createdBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  /**
   * The UUID of the user who created the dataset.
   *
   * @return createdBy
   */
  @JsonProperty(JSON_PROPERTY_CREATED_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public GpuBenchmarkDatasetAttributes format(GpuBenchmarkDatasetFormat format) {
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

  public GpuBenchmarkDatasetAttributes hasTimestamps(Boolean hasTimestamps) {
    this.hasTimestamps = hasTimestamps;
    return this;
  }

  /**
   * Whether the records of the dataset have timestamps, which <code>timestamps</code> replay needs.
   * Computed from the records of an uploaded dataset; declared for a dataset in a cluster, and
   * always true for Weka traces.
   *
   * @return hasTimestamps
   */
  @JsonProperty(JSON_PROPERTY_HAS_TIMESTAMPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getHasTimestamps() {
    return hasTimestamps;
  }

  public void setHasTimestamps(Boolean hasTimestamps) {
    this.hasTimestamps = hasTimestamps;
  }

  public GpuBenchmarkDatasetAttributes location(GpuBenchmarkLocation location) {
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

  public GpuBenchmarkDatasetAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the dataset.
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

  public GpuBenchmarkDatasetAttributes partCount(Long partCount) {
    this.partCount = partCount;
    return this;
  }

  /**
   * The number of parts of the dataset. Set once an uploaded dataset is ready. Not set for a
   * dataset in a cluster.
   *
   * @return partCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PART_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getPartCount() {
    return partCount;
  }

  public void setPartCount(Long partCount) {
    this.partCount = partCount;
  }

  public GpuBenchmarkDatasetAttributes recordCount(Long recordCount) {
    this.recordCount = recordCount;
    return this;
  }

  /**
   * The number of records of the dataset. Set once an uploaded dataset is ready. 0 for a dataset in
   * a cluster, which Datadog never reads.
   *
   * @return recordCount
   */
  @JsonProperty(JSON_PROPERTY_RECORD_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRecordCount() {
    return recordCount;
  }

  public void setRecordCount(Long recordCount) {
    this.recordCount = recordCount;
  }

  public GpuBenchmarkDatasetAttributes sizeBytes(Long sizeBytes) {
    this.sizeBytes = sizeBytes;
    return this;
  }

  /**
   * The size of the dataset in bytes. Set once an uploaded dataset is ready. 0 for a dataset in a
   * cluster, which Datadog never reads.
   *
   * @return sizeBytes
   */
  @JsonProperty(JSON_PROPERTY_SIZE_BYTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSizeBytes() {
    return sizeBytes;
  }

  public void setSizeBytes(Long sizeBytes) {
    this.sizeBytes = sizeBytes;
  }

  public GpuBenchmarkDatasetAttributes status(GpuBenchmarkDatasetStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The status of a benchmark dataset, <code>uploading</code> until its upload completes, then
   * <code>ready</code>. A dataset in a cluster has nothing to upload, and is <code>ready</code>
   * once created.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDatasetStatus getStatus() {
    return status;
  }

  public void setStatus(GpuBenchmarkDatasetStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public GpuBenchmarkDatasetAttributes updatedAt(OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the dataset was last updated.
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

  public GpuBenchmarkDatasetAttributes volume(GpuBenchmarkDatasetVolume volume) {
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
   * @return GpuBenchmarkDatasetAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkDatasetAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDatasetAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDatasetAttributes gpuBenchmarkDatasetAttributes = (GpuBenchmarkDatasetAttributes) o;
    return Objects.equals(this.completedAt, gpuBenchmarkDatasetAttributes.completedAt)
        && Objects.equals(this.createdAt, gpuBenchmarkDatasetAttributes.createdAt)
        && Objects.equals(this.createdBy, gpuBenchmarkDatasetAttributes.createdBy)
        && Objects.equals(this.format, gpuBenchmarkDatasetAttributes.format)
        && Objects.equals(this.hasTimestamps, gpuBenchmarkDatasetAttributes.hasTimestamps)
        && Objects.equals(this.location, gpuBenchmarkDatasetAttributes.location)
        && Objects.equals(this.name, gpuBenchmarkDatasetAttributes.name)
        && Objects.equals(this.partCount, gpuBenchmarkDatasetAttributes.partCount)
        && Objects.equals(this.recordCount, gpuBenchmarkDatasetAttributes.recordCount)
        && Objects.equals(this.sizeBytes, gpuBenchmarkDatasetAttributes.sizeBytes)
        && Objects.equals(this.status, gpuBenchmarkDatasetAttributes.status)
        && Objects.equals(this.updatedAt, gpuBenchmarkDatasetAttributes.updatedAt)
        && Objects.equals(this.volume, gpuBenchmarkDatasetAttributes.volume)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkDatasetAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        completedAt,
        createdAt,
        createdBy,
        format,
        hasTimestamps,
        location,
        name,
        partCount,
        recordCount,
        sizeBytes,
        status,
        updatedAt,
        volume,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDatasetAttributes {\n");
    sb.append("    completedAt: ").append(toIndentedString(completedAt)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
    sb.append("    format: ").append(toIndentedString(format)).append("\n");
    sb.append("    hasTimestamps: ").append(toIndentedString(hasTimestamps)).append("\n");
    sb.append("    location: ").append(toIndentedString(location)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    partCount: ").append(toIndentedString(partCount)).append("\n");
    sb.append("    recordCount: ").append(toIndentedString(recordCount)).append("\n");
    sb.append("    sizeBytes: ").append(toIndentedString(sizeBytes)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
