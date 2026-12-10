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

/** Attributes of an uploaded benchmark dataset part. */
@JsonPropertyOrder({
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_DATASET_ID,
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_ENCODING,
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_HAS_TIMESTAMPS,
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_PART,
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_RECORD_COUNT,
  GpuBenchmarkDatasetPartAttributes.JSON_PROPERTY_SIZE_BYTES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkDatasetPartAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATASET_ID = "dataset_id";
  private String datasetId;

  public static final String JSON_PROPERTY_ENCODING = "encoding";
  private GpuBenchmarkDatasetPartEncoding encoding;

  public static final String JSON_PROPERTY_HAS_TIMESTAMPS = "has_timestamps";
  private Boolean hasTimestamps;

  public static final String JSON_PROPERTY_PART = "part";
  private Long part;

  public static final String JSON_PROPERTY_RECORD_COUNT = "record_count";
  private Long recordCount;

  public static final String JSON_PROPERTY_SIZE_BYTES = "size_bytes";
  private Long sizeBytes;

  public GpuBenchmarkDatasetPartAttributes() {}

  @JsonCreator
  public GpuBenchmarkDatasetPartAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATASET_ID) String datasetId,
      @JsonProperty(required = true, value = JSON_PROPERTY_ENCODING)
          GpuBenchmarkDatasetPartEncoding encoding,
      @JsonProperty(required = true, value = JSON_PROPERTY_HAS_TIMESTAMPS) Boolean hasTimestamps,
      @JsonProperty(required = true, value = JSON_PROPERTY_PART) Long part,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECORD_COUNT) Long recordCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SIZE_BYTES) Long sizeBytes) {
    this.datasetId = datasetId;
    this.encoding = encoding;
    this.unparsed |= !encoding.isValid();
    this.hasTimestamps = hasTimestamps;
    this.part = part;
    this.recordCount = recordCount;
    this.sizeBytes = sizeBytes;
  }

  public GpuBenchmarkDatasetPartAttributes datasetId(String datasetId) {
    this.datasetId = datasetId;
    return this;
  }

  /**
   * The ID of the dataset the part belongs to.
   *
   * @return datasetId
   */
  @JsonProperty(JSON_PROPERTY_DATASET_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDatasetId() {
    return datasetId;
  }

  public void setDatasetId(String datasetId) {
    this.datasetId = datasetId;
  }

  public GpuBenchmarkDatasetPartAttributes encoding(GpuBenchmarkDatasetPartEncoding encoding) {
    this.encoding = encoding;
    this.unparsed |= !encoding.isValid();
    return this;
  }

  /**
   * The encoding of an uploaded part, <code>gzip</code> when the part was sent gzipped, <code>
   * identity</code> otherwise.
   *
   * @return encoding
   */
  @JsonProperty(JSON_PROPERTY_ENCODING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkDatasetPartEncoding getEncoding() {
    return encoding;
  }

  public void setEncoding(GpuBenchmarkDatasetPartEncoding encoding) {
    if (!encoding.isValid()) {
      this.unparsed = true;
    }
    this.encoding = encoding;
  }

  public GpuBenchmarkDatasetPartAttributes hasTimestamps(Boolean hasTimestamps) {
    this.hasTimestamps = hasTimestamps;
    return this;
  }

  /**
   * Whether the records of the part have timestamps.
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

  public GpuBenchmarkDatasetPartAttributes part(Long part) {
    this.part = part;
    return this;
  }

  /**
   * The part number.
   *
   * @return part
   */
  @JsonProperty(JSON_PROPERTY_PART)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPart() {
    return part;
  }

  public void setPart(Long part) {
    this.part = part;
  }

  public GpuBenchmarkDatasetPartAttributes recordCount(Long recordCount) {
    this.recordCount = recordCount;
    return this;
  }

  /**
   * The number of records of the part.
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

  public GpuBenchmarkDatasetPartAttributes sizeBytes(Long sizeBytes) {
    this.sizeBytes = sizeBytes;
    return this;
  }

  /**
   * The size of the part in bytes.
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
   * @return GpuBenchmarkDatasetPartAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkDatasetPartAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkDatasetPartAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkDatasetPartAttributes gpuBenchmarkDatasetPartAttributes =
        (GpuBenchmarkDatasetPartAttributes) o;
    return Objects.equals(this.datasetId, gpuBenchmarkDatasetPartAttributes.datasetId)
        && Objects.equals(this.encoding, gpuBenchmarkDatasetPartAttributes.encoding)
        && Objects.equals(this.hasTimestamps, gpuBenchmarkDatasetPartAttributes.hasTimestamps)
        && Objects.equals(this.part, gpuBenchmarkDatasetPartAttributes.part)
        && Objects.equals(this.recordCount, gpuBenchmarkDatasetPartAttributes.recordCount)
        && Objects.equals(this.sizeBytes, gpuBenchmarkDatasetPartAttributes.sizeBytes)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkDatasetPartAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        datasetId, encoding, hasTimestamps, part, recordCount, sizeBytes, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkDatasetPartAttributes {\n");
    sb.append("    datasetId: ").append(toIndentedString(datasetId)).append("\n");
    sb.append("    encoding: ").append(toIndentedString(encoding)).append("\n");
    sb.append("    hasTimestamps: ").append(toIndentedString(hasTimestamps)).append("\n");
    sb.append("    part: ").append(toIndentedString(part)).append("\n");
    sb.append("    recordCount: ").append(toIndentedString(recordCount)).append("\n");
    sb.append("    sizeBytes: ").append(toIndentedString(sizeBytes)).append("\n");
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
