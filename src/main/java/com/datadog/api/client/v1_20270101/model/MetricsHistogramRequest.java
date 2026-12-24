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

/**
 * Defines a query over metrics points that returns a histogram This request format is used for
 * histogram-of-points queries, which visualize the total counts of how many of the raw data points
 * of the metric fall into each histogram bin. This is usually the 'standard' way of thinking about
 * a histogram. But it is distinct from histogram-of-groups queries (which were implemented first)
 * that first compute a grouped aggregation over the points, and then visualize the count of how
 * many <em>groups</em> fall into each histogram bin.
 */
@JsonPropertyOrder({
  MetricsHistogramRequest.JSON_PROPERTY_NUMBER_FORMAT,
  MetricsHistogramRequest.JSON_PROPERTY_QUERY,
  MetricsHistogramRequest.JSON_PROPERTY_REQUEST_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricsHistogramRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_NUMBER_FORMAT = "number_format";
  private WidgetNumberFormat numberFormat;

  public static final String JSON_PROPERTY_QUERY = "query";
  private MetricsHistogramQuery query;

  public static final String JSON_PROPERTY_REQUEST_TYPE = "request_type";
  private HistogramRequestType requestType;

  public MetricsHistogramRequest() {}

  @JsonCreator
  public MetricsHistogramRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) MetricsHistogramQuery query,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_TYPE)
          HistogramRequestType requestType) {
    this.query = query;
    this.unparsed |= query.unparsed;
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
  }

  public MetricsHistogramRequest numberFormat(WidgetNumberFormat numberFormat) {
    this.numberFormat = numberFormat;
    this.unparsed |= numberFormat.unparsed;
    return this;
  }

  /**
   * Widget Number Format.
   *
   * @return numberFormat
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NUMBER_FORMAT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetNumberFormat getNumberFormat() {
    return numberFormat;
  }

  public void setNumberFormat(WidgetNumberFormat numberFormat) {
    this.numberFormat = numberFormat;
    if (numberFormat != null) {
      this.unparsed |= numberFormat.unparsed;
    }
  }

  public MetricsHistogramRequest query(MetricsHistogramQuery query) {
    this.query = query;
    this.unparsed |= query.unparsed;
    return this;
  }

  /**
   * Metrics query configuration for histogram requests.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricsHistogramQuery getQuery() {
    return query;
  }

  public void setQuery(MetricsHistogramQuery query) {
    this.query = query;
    if (query != null) {
      this.unparsed |= query.unparsed;
    }
  }

  public MetricsHistogramRequest requestType(HistogramRequestType requestType) {
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
    return this;
  }

  /**
   * Histogram request type discriminator.
   *
   * @return requestType
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HistogramRequestType getRequestType() {
    return requestType;
  }

  public void setRequestType(HistogramRequestType requestType) {
    if (!requestType.isValid()) {
      this.unparsed = true;
    }
    this.requestType = requestType;
  }

  /** Return true if this MetricsHistogramRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricsHistogramRequest metricsHistogramRequest = (MetricsHistogramRequest) o;
    return Objects.equals(this.numberFormat, metricsHistogramRequest.numberFormat)
        && Objects.equals(this.query, metricsHistogramRequest.query)
        && Objects.equals(this.requestType, metricsHistogramRequest.requestType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(numberFormat, query, requestType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricsHistogramRequest {\n");
    sb.append("    numberFormat: ").append(toIndentedString(numberFormat)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    requestType: ").append(toIndentedString(requestType)).append("\n");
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
