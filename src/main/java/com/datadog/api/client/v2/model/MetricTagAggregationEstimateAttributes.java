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

/**
 * Attributes of a tag aggregation estimate. Cardinalities are Ingested timeseries, without the
 * distribution multiplier.
 */
@JsonPropertyOrder({
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_CURRENT_INGESTED_CARDINALITY,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_ESTIMATED_AT,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_ESTIMATED_INGESTED_CARDINALITY,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_ESTIMATED_REDUCTION_RATIO,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_EXCLUDE_TAGS_MODE,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_METRIC_TYPE,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_STATUS,
  MetricTagAggregationEstimateAttributes.JSON_PROPERTY_TAGS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationEstimateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CURRENT_INGESTED_CARDINALITY =
      "current_ingested_cardinality";
  private Long currentIngestedCardinality;

  public static final String JSON_PROPERTY_ESTIMATED_AT = "estimated_at";
  private OffsetDateTime estimatedAt;

  public static final String JSON_PROPERTY_ESTIMATED_INGESTED_CARDINALITY =
      "estimated_ingested_cardinality";
  private Long estimatedIngestedCardinality;

  public static final String JSON_PROPERTY_ESTIMATED_REDUCTION_RATIO = "estimated_reduction_ratio";
  private Double estimatedReductionRatio;

  public static final String JSON_PROPERTY_EXCLUDE_TAGS_MODE = "exclude_tags_mode";
  private Boolean excludeTagsMode;

  public static final String JSON_PROPERTY_METRIC_TYPE = "metric_type";
  private String metricType;

  public static final String JSON_PROPERTY_STATUS = "status";
  private MetricTagAggregationEstimateStatus status;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public MetricTagAggregationEstimateAttributes() {}

  @JsonCreator
  public MetricTagAggregationEstimateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CURRENT_INGESTED_CARDINALITY)
          Long currentIngestedCardinality,
      @JsonProperty(required = true, value = JSON_PROPERTY_ESTIMATED_INGESTED_CARDINALITY)
          Long estimatedIngestedCardinality,
      @JsonProperty(required = true, value = JSON_PROPERTY_ESTIMATED_REDUCTION_RATIO)
          Double estimatedReductionRatio,
      @JsonProperty(required = true, value = JSON_PROPERTY_EXCLUDE_TAGS_MODE)
          Boolean excludeTagsMode,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS)
          MetricTagAggregationEstimateStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags) {
    this.currentIngestedCardinality = currentIngestedCardinality;
    if (currentIngestedCardinality != null) {}
    this.estimatedIngestedCardinality = estimatedIngestedCardinality;
    if (estimatedIngestedCardinality != null) {}
    this.estimatedReductionRatio = estimatedReductionRatio;
    if (estimatedReductionRatio != null) {}
    this.excludeTagsMode = excludeTagsMode;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.tags = tags;
  }

  public MetricTagAggregationEstimateAttributes currentIngestedCardinality(
      Long currentIngestedCardinality) {
    this.currentIngestedCardinality = currentIngestedCardinality;
    if (currentIngestedCardinality != null) {}
    return this;
  }

  /**
   * Ingested cardinality over the last hour. Null unless <code>status</code> is <code>ok</code>.
   *
   * @return currentIngestedCardinality
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CURRENT_INGESTED_CARDINALITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCurrentIngestedCardinality() {
    return currentIngestedCardinality;
  }

  public void setCurrentIngestedCardinality(Long currentIngestedCardinality) {
    this.currentIngestedCardinality = currentIngestedCardinality;
  }

  public MetricTagAggregationEstimateAttributes estimatedAt(OffsetDateTime estimatedAt) {
    this.estimatedAt = estimatedAt;
    return this;
  }

  /**
   * End of the window the estimate is based on. Only set when <code>status</code> is <code>ok
   * </code>.
   *
   * @return estimatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ESTIMATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getEstimatedAt() {
    return estimatedAt;
  }

  public void setEstimatedAt(OffsetDateTime estimatedAt) {
    this.estimatedAt = estimatedAt;
  }

  public MetricTagAggregationEstimateAttributes estimatedIngestedCardinality(
      Long estimatedIngestedCardinality) {
    this.estimatedIngestedCardinality = estimatedIngestedCardinality;
    if (estimatedIngestedCardinality != null) {}
    return this;
  }

  /**
   * Estimated Ingested cardinality once the Agent aggregates the metric. Null unless <code>status
   * </code> is <code>ok</code>.
   *
   * @return estimatedIngestedCardinality
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ESTIMATED_INGESTED_CARDINALITY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getEstimatedIngestedCardinality() {
    return estimatedIngestedCardinality;
  }

  public void setEstimatedIngestedCardinality(Long estimatedIngestedCardinality) {
    this.estimatedIngestedCardinality = estimatedIngestedCardinality;
  }

  public MetricTagAggregationEstimateAttributes estimatedReductionRatio(
      Double estimatedReductionRatio) {
    this.estimatedReductionRatio = estimatedReductionRatio;
    if (estimatedReductionRatio != null) {}
    return this;
  }

  /**
   * Estimated reduction: 1 minus estimated over current Ingested cardinality, between 0 and 1. Null
   * unless <code>status</code> is <code>ok</code>.
   *
   * @return estimatedReductionRatio
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ESTIMATED_REDUCTION_RATIO)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getEstimatedReductionRatio() {
    return estimatedReductionRatio;
  }

  public void setEstimatedReductionRatio(Double estimatedReductionRatio) {
    this.estimatedReductionRatio = estimatedReductionRatio;
  }

  public MetricTagAggregationEstimateAttributes excludeTagsMode(Boolean excludeTagsMode) {
    this.excludeTagsMode = excludeTagsMode;
    return this;
  }

  /**
   * Whether <code>tags</code> is an exclude list instead of an include list.
   *
   * @return excludeTagsMode
   */
  @JsonProperty(JSON_PROPERTY_EXCLUDE_TAGS_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getExcludeTagsMode() {
    return excludeTagsMode;
  }

  public void setExcludeTagsMode(Boolean excludeTagsMode) {
    this.excludeTagsMode = excludeTagsMode;
  }

  public MetricTagAggregationEstimateAttributes metricType(String metricType) {
    this.metricType = metricType;
    return this;
  }

  /**
   * Metric type.
   *
   * @return metricType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRIC_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMetricType() {
    return metricType;
  }

  public void setMetricType(String metricType) {
    this.metricType = metricType;
  }

  public MetricTagAggregationEstimateAttributes status(MetricTagAggregationEstimateStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * Why an estimate was or wasn't computed. Only <code>ok</code> carries cardinalities. - <code>
   * unsupported_metric_type</code>: Agent-side tag aggregation only applies to distributions and
   * rates. - <code>no_tag_configuration</code>: the metric has no tag configuration, or an empty
   * exclude list, so there is nothing to aggregate away. - <code>recently_configured</code>: the
   * tag configuration changed inside the estimation window. - <code>no_ingested_volume</code>: the
   * metric reported no Ingested cardinality over the last hour. - <code>no_cardinality_data</code>:
   * the estimator had no data for the metric over the estimation window. - <code>metric_not_found
   * </code>: the metric doesn't exist. - <code>error</code>: the estimate failed or didn't finish
   * in time; retrying may succeed.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricTagAggregationEstimateStatus getStatus() {
    return status;
  }

  public void setStatus(MetricTagAggregationEstimateStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public MetricTagAggregationEstimateAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public MetricTagAggregationEstimateAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags of the metric's tag configuration that the Agent aggregates down to. The Agent always
   * keeps <code>host</code>.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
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
   * @return MetricTagAggregationEstimateAttributes
   */
  @JsonAnySetter
  public MetricTagAggregationEstimateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationEstimateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationEstimateAttributes metricTagAggregationEstimateAttributes =
        (MetricTagAggregationEstimateAttributes) o;
    return Objects.equals(
            this.currentIngestedCardinality,
            metricTagAggregationEstimateAttributes.currentIngestedCardinality)
        && Objects.equals(this.estimatedAt, metricTagAggregationEstimateAttributes.estimatedAt)
        && Objects.equals(
            this.estimatedIngestedCardinality,
            metricTagAggregationEstimateAttributes.estimatedIngestedCardinality)
        && Objects.equals(
            this.estimatedReductionRatio,
            metricTagAggregationEstimateAttributes.estimatedReductionRatio)
        && Objects.equals(
            this.excludeTagsMode, metricTagAggregationEstimateAttributes.excludeTagsMode)
        && Objects.equals(this.metricType, metricTagAggregationEstimateAttributes.metricType)
        && Objects.equals(this.status, metricTagAggregationEstimateAttributes.status)
        && Objects.equals(this.tags, metricTagAggregationEstimateAttributes.tags)
        && Objects.equals(
            this.additionalProperties, metricTagAggregationEstimateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        currentIngestedCardinality,
        estimatedAt,
        estimatedIngestedCardinality,
        estimatedReductionRatio,
        excludeTagsMode,
        metricType,
        status,
        tags,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationEstimateAttributes {\n");
    sb.append("    currentIngestedCardinality: ")
        .append(toIndentedString(currentIngestedCardinality))
        .append("\n");
    sb.append("    estimatedAt: ").append(toIndentedString(estimatedAt)).append("\n");
    sb.append("    estimatedIngestedCardinality: ")
        .append(toIndentedString(estimatedIngestedCardinality))
        .append("\n");
    sb.append("    estimatedReductionRatio: ")
        .append(toIndentedString(estimatedReductionRatio))
        .append("\n");
    sb.append("    excludeTagsMode: ").append(toIndentedString(excludeTagsMode)).append("\n");
    sb.append("    metricType: ").append(toIndentedString(metricType)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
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
