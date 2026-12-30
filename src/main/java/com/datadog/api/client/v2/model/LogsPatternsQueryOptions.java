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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Options that control how the patterns are computed. */
@JsonPropertyOrder({
  LogsPatternsQueryOptions.JSON_PROPERTY_IGNORE_EMPTY_VALUES,
  LogsPatternsQueryOptions.JSON_PROPERTY_SAMPLE_SIZE,
  LogsPatternsQueryOptions.JSON_PROPERTY_SAMPLES_PER_PATTERN,
  LogsPatternsQueryOptions.JSON_PROPERTY_SCALED,
  LogsPatternsQueryOptions.JSON_PROPERTY_TIME_BUCKETS,
  LogsPatternsQueryOptions.JSON_PROPERTY_TIMEZONE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPatternsQueryOptions {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_IGNORE_EMPTY_VALUES = "ignore_empty_values";
  private Boolean ignoreEmptyValues = false;

  public static final String JSON_PROPERTY_SAMPLE_SIZE = "sample_size";
  private Integer sampleSize = 10000;

  public static final String JSON_PROPERTY_SAMPLES_PER_PATTERN = "samples_per_pattern";
  private Integer samplesPerPattern = 10;

  public static final String JSON_PROPERTY_SCALED = "scaled";
  private Boolean scaled = true;

  public static final String JSON_PROPERTY_TIME_BUCKETS = "time_buckets";
  private Integer timeBuckets = 10;

  public static final String JSON_PROPERTY_TIMEZONE = "timezone";
  private String timezone = "UTC";

  public LogsPatternsQueryOptions ignoreEmptyValues(Boolean ignoreEmptyValues) {
    this.ignoreEmptyValues = ignoreEmptyValues;
    return this;
  }

  /**
   * Whether logs with an empty or missing <code>pattern_field</code> are left out of the patterns.
   *
   * @return ignoreEmptyValues
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_IGNORE_EMPTY_VALUES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIgnoreEmptyValues() {
    return ignoreEmptyValues;
  }

  public void setIgnoreEmptyValues(Boolean ignoreEmptyValues) {
    this.ignoreEmptyValues = ignoreEmptyValues;
  }

  public LogsPatternsQueryOptions sampleSize(Integer sampleSize) {
    this.sampleSize = sampleSize;
    return this;
  }

  /**
   * Maximum number of matching logs sampled to compute the patterns. When more logs match the
   * query, the patterns are computed on a sample of them. minimum: 1 maximum: 10000
   *
   * @return sampleSize
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLE_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getSampleSize() {
    return sampleSize;
  }

  public void setSampleSize(Integer sampleSize) {
    this.sampleSize = sampleSize;
  }

  public LogsPatternsQueryOptions samplesPerPattern(Integer samplesPerPattern) {
    this.samplesPerPattern = samplesPerPattern;
    return this;
  }

  /**
   * Maximum number of sample logs returned for each pattern. minimum: 0 maximum: 100
   *
   * @return samplesPerPattern
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLES_PER_PATTERN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getSamplesPerPattern() {
    return samplesPerPattern;
  }

  public void setSamplesPerPattern(Integer samplesPerPattern) {
    this.samplesPerPattern = samplesPerPattern;
  }

  public LogsPatternsQueryOptions scaled(Boolean scaled) {
    this.scaled = scaled;
    return this;
  }

  /**
   * Whether pattern counts are also extrapolated from the sample to all matching logs. When <code>
   * false</code>, the counts cover only the sampled logs.
   *
   * @return scaled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCALED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getScaled() {
    return scaled;
  }

  public void setScaled(Boolean scaled) {
    this.scaled = scaled;
  }

  public LogsPatternsQueryOptions timeBuckets(Integer timeBuckets) {
    this.timeBuckets = timeBuckets;
    return this;
  }

  /**
   * Number of time buckets in the volume timeseries of each pattern. The buckets split the time
   * range of the query into intervals of equal length, returned in <code>data.attributes.time_range
   * </code>. minimum: 1 maximum: 500
   *
   * @return timeBuckets
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIME_BUCKETS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getTimeBuckets() {
    return timeBuckets;
  }

  public void setTimeBuckets(Integer timeBuckets) {
    this.timeBuckets = timeBuckets;
  }

  public LogsPatternsQueryOptions timezone(String timezone) {
    this.timezone = timezone;
    return this;
  }

  /**
   * Timezone used to resolve date math in <code>filter.from</code> and <code>filter.to</code>. It
   * can be GMT, UTC, an offset from UTC (such as UTC+1), or a Timezone Database identifier (such as
   * America/New_York).
   *
   * @return timezone
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIMEZONE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTimezone() {
    return timezone;
  }

  public void setTimezone(String timezone) {
    this.timezone = timezone;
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
   * @return LogsPatternsQueryOptions
   */
  @JsonAnySetter
  public LogsPatternsQueryOptions putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPatternsQueryOptions object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPatternsQueryOptions logsPatternsQueryOptions = (LogsPatternsQueryOptions) o;
    return Objects.equals(this.ignoreEmptyValues, logsPatternsQueryOptions.ignoreEmptyValues)
        && Objects.equals(this.sampleSize, logsPatternsQueryOptions.sampleSize)
        && Objects.equals(this.samplesPerPattern, logsPatternsQueryOptions.samplesPerPattern)
        && Objects.equals(this.scaled, logsPatternsQueryOptions.scaled)
        && Objects.equals(this.timeBuckets, logsPatternsQueryOptions.timeBuckets)
        && Objects.equals(this.timezone, logsPatternsQueryOptions.timezone)
        && Objects.equals(this.additionalProperties, logsPatternsQueryOptions.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        ignoreEmptyValues,
        sampleSize,
        samplesPerPattern,
        scaled,
        timeBuckets,
        timezone,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPatternsQueryOptions {\n");
    sb.append("    ignoreEmptyValues: ").append(toIndentedString(ignoreEmptyValues)).append("\n");
    sb.append("    sampleSize: ").append(toIndentedString(sampleSize)).append("\n");
    sb.append("    samplesPerPattern: ").append(toIndentedString(samplesPerPattern)).append("\n");
    sb.append("    scaled: ").append(toIndentedString(scaled)).append("\n");
    sb.append("    timeBuckets: ").append(toIndentedString(timeBuckets)).append("\n");
    sb.append("    timezone: ").append(toIndentedString(timezone)).append("\n");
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
