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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Deprecated - Legacy funnel query format; no further feature updates will be made to it. */
@JsonPropertyOrder({
  LegacyProductAnalyticsFunnelQuery.JSON_PROPERTY_DATA_SOURCE,
  LegacyProductAnalyticsFunnelQuery.JSON_PROPERTY_QUERY_STRING,
  LegacyProductAnalyticsFunnelQuery.JSON_PROPERTY_STEPS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LegacyProductAnalyticsFunnelQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private LegacyProductAnalyticsFunnelQueryDataSource dataSource;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_STEPS = "steps";
  private List<RumFunnelStep> steps = new ArrayList<>();

  public LegacyProductAnalyticsFunnelQuery() {}

  @JsonCreator
  public LegacyProductAnalyticsFunnelQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          LegacyProductAnalyticsFunnelQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString,
      @JsonProperty(required = true, value = JSON_PROPERTY_STEPS) List<RumFunnelStep> steps) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.queryString = queryString;
    this.steps = steps;
    for (RumFunnelStep item : steps) {
      this.unparsed |= item.unparsed;
    }
  }

  public LegacyProductAnalyticsFunnelQuery dataSource(
      LegacyProductAnalyticsFunnelQueryDataSource dataSource) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    return this;
  }

  /**
   * Data source for the query.
   *
   * @return dataSource
   */
  @JsonProperty(JSON_PROPERTY_DATA_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LegacyProductAnalyticsFunnelQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(LegacyProductAnalyticsFunnelQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public LegacyProductAnalyticsFunnelQuery queryString(String queryString) {
    this.queryString = queryString;
    return this;
  }

  /**
   * Query string used to filter results.
   *
   * @return queryString
   */
  @JsonProperty(JSON_PROPERTY_QUERY_STRING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQueryString() {
    return queryString;
  }

  public void setQueryString(String queryString) {
    this.queryString = queryString;
  }

  public LegacyProductAnalyticsFunnelQuery steps(List<RumFunnelStep> steps) {
    this.steps = steps;
    for (RumFunnelStep item : steps) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public LegacyProductAnalyticsFunnelQuery addStepsItem(RumFunnelStep stepsItem) {
    this.steps.add(stepsItem);
    this.unparsed |= stepsItem.unparsed;
    return this;
  }

  /**
   * Steps.
   *
   * @return steps
   */
  @JsonProperty(JSON_PROPERTY_STEPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<RumFunnelStep> getSteps() {
    return steps;
  }

  public void setSteps(List<RumFunnelStep> steps) {
    this.steps = steps;
    if (steps != null) {
      for (RumFunnelStep item : steps) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this LegacyProductAnalyticsFunnelQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LegacyProductAnalyticsFunnelQuery legacyProductAnalyticsFunnelQuery =
        (LegacyProductAnalyticsFunnelQuery) o;
    return Objects.equals(this.dataSource, legacyProductAnalyticsFunnelQuery.dataSource)
        && Objects.equals(this.queryString, legacyProductAnalyticsFunnelQuery.queryString)
        && Objects.equals(this.steps, legacyProductAnalyticsFunnelQuery.steps);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataSource, queryString, steps);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LegacyProductAnalyticsFunnelQuery {\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    steps: ").append(toIndentedString(steps)).append("\n");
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
