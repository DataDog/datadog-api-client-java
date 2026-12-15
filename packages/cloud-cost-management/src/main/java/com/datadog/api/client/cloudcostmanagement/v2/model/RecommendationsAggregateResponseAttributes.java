/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/** The aggregation results. */
@JsonPropertyOrder({RecommendationsAggregateResponseAttributes.JSON_PROPERTY_BUCKETS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateResponseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BUCKETS = "buckets";
  private List<RecommendationsAggregateBucket> buckets = new ArrayList<>();

  public RecommendationsAggregateResponseAttributes() {}

  @JsonCreator
  public RecommendationsAggregateResponseAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_BUCKETS)
          List<RecommendationsAggregateBucket> buckets) {
    this.buckets = buckets;
    for (RecommendationsAggregateBucket item : buckets) {
      this.unparsed |= item.unparsed;
    }
  }

  public RecommendationsAggregateResponseAttributes buckets(
      List<RecommendationsAggregateBucket> buckets) {
    this.buckets = buckets;
    for (RecommendationsAggregateBucket item : buckets) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public RecommendationsAggregateResponseAttributes addBucketsItem(
      RecommendationsAggregateBucket bucketsItem) {
    this.buckets.add(bucketsItem);
    this.unparsed |= bucketsItem.unparsed;
    return this;
  }

  /**
   * The buckets, ordered by the first <code>group_by</code> field, then by each following field
   * within it. Empty when no recommendation matched.
   *
   * @return buckets
   */
  @JsonProperty(JSON_PROPERTY_BUCKETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<RecommendationsAggregateBucket> getBuckets() {
    return buckets;
  }

  public void setBuckets(List<RecommendationsAggregateBucket> buckets) {
    this.buckets = buckets;
    if (buckets != null) {
      for (RecommendationsAggregateBucket item : buckets) {
        this.unparsed |= item.unparsed;
      }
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
   * @return RecommendationsAggregateResponseAttributes
   */
  @JsonAnySetter
  public RecommendationsAggregateResponseAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this RecommendationsAggregateResponseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateResponseAttributes recommendationsAggregateResponseAttributes =
        (RecommendationsAggregateResponseAttributes) o;
    return Objects.equals(this.buckets, recommendationsAggregateResponseAttributes.buckets)
        && Objects.equals(
            this.additionalProperties,
            recommendationsAggregateResponseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(buckets, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateResponseAttributes {\n");
    sb.append("    buckets: ").append(toIndentedString(buckets)).append("\n");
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
