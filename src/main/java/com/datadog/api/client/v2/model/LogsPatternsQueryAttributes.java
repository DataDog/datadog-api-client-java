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

/** Status and results of a logs patterns query. */
@JsonPropertyOrder({
  LogsPatternsQueryAttributes.JSON_PROPERTY_LOG_COUNT,
  LogsPatternsQueryAttributes.JSON_PROPERTY_PATTERN_COUNT,
  LogsPatternsQueryAttributes.JSON_PROPERTY_PATTERNS,
  LogsPatternsQueryAttributes.JSON_PROPERTY_SAMPLING,
  LogsPatternsQueryAttributes.JSON_PROPERTY_STATUS,
  LogsPatternsQueryAttributes.JSON_PROPERTY_TIME_RANGE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPatternsQueryAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LOG_COUNT = "log_count";
  private Long logCount;

  public static final String JSON_PROPERTY_PATTERN_COUNT = "pattern_count";
  private Long patternCount;

  public static final String JSON_PROPERTY_PATTERNS = "patterns";
  private List<LogsPattern> patterns = null;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private LogsPatternsQuerySampling sampling;

  public static final String JSON_PROPERTY_STATUS = "status";
  private LogsPatternsQueryStatus status;

  public static final String JSON_PROPERTY_TIME_RANGE = "time_range";
  private LogsPatternsQueryTimeRange timeRange;

  public LogsPatternsQueryAttributes() {}

  @JsonCreator
  public LogsPatternsQueryAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) LogsPatternsQueryStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TIME_RANGE)
          LogsPatternsQueryTimeRange timeRange) {
    this.status = status;
    this.unparsed |= !status.isValid();
    this.timeRange = timeRange;
    this.unparsed |= timeRange.unparsed;
  }

  public LogsPatternsQueryAttributes logCount(Long logCount) {
    this.logCount = logCount;
    return this;
  }

  /**
   * Number of logs matching the query.
   *
   * @return logCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOG_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLogCount() {
    return logCount;
  }

  public void setLogCount(Long logCount) {
    this.logCount = logCount;
  }

  public LogsPatternsQueryAttributes patternCount(Long patternCount) {
    this.patternCount = patternCount;
    return this;
  }

  /**
   * Number of patterns found, including the ones not returned in <code>patterns</code>.
   *
   * @return patternCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PATTERN_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getPatternCount() {
    return patternCount;
  }

  public void setPatternCount(Long patternCount) {
    this.patternCount = patternCount;
  }

  public LogsPatternsQueryAttributes patterns(List<LogsPattern> patterns) {
    this.patterns = patterns;
    if (patterns != null) {
      for (LogsPattern item : patterns) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public LogsPatternsQueryAttributes addPatternsItem(LogsPattern patternsItem) {
    if (this.patterns == null) {
      this.patterns = new ArrayList<>();
    }
    this.patterns.add(patternsItem);
    this.unparsed |= patternsItem.unparsed;
    return this;
  }

  /**
   * Patterns, from the most to the least frequent.
   *
   * @return patterns
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PATTERNS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<LogsPattern> getPatterns() {
    return patterns;
  }

  public void setPatterns(List<LogsPattern> patterns) {
    this.patterns = patterns;
    if (patterns != null) {
      for (LogsPattern item : patterns) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public LogsPatternsQueryAttributes sampling(LogsPatternsQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * How the sample used to compute the patterns relates to all matching logs. Only returned when
   * <code>options.scaled</code> is <code>true</code>.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LogsPatternsQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(LogsPatternsQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public LogsPatternsQueryAttributes status(LogsPatternsQueryStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Execution status of the query. While it is <code>running</code>, poll the query to get more
   * complete results.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LogsPatternsQueryStatus getStatus() {
    return status;
  }

  public void setStatus(LogsPatternsQueryStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public LogsPatternsQueryAttributes timeRange(LogsPatternsQueryTimeRange timeRange) {
    this.timeRange = timeRange;
    this.unparsed |= timeRange.unparsed;
    return this;
  }

  /**
   * Time range of the query, with relative bounds such as <code>now-15m</code> resolved when the
   * query started. The time buckets split it into equal intervals: with <code>n</code> buckets,
   * bucket <code>i</code> (from <code>0</code>) starts at <code>from + i * (to - from) / n</code>.
   *
   * @return timeRange
   */
  @JsonProperty(JSON_PROPERTY_TIME_RANGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LogsPatternsQueryTimeRange getTimeRange() {
    return timeRange;
  }

  public void setTimeRange(LogsPatternsQueryTimeRange timeRange) {
    this.timeRange = timeRange;
    if (timeRange != null) {
      this.unparsed |= timeRange.unparsed;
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
   * @return LogsPatternsQueryAttributes
   */
  @JsonAnySetter
  public LogsPatternsQueryAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPatternsQueryAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPatternsQueryAttributes logsPatternsQueryAttributes = (LogsPatternsQueryAttributes) o;
    return Objects.equals(this.logCount, logsPatternsQueryAttributes.logCount)
        && Objects.equals(this.patternCount, logsPatternsQueryAttributes.patternCount)
        && Objects.equals(this.patterns, logsPatternsQueryAttributes.patterns)
        && Objects.equals(this.sampling, logsPatternsQueryAttributes.sampling)
        && Objects.equals(this.status, logsPatternsQueryAttributes.status)
        && Objects.equals(this.timeRange, logsPatternsQueryAttributes.timeRange)
        && Objects.equals(
            this.additionalProperties, logsPatternsQueryAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        logCount, patternCount, patterns, sampling, status, timeRange, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPatternsQueryAttributes {\n");
    sb.append("    logCount: ").append(toIndentedString(logCount)).append("\n");
    sb.append("    patternCount: ").append(toIndentedString(patternCount)).append("\n");
    sb.append("    patterns: ").append(toIndentedString(patterns)).append("\n");
    sb.append("    sampling: ").append(toIndentedString(sampling)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    timeRange: ").append(toIndentedString(timeRange)).append("\n");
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
