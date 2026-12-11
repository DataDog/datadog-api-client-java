/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** Aggregations for the requested session timeseries. */
@JsonPropertyOrder({
  RUMTimeseriesAggregateAttributes.JSON_PROPERTY_AGGREGATIONS,
  RUMTimeseriesAggregateAttributes.JSON_PROPERTY_COUNT,
  RUMTimeseriesAggregateAttributes.JSON_PROPERTY_NAME,
  RUMTimeseriesAggregateAttributes.JSON_PROPERTY_SCHEMA
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMTimeseriesAggregateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATIONS = "aggregations";
  private Map<String, Map<String, Double>> aggregations =
      new HashMap<String, Map<String, Double>>();

  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_SCHEMA = "schema";
  private String schema;

  public RUMTimeseriesAggregateAttributes() {}

  @JsonCreator
  public RUMTimeseriesAggregateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATIONS)
          Map<String, Map<String, Double>> aggregations,
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCHEMA) String schema) {
    this.aggregations = aggregations;
    this.count = count;
    this.name = name;
    this.schema = schema;
  }

  public RUMTimeseriesAggregateAttributes aggregations(
      Map<String, Map<String, Double>> aggregations) {
    this.aggregations = aggregations;
    return this;
  }

  public RUMTimeseriesAggregateAttributes putAggregationsItem(
      String key, Map<String, Double> aggregationsItem) {
    this.aggregations.put(key, aggregationsItem);
    return this;
  }

  /**
   * Aggregation results keyed by value column name.
   *
   * @return aggregations
   */
  @JsonProperty(JSON_PROPERTY_AGGREGATIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Map<String, Double>> getAggregations() {
    return aggregations;
  }

  public void setAggregations(Map<String, Map<String, Double>> aggregations) {
    this.aggregations = aggregations;
  }

  public RUMTimeseriesAggregateAttributes count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of timestamps included in the aggregation window.
   *
   * @return count
   */
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getCount() {
    return count;
  }

  public void setCount(Long count) {
    this.count = count;
  }

  public RUMTimeseriesAggregateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Requested timeseries name.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public RUMTimeseriesAggregateAttributes schema(String schema) {
    this.schema = schema;
    return this;
  }

  /**
   * Stored timeseries schema (<code>object-v2</code>).
   *
   * @return schema
   */
  @JsonProperty(JSON_PROPERTY_SCHEMA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSchema() {
    return schema;
  }

  public void setSchema(String schema) {
    this.schema = schema;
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
   * @return RUMTimeseriesAggregateAttributes
   */
  @JsonAnySetter
  public RUMTimeseriesAggregateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RUMTimeseriesAggregateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMTimeseriesAggregateAttributes rumTimeseriesAggregateAttributes =
        (RUMTimeseriesAggregateAttributes) o;
    return Objects.equals(this.aggregations, rumTimeseriesAggregateAttributes.aggregations)
        && Objects.equals(this.count, rumTimeseriesAggregateAttributes.count)
        && Objects.equals(this.name, rumTimeseriesAggregateAttributes.name)
        && Objects.equals(this.schema, rumTimeseriesAggregateAttributes.schema)
        && Objects.equals(
            this.additionalProperties, rumTimeseriesAggregateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregations, count, name, schema, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMTimeseriesAggregateAttributes {\n");
    sb.append("    aggregations: ").append(toIndentedString(aggregations)).append("\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    schema: ").append(toIndentedString(schema)).append("\n");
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
