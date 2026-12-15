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

/**
 * Metrics skipped by a create or update of a tag aggregation rule. Counts and messages are omitted
 * when no metric was skipped for that reason.
 */
@JsonPropertyOrder({
  MetricTagAggregationRuleMutationMeta.JSON_PROPERTY_METRICS_WITHOUT_CONFIG_COUNT,
  MetricTagAggregationRuleMutationMeta.JSON_PROPERTY_METRICS_WITHOUT_CONFIG_MESSAGE,
  MetricTagAggregationRuleMutationMeta.JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_COUNT,
  MetricTagAggregationRuleMutationMeta.JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_MESSAGE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationRuleMutationMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_METRICS_WITHOUT_CONFIG_COUNT =
      "metrics_without_config_count";
  private Long metricsWithoutConfigCount;

  public static final String JSON_PROPERTY_METRICS_WITHOUT_CONFIG_MESSAGE =
      "metrics_without_config_message";
  private String metricsWithoutConfigMessage;

  public static final String JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_COUNT =
      "unsupported_metric_type_count";
  private Long unsupportedMetricTypeCount;

  public static final String JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_MESSAGE =
      "unsupported_metric_type_message";
  private String unsupportedMetricTypeMessage;

  public MetricTagAggregationRuleMutationMeta metricsWithoutConfigCount(
      Long metricsWithoutConfigCount) {
    this.metricsWithoutConfigCount = metricsWithoutConfigCount;
    return this;
  }

  /**
   * Number of requested metrics skipped because they have no tag configuration.
   *
   * @return metricsWithoutConfigCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS_WITHOUT_CONFIG_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getMetricsWithoutConfigCount() {
    return metricsWithoutConfigCount;
  }

  public void setMetricsWithoutConfigCount(Long metricsWithoutConfigCount) {
    this.metricsWithoutConfigCount = metricsWithoutConfigCount;
  }

  public MetricTagAggregationRuleMutationMeta metricsWithoutConfigMessage(
      String metricsWithoutConfigMessage) {
    this.metricsWithoutConfigMessage = metricsWithoutConfigMessage;
    return this;
  }

  /**
   * Message about the metrics skipped for having no tag configuration.
   *
   * @return metricsWithoutConfigMessage
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS_WITHOUT_CONFIG_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMetricsWithoutConfigMessage() {
    return metricsWithoutConfigMessage;
  }

  public void setMetricsWithoutConfigMessage(String metricsWithoutConfigMessage) {
    this.metricsWithoutConfigMessage = metricsWithoutConfigMessage;
  }

  public MetricTagAggregationRuleMutationMeta unsupportedMetricTypeCount(
      Long unsupportedMetricTypeCount) {
    this.unsupportedMetricTypeCount = unsupportedMetricTypeCount;
    return this;
  }

  /**
   * Number of requested metrics skipped because they are not distributions or rates submitted
   * through the Datadog Agent.
   *
   * @return unsupportedMetricTypeCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getUnsupportedMetricTypeCount() {
    return unsupportedMetricTypeCount;
  }

  public void setUnsupportedMetricTypeCount(Long unsupportedMetricTypeCount) {
    this.unsupportedMetricTypeCount = unsupportedMetricTypeCount;
  }

  public MetricTagAggregationRuleMutationMeta unsupportedMetricTypeMessage(
      String unsupportedMetricTypeMessage) {
    this.unsupportedMetricTypeMessage = unsupportedMetricTypeMessage;
    return this;
  }

  /**
   * Message about the metrics skipped for their type or origin.
   *
   * @return unsupportedMetricTypeMessage
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UNSUPPORTED_METRIC_TYPE_MESSAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUnsupportedMetricTypeMessage() {
    return unsupportedMetricTypeMessage;
  }

  public void setUnsupportedMetricTypeMessage(String unsupportedMetricTypeMessage) {
    this.unsupportedMetricTypeMessage = unsupportedMetricTypeMessage;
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
   * @return MetricTagAggregationRuleMutationMeta
   */
  @JsonAnySetter
  public MetricTagAggregationRuleMutationMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationRuleMutationMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationRuleMutationMeta metricTagAggregationRuleMutationMeta =
        (MetricTagAggregationRuleMutationMeta) o;
    return Objects.equals(
            this.metricsWithoutConfigCount,
            metricTagAggregationRuleMutationMeta.metricsWithoutConfigCount)
        && Objects.equals(
            this.metricsWithoutConfigMessage,
            metricTagAggregationRuleMutationMeta.metricsWithoutConfigMessage)
        && Objects.equals(
            this.unsupportedMetricTypeCount,
            metricTagAggregationRuleMutationMeta.unsupportedMetricTypeCount)
        && Objects.equals(
            this.unsupportedMetricTypeMessage,
            metricTagAggregationRuleMutationMeta.unsupportedMetricTypeMessage)
        && Objects.equals(
            this.additionalProperties, metricTagAggregationRuleMutationMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        metricsWithoutConfigCount,
        metricsWithoutConfigMessage,
        unsupportedMetricTypeCount,
        unsupportedMetricTypeMessage,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationRuleMutationMeta {\n");
    sb.append("    metricsWithoutConfigCount: ")
        .append(toIndentedString(metricsWithoutConfigCount))
        .append("\n");
    sb.append("    metricsWithoutConfigMessage: ")
        .append(toIndentedString(metricsWithoutConfigMessage))
        .append("\n");
    sb.append("    unsupportedMetricTypeCount: ")
        .append(toIndentedString(unsupportedMetricTypeCount))
        .append("\n");
    sb.append("    unsupportedMetricTypeMessage: ")
        .append(toIndentedString(unsupportedMetricTypeMessage))
        .append("\n");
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
