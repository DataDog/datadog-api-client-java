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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** A pattern and the logs that match it. */
@JsonPropertyOrder({
  LogsPattern.JSON_PROPERTY_ESTIMATED_COUNT,
  LogsPattern.JSON_PROPERTY_ESTIMATED_COUNT_BY_TIME_BUCKET,
  LogsPattern.JSON_PROPERTY_FIRST_SEEN,
  LogsPattern.JSON_PROPERTY_GROUP,
  LogsPattern.JSON_PROPERTY_LAST_SEEN,
  LogsPattern.JSON_PROPERTY_PATTERN,
  LogsPattern.JSON_PROPERTY_PERCENT_OF_LOGS,
  LogsPattern.JSON_PROPERTY_QUERY,
  LogsPattern.JSON_PROPERTY_RANK,
  LogsPattern.JSON_PROPERTY_SAMPLED_COUNT,
  LogsPattern.JSON_PROPERTY_SAMPLED_COUNT_BY_TIME_BUCKET,
  LogsPattern.JSON_PROPERTY_SAMPLES,
  LogsPattern.JSON_PROPERTY_TOP_INDEX
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LogsPattern {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ESTIMATED_COUNT = "estimated_count";
  private LogsPatternCountEstimate estimatedCount;

  public static final String JSON_PROPERTY_ESTIMATED_COUNT_BY_TIME_BUCKET =
      "estimated_count_by_time_bucket";
  private List<LogsPatternCountEstimate> estimatedCountByTimeBucket = null;

  public static final String JSON_PROPERTY_FIRST_SEEN = "first_seen";
  private OffsetDateTime firstSeen;

  public static final String JSON_PROPERTY_GROUP = "group";
  private Map<String, String> group = new HashMap<String, String>();

  public static final String JSON_PROPERTY_LAST_SEEN = "last_seen";
  private OffsetDateTime lastSeen;

  public static final String JSON_PROPERTY_PATTERN = "pattern";
  private String pattern;

  public static final String JSON_PROPERTY_PERCENT_OF_LOGS = "percent_of_logs";
  private Double percentOfLogs;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_RANK = "rank";
  private Long rank;

  public static final String JSON_PROPERTY_SAMPLED_COUNT = "sampled_count";
  private Long sampledCount;

  public static final String JSON_PROPERTY_SAMPLED_COUNT_BY_TIME_BUCKET =
      "sampled_count_by_time_bucket";
  private List<Long> sampledCountByTimeBucket = new ArrayList<>();

  public static final String JSON_PROPERTY_SAMPLES = "samples";
  private List<LogsPatternSample> samples = new ArrayList<>();

  public static final String JSON_PROPERTY_TOP_INDEX = "top_index";
  private LogsPatternTopIndex topIndex;

  public LogsPattern() {}

  @JsonCreator
  public LogsPattern(
      @JsonProperty(required = true, value = JSON_PROPERTY_FIRST_SEEN) OffsetDateTime firstSeen,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUP) Map<String, String> group,
      @JsonProperty(required = true, value = JSON_PROPERTY_LAST_SEEN) OffsetDateTime lastSeen,
      @JsonProperty(required = true, value = JSON_PROPERTY_PATTERN) String pattern,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_RANK) Long rank,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLED_COUNT) Long sampledCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLED_COUNT_BY_TIME_BUCKET)
          List<Long> sampledCountByTimeBucket,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLES)
          List<LogsPatternSample> samples) {
    this.firstSeen = firstSeen;
    this.group = group;
    this.lastSeen = lastSeen;
    this.pattern = pattern;
    this.query = query;
    this.rank = rank;
    this.sampledCount = sampledCount;
    this.sampledCountByTimeBucket = sampledCountByTimeBucket;
    this.samples = samples;
    for (LogsPatternSample item : samples) {
      this.unparsed |= item.unparsed;
    }
  }

  public LogsPattern estimatedCount(LogsPatternCountEstimate estimatedCount) {
    this.estimatedCount = estimatedCount;
    this.unparsed |= estimatedCount.unparsed;
    return this;
  }

  /**
   * Number of logs extrapolated from the sample to all matching logs.
   *
   * @return estimatedCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ESTIMATED_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LogsPatternCountEstimate getEstimatedCount() {
    return estimatedCount;
  }

  public void setEstimatedCount(LogsPatternCountEstimate estimatedCount) {
    this.estimatedCount = estimatedCount;
    if (estimatedCount != null) {
      this.unparsed |= estimatedCount.unparsed;
    }
  }

  public LogsPattern estimatedCountByTimeBucket(
      List<LogsPatternCountEstimate> estimatedCountByTimeBucket) {
    this.estimatedCountByTimeBucket = estimatedCountByTimeBucket;
    if (estimatedCountByTimeBucket != null) {
      for (LogsPatternCountEstimate item : estimatedCountByTimeBucket) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public LogsPattern addEstimatedCountByTimeBucketItem(
      LogsPatternCountEstimate estimatedCountByTimeBucketItem) {
    if (this.estimatedCountByTimeBucket == null) {
      this.estimatedCountByTimeBucket = new ArrayList<>();
    }
    this.estimatedCountByTimeBucket.add(estimatedCountByTimeBucketItem);
    this.unparsed |= estimatedCountByTimeBucketItem.unparsed;
    return this;
  }

  /**
   * Estimated number of matching logs that belong to the pattern, for each time bucket. Only
   * returned when <code>options.scaled</code> is <code>true</code>.
   *
   * @return estimatedCountByTimeBucket
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ESTIMATED_COUNT_BY_TIME_BUCKET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<LogsPatternCountEstimate> getEstimatedCountByTimeBucket() {
    return estimatedCountByTimeBucket;
  }

  public void setEstimatedCountByTimeBucket(
      List<LogsPatternCountEstimate> estimatedCountByTimeBucket) {
    this.estimatedCountByTimeBucket = estimatedCountByTimeBucket;
    if (estimatedCountByTimeBucket != null) {
      for (LogsPatternCountEstimate item : estimatedCountByTimeBucket) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public LogsPattern firstSeen(OffsetDateTime firstSeen) {
    this.firstSeen = firstSeen;
    return this;
  }

  /**
   * Timestamp of the oldest sampled log that matches the pattern.
   *
   * @return firstSeen
   */
  @JsonProperty(JSON_PROPERTY_FIRST_SEEN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getFirstSeen() {
    return firstSeen;
  }

  public void setFirstSeen(OffsetDateTime firstSeen) {
    this.firstSeen = firstSeen;
  }

  public LogsPattern group(Map<String, String> group) {
    this.group = group;
    return this;
  }

  public LogsPattern putGroupItem(String key, String groupItem) {
    this.group.put(key, groupItem);
    return this;
  }

  /**
   * Values of the <code>group_by</code> attributes shared by the logs of the pattern. Empty when
   * <code>group_by</code> is an empty array.
   *
   * @return group
   */
  @JsonProperty(JSON_PROPERTY_GROUP)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, String> getGroup() {
    return group;
  }

  public void setGroup(Map<String, String> group) {
    this.group = group;
  }

  public LogsPattern lastSeen(OffsetDateTime lastSeen) {
    this.lastSeen = lastSeen;
    return this;
  }

  /**
   * Timestamp of the most recent sampled log that matches the pattern.
   *
   * @return lastSeen
   */
  @JsonProperty(JSON_PROPERTY_LAST_SEEN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getLastSeen() {
    return lastSeen;
  }

  public void setLastSeen(OffsetDateTime lastSeen) {
    this.lastSeen = lastSeen;
  }

  public LogsPattern pattern(String pattern) {
    this.pattern = pattern;
    return this;
  }

  /**
   * Text of the logs, with its variable parts replaced by wildcards (<code>*</code>).
   *
   * @return pattern
   */
  @JsonProperty(JSON_PROPERTY_PATTERN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPattern() {
    return pattern;
  }

  public void setPattern(String pattern) {
    this.pattern = pattern;
  }

  public LogsPattern percentOfLogs(Double percentOfLogs) {
    this.percentOfLogs = percentOfLogs;
    return this;
  }

  /**
   * Share of the matching logs that belong to the pattern, between 0 and 100. Only returned when
   * <code>options.scaled</code> is <code>true</code>.
   *
   * @return percentOfLogs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PERCENT_OF_LOGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getPercentOfLogs() {
    return percentOfLogs;
  }

  public void setPercentOfLogs(Double percentOfLogs) {
    this.percentOfLogs = percentOfLogs;
  }

  public LogsPattern query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Search query that matches the logs of the pattern.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public LogsPattern rank(Long rank) {
    this.rank = rank;
    return this;
  }

  /**
   * Position of the pattern, starting at 1 for the most frequent one.
   *
   * @return rank
   */
  @JsonProperty(JSON_PROPERTY_RANK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRank() {
    return rank;
  }

  public void setRank(Long rank) {
    this.rank = rank;
  }

  public LogsPattern sampledCount(Long sampledCount) {
    this.sampledCount = sampledCount;
    return this;
  }

  /**
   * Number of sampled logs that match the pattern.
   *
   * @return sampledCount
   */
  @JsonProperty(JSON_PROPERTY_SAMPLED_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSampledCount() {
    return sampledCount;
  }

  public void setSampledCount(Long sampledCount) {
    this.sampledCount = sampledCount;
  }

  public LogsPattern sampledCountByTimeBucket(List<Long> sampledCountByTimeBucket) {
    this.sampledCountByTimeBucket = sampledCountByTimeBucket;
    return this;
  }

  public LogsPattern addSampledCountByTimeBucketItem(Long sampledCountByTimeBucketItem) {
    this.sampledCountByTimeBucket.add(sampledCountByTimeBucketItem);
    return this;
  }

  /**
   * Number of sampled logs that match the pattern, for each time bucket, from the oldest to the
   * most recent. See <code>data.attributes.time_range</code> for the bucket bounds.
   *
   * @return sampledCountByTimeBucket
   */
  @JsonProperty(JSON_PROPERTY_SAMPLED_COUNT_BY_TIME_BUCKET)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<Long> getSampledCountByTimeBucket() {
    return sampledCountByTimeBucket;
  }

  public void setSampledCountByTimeBucket(List<Long> sampledCountByTimeBucket) {
    this.sampledCountByTimeBucket = sampledCountByTimeBucket;
  }

  public LogsPattern samples(List<LogsPatternSample> samples) {
    this.samples = samples;
    for (LogsPatternSample item : samples) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public LogsPattern addSamplesItem(LogsPatternSample samplesItem) {
    this.samples.add(samplesItem);
    this.unparsed |= samplesItem.unparsed;
    return this;
  }

  /**
   * Sample logs that match the pattern.
   *
   * @return samples
   */
  @JsonProperty(JSON_PROPERTY_SAMPLES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<LogsPatternSample> getSamples() {
    return samples;
  }

  public void setSamples(List<LogsPatternSample> samples) {
    this.samples = samples;
    if (samples != null) {
      for (LogsPatternSample item : samples) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public LogsPattern topIndex(LogsPatternTopIndex topIndex) {
    this.topIndex = topIndex;
    this.unparsed |= topIndex.unparsed;
    return this;
  }

  /**
   * Index that holds the most sampled logs of the pattern.
   *
   * @return topIndex
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOP_INDEX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LogsPatternTopIndex getTopIndex() {
    return topIndex;
  }

  public void setTopIndex(LogsPatternTopIndex topIndex) {
    this.topIndex = topIndex;
    if (topIndex != null) {
      this.unparsed |= topIndex.unparsed;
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
   * @return LogsPattern
   */
  @JsonAnySetter
  public LogsPattern putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LogsPattern object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LogsPattern logsPattern = (LogsPattern) o;
    return Objects.equals(this.estimatedCount, logsPattern.estimatedCount)
        && Objects.equals(this.estimatedCountByTimeBucket, logsPattern.estimatedCountByTimeBucket)
        && Objects.equals(this.firstSeen, logsPattern.firstSeen)
        && Objects.equals(this.group, logsPattern.group)
        && Objects.equals(this.lastSeen, logsPattern.lastSeen)
        && Objects.equals(this.pattern, logsPattern.pattern)
        && Objects.equals(this.percentOfLogs, logsPattern.percentOfLogs)
        && Objects.equals(this.query, logsPattern.query)
        && Objects.equals(this.rank, logsPattern.rank)
        && Objects.equals(this.sampledCount, logsPattern.sampledCount)
        && Objects.equals(this.sampledCountByTimeBucket, logsPattern.sampledCountByTimeBucket)
        && Objects.equals(this.samples, logsPattern.samples)
        && Objects.equals(this.topIndex, logsPattern.topIndex)
        && Objects.equals(this.additionalProperties, logsPattern.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        estimatedCount,
        estimatedCountByTimeBucket,
        firstSeen,
        group,
        lastSeen,
        pattern,
        percentOfLogs,
        query,
        rank,
        sampledCount,
        sampledCountByTimeBucket,
        samples,
        topIndex,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LogsPattern {\n");
    sb.append("    estimatedCount: ").append(toIndentedString(estimatedCount)).append("\n");
    sb.append("    estimatedCountByTimeBucket: ")
        .append(toIndentedString(estimatedCountByTimeBucket))
        .append("\n");
    sb.append("    firstSeen: ").append(toIndentedString(firstSeen)).append("\n");
    sb.append("    group: ").append(toIndentedString(group)).append("\n");
    sb.append("    lastSeen: ").append(toIndentedString(lastSeen)).append("\n");
    sb.append("    pattern: ").append(toIndentedString(pattern)).append("\n");
    sb.append("    percentOfLogs: ").append(toIndentedString(percentOfLogs)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    rank: ").append(toIndentedString(rank)).append("\n");
    sb.append("    sampledCount: ").append(toIndentedString(sampledCount)).append("\n");
    sb.append("    sampledCountByTimeBucket: ")
        .append(toIndentedString(sampledCountByTimeBucket))
        .append("\n");
    sb.append("    samples: ").append(toIndentedString(samples)).append("\n");
    sb.append("    topIndex: ").append(toIndentedString(topIndex)).append("\n");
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
