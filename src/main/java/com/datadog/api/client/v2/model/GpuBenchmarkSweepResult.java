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

/** The highest concurrency within the targets. */
@JsonPropertyOrder({
  GpuBenchmarkSweepResult.JSON_PROPERTY_CONCURRENCY,
  GpuBenchmarkSweepResult.JSON_PROPERTY_KIND
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSweepResult {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONCURRENCY = "concurrency";
  private Long concurrency;

  public static final String JSON_PROPERTY_KIND = "kind";
  private GpuBenchmarkSweepResultKind kind;

  public GpuBenchmarkSweepResult() {}

  @JsonCreator
  public GpuBenchmarkSweepResult(
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) GpuBenchmarkSweepResultKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
  }

  public GpuBenchmarkSweepResult concurrency(Long concurrency) {
    this.concurrency = concurrency;
    return this;
  }

  /**
   * The highest concurrency within the targets. Omitted when the kind is <code>none</code>.
   *
   * @return concurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getConcurrency() {
    return concurrency;
  }

  public void setConcurrency(Long concurrency) {
    this.concurrency = concurrency;
  }

  public GpuBenchmarkSweepResult kind(GpuBenchmarkSweepResultKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
    return this;
  }

  /**
   * Outcome of a sweep: <code>found</code> (a level above the result failed), <code>reached_max
   * </code> (the highest level tried passed, so the result is a lower bound) or <code>none</code>
   * (even the lowest level failed).
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkSweepResultKind getKind() {
    return kind;
  }

  public void setKind(GpuBenchmarkSweepResultKind kind) {
    if (!kind.isValid()) {
      this.unparsed = true;
    }
    this.kind = kind;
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
   * @return GpuBenchmarkSweepResult
   */
  @JsonAnySetter
  public GpuBenchmarkSweepResult putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSweepResult object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSweepResult gpuBenchmarkSweepResult = (GpuBenchmarkSweepResult) o;
    return Objects.equals(this.concurrency, gpuBenchmarkSweepResult.concurrency)
        && Objects.equals(this.kind, gpuBenchmarkSweepResult.kind)
        && Objects.equals(this.additionalProperties, gpuBenchmarkSweepResult.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(concurrency, kind, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSweepResult {\n");
    sb.append("    concurrency: ").append(toIndentedString(concurrency)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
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
