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

/** Attributes of a metric in a tag aggregation rule. */
@JsonPropertyOrder({
  MetricTagAggregationRuleMetricAttributes.JSON_PROPERTY_EXCLUDE_TAGS_MODE,
  MetricTagAggregationRuleMetricAttributes.JSON_PROPERTY_TAGS,
  MetricTagAggregationRuleMetricAttributes.JSON_PROPERTY_UPDATED_TIMESTAMP
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricTagAggregationRuleMetricAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXCLUDE_TAGS_MODE = "exclude_tags_mode";
  private Boolean excludeTagsMode;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_UPDATED_TIMESTAMP = "updated_timestamp";
  private Long updatedTimestamp;

  public MetricTagAggregationRuleMetricAttributes() {}

  @JsonCreator
  public MetricTagAggregationRuleMetricAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_EXCLUDE_TAGS_MODE)
          Boolean excludeTagsMode,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_UPDATED_TIMESTAMP)
          Long updatedTimestamp) {
    this.excludeTagsMode = excludeTagsMode;
    this.tags = tags;
    this.updatedTimestamp = updatedTimestamp;
  }

  public MetricTagAggregationRuleMetricAttributes excludeTagsMode(Boolean excludeTagsMode) {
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

  public MetricTagAggregationRuleMetricAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public MetricTagAggregationRuleMetricAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags the Agent aggregates the metric down to, copied from the metric's tag configuration when
   * the metric was added to the rule. Empty when that tag configuration had no tags. The Agent
   * always keeps <code>host</code>.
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

  public MetricTagAggregationRuleMetricAttributes updatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
    return this;
  }

  /**
   * When the metric was added to the rule in Unix seconds.
   *
   * @return updatedTimestamp
   */
  @JsonProperty(JSON_PROPERTY_UPDATED_TIMESTAMP)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getUpdatedTimestamp() {
    return updatedTimestamp;
  }

  public void setUpdatedTimestamp(Long updatedTimestamp) {
    this.updatedTimestamp = updatedTimestamp;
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
   * @return MetricTagAggregationRuleMetricAttributes
   */
  @JsonAnySetter
  public MetricTagAggregationRuleMetricAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricTagAggregationRuleMetricAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricTagAggregationRuleMetricAttributes metricTagAggregationRuleMetricAttributes =
        (MetricTagAggregationRuleMetricAttributes) o;
    return Objects.equals(
            this.excludeTagsMode, metricTagAggregationRuleMetricAttributes.excludeTagsMode)
        && Objects.equals(this.tags, metricTagAggregationRuleMetricAttributes.tags)
        && Objects.equals(
            this.updatedTimestamp, metricTagAggregationRuleMetricAttributes.updatedTimestamp)
        && Objects.equals(
            this.additionalProperties,
            metricTagAggregationRuleMetricAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(excludeTagsMode, tags, updatedTimestamp, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricTagAggregationRuleMetricAttributes {\n");
    sb.append("    excludeTagsMode: ").append(toIndentedString(excludeTagsMode)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    updatedTimestamp: ").append(toIndentedString(updatedTimestamp)).append("\n");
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
