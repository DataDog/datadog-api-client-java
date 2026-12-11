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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Aligned timestamp and value columns. */
@JsonPropertyOrder({
  RUMTimeseriesColumns.JSON_PROPERTY_TIMESTAMPS,
  RUMTimeseriesColumns.JSON_PROPERTY_VALUES
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMTimeseriesColumns {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_TIMESTAMPS = "timestamps";
  private List<String> timestamps = new ArrayList<>();

  public static final String JSON_PROPERTY_VALUES = "values";
  private Map<String, List<Double>> values = new HashMap<String, List<Double>>();

  public RUMTimeseriesColumns() {}

  @JsonCreator
  public RUMTimeseriesColumns(
      @JsonProperty(required = true, value = JSON_PROPERTY_TIMESTAMPS) List<String> timestamps,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUES)
          Map<String, List<Double>> values) {
    this.timestamps = timestamps;
    this.values = values;
  }

  public RUMTimeseriesColumns timestamps(List<String> timestamps) {
    this.timestamps = timestamps;
    return this;
  }

  public RUMTimeseriesColumns addTimestampsItem(String timestampsItem) {
    this.timestamps.add(timestampsItem);
    return this;
  }

  /**
   * Sorted Unix nanosecond timestamps encoded as decimal strings. Duplicate timestamps are
   * retained.
   *
   * @return timestamps
   */
  @JsonProperty(JSON_PROPERTY_TIMESTAMPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTimestamps() {
    return timestamps;
  }

  public void setTimestamps(List<String> timestamps) {
    this.timestamps = timestamps;
  }

  public RUMTimeseriesColumns values(Map<String, List<Double>> values) {
    this.values = values;
    return this;
  }

  public RUMTimeseriesColumns putValuesItem(String key, List<Double> valuesItem) {
    this.values.put(key, valuesItem);
    return this;
  }

  /**
   * Value columns keyed by signal dimension. Every column has the same length as the timestamp
   * array.
   *
   * @return values
   */
  @JsonProperty(JSON_PROPERTY_VALUES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, List<Double>> getValues() {
    return values;
  }

  public void setValues(Map<String, List<Double>> values) {
    this.values = values;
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
   * @return RUMTimeseriesColumns
   */
  @JsonAnySetter
  public RUMTimeseriesColumns putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RUMTimeseriesColumns object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMTimeseriesColumns rumTimeseriesColumns = (RUMTimeseriesColumns) o;
    return Objects.equals(this.timestamps, rumTimeseriesColumns.timestamps)
        && Objects.equals(this.values, rumTimeseriesColumns.values)
        && Objects.equals(this.additionalProperties, rumTimeseriesColumns.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(timestamps, values, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMTimeseriesColumns {\n");
    sb.append("    timestamps: ").append(toIndentedString(timestamps)).append("\n");
    sb.append("    values: ").append(toIndentedString(values)).append("\n");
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
