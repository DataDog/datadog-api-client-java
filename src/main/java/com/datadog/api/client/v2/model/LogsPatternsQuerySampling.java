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
 * How the sample used to compute the patterns relates to all matching logs. Only returned when
 * <code>options.scaled</code> is <code>true</code>.
 */
@JsonPropertyOrder({
  LogsPatternsQuerySampling.JSON_PROPERTY_IS_SAMPLED,
  LogsPatternsQuerySampling.JSON_PROPERTY_PRECISION,
  LogsPatternsQuerySampling.JSON_PROPERTY_SAMPLED_LOG_COUNT,
  LogsPatternsQuerySampling.JSON_PROPERTY_SAMPLING_RATE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPatternsQuerySampling {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IS_SAMPLED = "is_sampled";
  private Boolean isSampled;

  public static final String JSON_PROPERTY_PRECISION = "precision";
  private Long precision;

  public static final String JSON_PROPERTY_SAMPLED_LOG_COUNT = "sampled_log_count";
  private Long sampledLogCount;

  public static final String JSON_PROPERTY_SAMPLING_RATE = "sampling_rate";
  private Double samplingRate;

  public LogsPatternsQuerySampling() {}

  @JsonCreator
  public LogsPatternsQuerySampling(
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_SAMPLED) Boolean isSampled,
      @JsonProperty(required = true, value = JSON_PROPERTY_PRECISION) Long precision,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLED_LOG_COUNT) Long sampledLogCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLING_RATE) Double samplingRate) {
    this.isSampled = isSampled;
    this.precision = precision;
    this.sampledLogCount = sampledLogCount;
    this.samplingRate = samplingRate;
  }

  public LogsPatternsQuerySampling isSampled(Boolean isSampled) {
    this.isSampled = isSampled;
    return this;
  }

  /**
   * Whether the patterns were computed on a sample rather than on all matching logs.
   *
   * @return isSampled
   */
  @JsonProperty(JSON_PROPERTY_IS_SAMPLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsSampled() {
    return isSampled;
  }

  public void setIsSampled(Boolean isSampled) {
    this.isSampled = isSampled;
  }

  public LogsPatternsQuerySampling precision(Long precision) {
    this.precision = precision;
    return this;
  }

  /**
   * Granularity that estimated counts are rounded to. <code>1</code> when counts are exact.
   *
   * @return precision
   */
  @JsonProperty(JSON_PROPERTY_PRECISION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPrecision() {
    return precision;
  }

  public void setPrecision(Long precision) {
    this.precision = precision;
  }

  public LogsPatternsQuerySampling sampledLogCount(Long sampledLogCount) {
    this.sampledLogCount = sampledLogCount;
    return this;
  }

  /**
   * Number of logs sampled to compute the patterns.
   *
   * @return sampledLogCount
   */
  @JsonProperty(JSON_PROPERTY_SAMPLED_LOG_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSampledLogCount() {
    return sampledLogCount;
  }

  public void setSampledLogCount(Long sampledLogCount) {
    this.sampledLogCount = sampledLogCount;
  }

  public LogsPatternsQuerySampling samplingRate(Double samplingRate) {
    this.samplingRate = samplingRate;
    return this;
  }

  /**
   * Share of the matching logs that were sampled, between 0 and 1.
   *
   * @return samplingRate
   */
  @JsonProperty(JSON_PROPERTY_SAMPLING_RATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getSamplingRate() {
    return samplingRate;
  }

  public void setSamplingRate(Double samplingRate) {
    this.samplingRate = samplingRate;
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
   * @return LogsPatternsQuerySampling
   */
  @JsonAnySetter
  public LogsPatternsQuerySampling putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPatternsQuerySampling object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPatternsQuerySampling logsPatternsQuerySampling = (LogsPatternsQuerySampling) o;
    return Objects.equals(this.isSampled, logsPatternsQuerySampling.isSampled)
        && Objects.equals(this.precision, logsPatternsQuerySampling.precision)
        && Objects.equals(this.sampledLogCount, logsPatternsQuerySampling.sampledLogCount)
        && Objects.equals(this.samplingRate, logsPatternsQuerySampling.samplingRate)
        && Objects.equals(
            this.additionalProperties, logsPatternsQuerySampling.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isSampled, precision, sampledLogCount, samplingRate, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPatternsQuerySampling {\n");
    sb.append("    isSampled: ").append(toIndentedString(isSampled)).append("\n");
    sb.append("    precision: ").append(toIndentedString(precision)).append("\n");
    sb.append("    sampledLogCount: ").append(toIndentedString(sampledLogCount)).append("\n");
    sb.append("    samplingRate: ").append(toIndentedString(samplingRate)).append("\n");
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
