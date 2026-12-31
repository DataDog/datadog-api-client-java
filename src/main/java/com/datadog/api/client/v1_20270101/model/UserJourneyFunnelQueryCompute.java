/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Aggregation computation configuration. */
@JsonPropertyOrder({
  UserJourneyFunnelQueryCompute.JSON_PROPERTY_AGGREGATION,
  UserJourneyFunnelQueryCompute.JSON_PROPERTY_METRIC
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UserJourneyFunnelQueryCompute {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATION = "aggregation";
  private UserJourneyFunnelQueryComputeAggregation aggregation;

  public static final String JSON_PROPERTY_METRIC = "metric";
  private UserJourneyFunnelQueryComputeMetric metric;

  public UserJourneyFunnelQueryCompute() {}

  @JsonCreator
  public UserJourneyFunnelQueryCompute(
      @JsonProperty(required = true, value = JSON_PROPERTY_AGGREGATION)
          UserJourneyFunnelQueryComputeAggregation aggregation,
      @JsonProperty(required = true, value = JSON_PROPERTY_METRIC)
          UserJourneyFunnelQueryComputeMetric metric) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
    this.metric = metric;
    this.unparsed |= !metric.isValid();
  }

  public UserJourneyFunnelQueryCompute aggregation(
      UserJourneyFunnelQueryComputeAggregation aggregation) {
    this.aggregation = aggregation;
    this.unparsed |= !aggregation.isValid();
    return this;
  }

  /**
   * User Journey Funnel Query Compute Aggregation.
   *
   * @return aggregation
   */
  @JsonProperty(JSON_PROPERTY_AGGREGATION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneyFunnelQueryComputeAggregation getAggregation() {
    return aggregation;
  }

  public void setAggregation(UserJourneyFunnelQueryComputeAggregation aggregation) {
    if (!aggregation.isValid()) {
      this.unparsed = true;
    }
    this.aggregation = aggregation;
  }

  public UserJourneyFunnelQueryCompute metric(UserJourneyFunnelQueryComputeMetric metric) {
    this.metric = metric;
    this.unparsed |= !metric.isValid();
    return this;
  }

  /**
   * User Journey Funnel Query Compute Metric.
   *
   * @return metric
   */
  @JsonProperty(JSON_PROPERTY_METRIC)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneyFunnelQueryComputeMetric getMetric() {
    return metric;
  }

  public void setMetric(UserJourneyFunnelQueryComputeMetric metric) {
    if (!metric.isValid()) {
      this.unparsed = true;
    }
    this.metric = metric;
  }

  /** Return true if this UserJourneyFunnelQueryCompute object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserJourneyFunnelQueryCompute userJourneyFunnelQueryCompute = (UserJourneyFunnelQueryCompute) o;
    return Objects.equals(this.aggregation, userJourneyFunnelQueryCompute.aggregation)
        && Objects.equals(this.metric, userJourneyFunnelQueryCompute.metric);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregation, metric);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserJourneyFunnelQueryCompute {\n");
    sb.append("    aggregation: ").append(toIndentedString(aggregation)).append("\n");
    sb.append("    metric: ").append(toIndentedString(metric)).append("\n");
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
