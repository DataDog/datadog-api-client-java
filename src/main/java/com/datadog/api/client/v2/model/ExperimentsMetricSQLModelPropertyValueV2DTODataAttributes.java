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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Fields of a metric SQL model property value. */
@JsonPropertyOrder({
  ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes.JSON_PROPERTY_COUNT,
  ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes.JSON_PROPERTY_PIPELINE_COLUMN_SUFFIX,
  ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COUNT = "count";
  private Long count;

  public static final String JSON_PROPERTY_PIPELINE_COLUMN_SUFFIX = "pipeline_column_suffix";
  private String pipelineColumnSuffix;

  public static final String JSON_PROPERTY_VALUE = "value";
  private String value;

  public ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes() {}

  @JsonCreator
  public ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COUNT) Long count,
      @JsonProperty(required = true, value = JSON_PROPERTY_PIPELINE_COLUMN_SUFFIX)
          String pipelineColumnSuffix,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUE) String value) {
    this.count = count;
    this.pipelineColumnSuffix = pipelineColumnSuffix;
    this.value = value;
  }

  public ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes count(Long count) {
    this.count = count;
    return this;
  }

  /**
   * Number of times the value appeared in the last value discovery.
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

  /**
   * Read-only. The value part of the breakout column name <code>
   * aggregation_&lt;AGGREGATION_SUFFIX&gt;_&lt;PROPERTY_SUFFIX&gt;_&lt;VALUE_SUFFIX&gt;</code>.
   *
   * @return pipelineColumnSuffix
   */
  @JsonProperty(JSON_PROPERTY_PIPELINE_COLUMN_SUFFIX)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPipelineColumnSuffix() {
    return pipelineColumnSuffix;
  }

  public ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes value(String value) {
    this.value = value;
    return this;
  }

  /**
   * The property value.
   *
   * @return value
   */
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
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
   * @return ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes
   */
  @JsonAnySetter
  public ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes putAdditionalProperty(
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

  /**
   * Return true if this ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes object is equal
   * to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes
        experimentsMetricSqlModelPropertyValueV2DtoDataAttributes =
            (ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes) o;
    return Objects.equals(
            this.count, experimentsMetricSqlModelPropertyValueV2DtoDataAttributes.count)
        && Objects.equals(
            this.pipelineColumnSuffix,
            experimentsMetricSqlModelPropertyValueV2DtoDataAttributes.pipelineColumnSuffix)
        && Objects.equals(
            this.value, experimentsMetricSqlModelPropertyValueV2DtoDataAttributes.value)
        && Objects.equals(
            this.additionalProperties,
            experimentsMetricSqlModelPropertyValueV2DtoDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(count, pipelineColumnSuffix, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsMetricSQLModelPropertyValueV2DTODataAttributes {\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    pipelineColumnSuffix: ")
        .append(toIndentedString(pipelineColumnSuffix))
        .append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
