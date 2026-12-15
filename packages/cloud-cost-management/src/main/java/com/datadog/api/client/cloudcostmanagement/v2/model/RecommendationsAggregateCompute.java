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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** A value to compute for each bucket. */
@JsonPropertyOrder({
  RecommendationsAggregateCompute.JSON_PROPERTY_AGGREGATION,
  RecommendationsAggregateCompute.JSON_PROPERTY_EXPRESSION,
  RecommendationsAggregateCompute.JSON_PROPERTY_INTERVAL,
  RecommendationsAggregateCompute.JSON_PROPERTY_OUTPUT,
  RecommendationsAggregateCompute.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateCompute {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATION = "aggregation";
  private RecommendationsAggregateFunction aggregation;

  public static final String JSON_PROPERTY_EXPRESSION = "expression";
  private String expression;

  public static final String JSON_PROPERTY_INTERVAL = "interval";
  private String interval;

  public static final String JSON_PROPERTY_OUTPUT = "output";
  private String output;

  public static final String JSON_PROPERTY_TYPE = "type";
  private RecommendationsAggregateComputeType type;

  public RecommendationsAggregateCompute() {}

  @JsonCreator
  public RecommendationsAggregateCompute(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATION)
          RecommendationsAggregateFunction aggregation) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
  }

  public RecommendationsAggregateCompute aggregation(RecommendationsAggregateFunction aggregation) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
    return this;
  }

  /**
   * Aggregation to compute. <code>cardinality</code> counts distinct values; <code>pc75</code> to
   * <code>pc99</code> are percentiles.
   *
   * @return aggregation
   */
  @JsonProperty(JSON_PROPERTY_AGGREGATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RecommendationsAggregateFunction getAggregation() {
    return aggregation;
  }

  public void setAggregation(RecommendationsAggregateFunction aggregation) {
    if (!aggregation.isValid()) {
      this.unparsed = true;
    }
    this.aggregation = aggregation;
  }

  public RecommendationsAggregateCompute expression(String expression) {
    this.expression = expression;
    return this;
  }

  /**
   * Field to aggregate, for example <code>@potential_daily_savings</code>. Required for every
   * aggregation except <code>count</code>, where it can be omitted or set to <code>*</code> to
   * count recommendations. Use <code>cardinality</code> of <code>@id</code> to count distinct
   * recommendations across generations.
   *
   * @return expression
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPRESSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getExpression() {
    return expression;
  }

  public void setExpression(String expression) {
    this.expression = expression;
  }

  public RecommendationsAggregateCompute interval(String interval) {
    this.interval = interval;
    return this;
  }

  /**
   * Width of each timeseries point, a whole number of days from <code>1d</code> to <code>3650d
   * </code>, such as <code>1d</code> or <code>7d</code>. Defaults to <code>1d</code>, where each
   * point is one generation. A longer interval aggregates every generation it covers. A timeseries
   * can have at most 100 points, and all timeseries computes in a request must use the same
   * interval.
   *
   * @return interval
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INTERVAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getInterval() {
    return interval;
  }

  public void setInterval(String interval) {
    this.interval = interval;
  }

  public RecommendationsAggregateCompute output(String output) {
    this.output = output;
    return this;
  }

  /**
   * Name of the compute in each bucket's <code>computes</code>. Defaults to <code>c</code> followed
   * by the index of the compute (<code>c0</code>, <code>c1</code>). Names must be unique.
   *
   * @return output
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OUTPUT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getOutput() {
    return output;
  }

  public void setOutput(String output) {
    this.output = output;
  }

  public RecommendationsAggregateCompute type(RecommendationsAggregateComputeType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * <code>total</code> returns one value per bucket. <code>timeseries</code> returns one point per
   * <code>interval</code>. Defaults to <code>timeseries</code> when the time range holds more than
   * one generation or <code>interval</code> is set, and to <code>total</code> otherwise.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RecommendationsAggregateComputeType getType() {
    return type;
  }

  public void setType(RecommendationsAggregateComputeType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return RecommendationsAggregateCompute
   */
  @JsonAnySetter
  public RecommendationsAggregateCompute putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsAggregateCompute object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateCompute recommendationsAggregateCompute =
        (RecommendationsAggregateCompute) o;
    return Objects.equals(this.aggregation, recommendationsAggregateCompute.aggregation)
        && Objects.equals(this.expression, recommendationsAggregateCompute.expression)
        && Objects.equals(this.interval, recommendationsAggregateCompute.interval)
        && Objects.equals(this.output, recommendationsAggregateCompute.output)
        && Objects.equals(this.type, recommendationsAggregateCompute.type)
        && Objects.equals(
            this.additionalProperties, recommendationsAggregateCompute.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregation, expression, interval, output, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateCompute {\n");
    sb.append("    aggregation: ").append(toIndentedString(aggregation)).append("\n");
    sb.append("    expression: ").append(toIndentedString(expression)).append("\n");
    sb.append("    interval: ").append(toIndentedString(interval)).append("\n");
    sb.append("    output: ").append(toIndentedString(output)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
