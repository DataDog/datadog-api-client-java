/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** The multipart body of a run import. */
@JsonPropertyOrder({
  GpuBenchmarkRunImportRequest.JSON_PROPERTY_FILE,
  GpuBenchmarkRunImportRequest.JSON_PROPERTY_UTC_OFFSET
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkRunImportRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FILE = "file";
  private File file;

  public static final String JSON_PROPERTY_UTC_OFFSET = "utc_offset";
  private String utcOffset;

  public GpuBenchmarkRunImportRequest file(File file) {
    this.file = file;
    return this;
  }

  /**
   * The run's AIPerf summary file, <code>profile_export_aiperf.json</code>, from AIPerf 0.13 or
   * later. Required.
   *
   * @return file
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public File getFile() {
    return file;
  }

  public void setFile(File file) {
    this.file = file;
  }

  public GpuBenchmarkRunImportRequest utcOffset(String utcOffset) {
    this.utcOffset = utcOffset;
    return this;
  }

  /**
   * The UTC offset of the file's <code>start_time</code> and <code>end_time</code> when they have
   * none, from <code>-12:00</code> to <code>+14:00</code>. Times with an offset keep it. Defaults
   * to UTC.
   *
   * @return utcOffset
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UTC_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUtcOffset() {
    return utcOffset;
  }

  public void setUtcOffset(String utcOffset) {
    this.utcOffset = utcOffset;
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
   * @return GpuBenchmarkRunImportRequest
   */
  @JsonAnySetter
  public GpuBenchmarkRunImportRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkRunImportRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkRunImportRequest gpuBenchmarkRunImportRequest = (GpuBenchmarkRunImportRequest) o;
    return Objects.equals(this.file, gpuBenchmarkRunImportRequest.file)
        && Objects.equals(this.utcOffset, gpuBenchmarkRunImportRequest.utcOffset)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkRunImportRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(file, utcOffset, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkRunImportRequest {\n");
    sb.append("    file: ").append(toIndentedString(file)).append("\n");
    sb.append("    utcOffset: ").append(toIndentedString(utcOffset)).append("\n");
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
