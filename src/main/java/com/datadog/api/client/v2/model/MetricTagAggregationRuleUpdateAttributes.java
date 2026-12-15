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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Tag aggregation rule update attributes. */
@JsonPropertyOrder({
  MetricTagAggregationRuleUpdateAttributes.JSON_PROPERTY_METRICS_TO_ADD,
  MetricTagAggregationRuleUpdateAttributes.JSON_PROPERTY_METRICS_TO_REMOVE,
  MetricTagAggregationRuleUpdateAttributes.JSON_PROPERTY_RULE_NAME
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationRuleUpdateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_METRICS_TO_ADD = "metrics_to_add";
  private List<String> metricsToAdd = null;

  public static final String JSON_PROPERTY_METRICS_TO_REMOVE = "metrics_to_remove";
  private List<String> metricsToRemove = null;

  public static final String JSON_PROPERTY_RULE_NAME = "rule_name";
  private String ruleName;

  public MetricTagAggregationRuleUpdateAttributes metricsToAdd(List<String> metricsToAdd) {
    this.metricsToAdd = metricsToAdd;
    return this;
  }

  public MetricTagAggregationRuleUpdateAttributes addMetricsToAddItem(String metricsToAddItem) {
    if (this.metricsToAdd == null) {
      this.metricsToAdd = new ArrayList<>();
    }
    this.metricsToAdd.add(metricsToAddItem);
    return this;
  }

  /**
   * Names of the metrics to add. Metrics already in the rule are ignored; the others are skipped as
   * on create.
   *
   * @return metricsToAdd
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS_TO_ADD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMetricsToAdd() {
    return metricsToAdd;
  }

  public void setMetricsToAdd(List<String> metricsToAdd) {
    this.metricsToAdd = metricsToAdd;
  }

  public MetricTagAggregationRuleUpdateAttributes metricsToRemove(List<String> metricsToRemove) {
    this.metricsToRemove = metricsToRemove;
    return this;
  }

  public MetricTagAggregationRuleUpdateAttributes addMetricsToRemoveItem(
      String metricsToRemoveItem) {
    if (this.metricsToRemove == null) {
      this.metricsToRemove = new ArrayList<>();
    }
    this.metricsToRemove.add(metricsToRemoveItem);
    return this;
  }

  /**
   * Names of the metrics to remove.
   *
   * @return metricsToRemove
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_METRICS_TO_REMOVE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMetricsToRemove() {
    return metricsToRemove;
  }

  public void setMetricsToRemove(List<String> metricsToRemove) {
    this.metricsToRemove = metricsToRemove;
  }

  public MetricTagAggregationRuleUpdateAttributes ruleName(String ruleName) {
    this.ruleName = ruleName;
    return this;
  }

  /**
   * New name of the tag aggregation rule. The name is kept when omitted or empty.
   *
   * @return ruleName
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RULE_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRuleName() {
    return ruleName;
  }

  public void setRuleName(String ruleName) {
    this.ruleName = ruleName;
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
   * @return MetricTagAggregationRuleUpdateAttributes
   */
  @JsonAnySetter
  public MetricTagAggregationRuleUpdateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationRuleUpdateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationRuleUpdateAttributes metricTagAggregationRuleUpdateAttributes =
        (MetricTagAggregationRuleUpdateAttributes) o;
    return Objects.equals(this.metricsToAdd, metricTagAggregationRuleUpdateAttributes.metricsToAdd)
        && Objects.equals(
            this.metricsToRemove, metricTagAggregationRuleUpdateAttributes.metricsToRemove)
        && Objects.equals(this.ruleName, metricTagAggregationRuleUpdateAttributes.ruleName)
        && Objects.equals(
            this.additionalProperties,
            metricTagAggregationRuleUpdateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(metricsToAdd, metricsToRemove, ruleName, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationRuleUpdateAttributes {\n");
    sb.append("    metricsToAdd: ").append(toIndentedString(metricsToAdd)).append("\n");
    sb.append("    metricsToRemove: ").append(toIndentedString(metricsToRemove)).append("\n");
    sb.append("    ruleName: ").append(toIndentedString(ruleName)).append("\n");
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
