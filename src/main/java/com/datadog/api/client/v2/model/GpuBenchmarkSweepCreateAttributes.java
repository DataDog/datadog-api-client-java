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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes of a sweep to start. A search takes a range, a curve its levels. */
@JsonPropertyOrder({
  GpuBenchmarkSweepCreateAttributes.JSON_PROPERTY_CONCURRENCY_LEVELS,
  GpuBenchmarkSweepCreateAttributes.JSON_PROPERTY_GOODPUT_THRESHOLD,
  GpuBenchmarkSweepCreateAttributes.JSON_PROPERTY_KIND,
  GpuBenchmarkSweepCreateAttributes.JSON_PROPERTY_MAX_CONCURRENCY,
  GpuBenchmarkSweepCreateAttributes.JSON_PROPERTY_MIN_CONCURRENCY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GpuBenchmarkSweepCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONCURRENCY_LEVELS = "concurrency_levels";
  private List<Long> concurrencyLevels = null;

  public static final String JSON_PROPERTY_GOODPUT_THRESHOLD = "goodput_threshold";
  private Double goodputThreshold = 0.95;

  public static final String JSON_PROPERTY_KIND = "kind";
  private GpuBenchmarkSweepKind kind;

  public static final String JSON_PROPERTY_MAX_CONCURRENCY = "max_concurrency";
  private Long maxConcurrency = 64l;

  public static final String JSON_PROPERTY_MIN_CONCURRENCY = "min_concurrency";
  private Long minConcurrency = 1l;

  public GpuBenchmarkSweepCreateAttributes() {}

  @JsonCreator
  public GpuBenchmarkSweepCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_KIND) GpuBenchmarkSweepKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
  }

  public GpuBenchmarkSweepCreateAttributes concurrencyLevels(List<Long> concurrencyLevels) {
    this.concurrencyLevels = concurrencyLevels;
    return this;
  }

  public GpuBenchmarkSweepCreateAttributes addConcurrencyLevelsItem(Long concurrencyLevelsItem) {
    if (this.concurrencyLevels == null) {
      this.concurrencyLevels = new ArrayList<>();
    }
    this.concurrencyLevels.add(concurrencyLevelsItem);
    return this;
  }

  /**
   * Concurrency levels, ascending and without repeats.
   *
   * @return concurrencyLevels
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONCURRENCY_LEVELS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Long> getConcurrencyLevels() {
    return concurrencyLevels;
  }

  public void setConcurrencyLevels(List<Long> concurrencyLevels) {
    this.concurrencyLevels = concurrencyLevels;
  }

  public GpuBenchmarkSweepCreateAttributes goodputThreshold(Double goodputThreshold) {
    this.goodputThreshold = goodputThreshold;
    return this;
  }

  /**
   * Share of requests within the targets a step needs to pass: greater than 0 and at most 1.
   * maximum: 1
   *
   * @return goodputThreshold
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GOODPUT_THRESHOLD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getGoodputThreshold() {
    return goodputThreshold;
  }

  public void setGoodputThreshold(Double goodputThreshold) {
    this.goodputThreshold = goodputThreshold;
  }

  public GpuBenchmarkSweepCreateAttributes kind(GpuBenchmarkSweepKind kind) {
    this.kind = kind;
    this.unparsed |= !kind.isValid();
    return this;
  }

  /**
   * Kind of sweep. <code>search</code> finds the highest concurrency whose share of requests within
   * the targets reaches <code>goodput_threshold</code>, and needs targets; <code>curve</code> runs
   * every concurrency in <code>concurrency_levels</code>.
   *
   * @return kind
   */
  @JsonProperty(JSON_PROPERTY_KIND)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GpuBenchmarkSweepKind getKind() {
    return kind;
  }

  public void setKind(GpuBenchmarkSweepKind kind) {
    if (!kind.isValid()) {
      this.unparsed = true;
    }
    this.kind = kind;
  }

  public GpuBenchmarkSweepCreateAttributes maxConcurrency(Long maxConcurrency) {
    this.maxConcurrency = maxConcurrency;
    return this;
  }

  /**
   * Highest concurrency of a search, at least <code>min_concurrency</code>. minimum: 1 maximum:
   * 1024
   *
   * @return maxConcurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMaxConcurrency() {
    return maxConcurrency;
  }

  public void setMaxConcurrency(Long maxConcurrency) {
    this.maxConcurrency = maxConcurrency;
  }

  public GpuBenchmarkSweepCreateAttributes minConcurrency(Long minConcurrency) {
    this.minConcurrency = minConcurrency;
    return this;
  }

  /**
   * Lowest concurrency of a search. minimum: 1 maximum: 1024
   *
   * @return minConcurrency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIN_CONCURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMinConcurrency() {
    return minConcurrency;
  }

  public void setMinConcurrency(Long minConcurrency) {
    this.minConcurrency = minConcurrency;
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
   * @return GpuBenchmarkSweepCreateAttributes
   */
  @JsonAnySetter
  public GpuBenchmarkSweepCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this GpuBenchmarkSweepCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GpuBenchmarkSweepCreateAttributes gpuBenchmarkSweepCreateAttributes =
        (GpuBenchmarkSweepCreateAttributes) o;
    return Objects.equals(
            this.concurrencyLevels, gpuBenchmarkSweepCreateAttributes.concurrencyLevels)
        && Objects.equals(this.goodputThreshold, gpuBenchmarkSweepCreateAttributes.goodputThreshold)
        && Objects.equals(this.kind, gpuBenchmarkSweepCreateAttributes.kind)
        && Objects.equals(this.maxConcurrency, gpuBenchmarkSweepCreateAttributes.maxConcurrency)
        && Objects.equals(this.minConcurrency, gpuBenchmarkSweepCreateAttributes.minConcurrency)
        && Objects.equals(
            this.additionalProperties, gpuBenchmarkSweepCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        concurrencyLevels,
        goodputThreshold,
        kind,
        maxConcurrency,
        minConcurrency,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GpuBenchmarkSweepCreateAttributes {\n");
    sb.append("    concurrencyLevels: ").append(toIndentedString(concurrencyLevels)).append("\n");
    sb.append("    goodputThreshold: ").append(toIndentedString(goodputThreshold)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    maxConcurrency: ").append(toIndentedString(maxConcurrency)).append("\n");
    sb.append("    minConcurrency: ").append(toIndentedString(minConcurrency)).append("\n");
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
