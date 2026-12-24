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

/** Network Sankey Query. */
@JsonPropertyOrder({
  NetworkSankeyQuery.JSON_PROPERTY_COMPUTE,
  NetworkSankeyQuery.JSON_PROPERTY_DATA_SOURCE,
  NetworkSankeyQuery.JSON_PROPERTY_GROUP_BY,
  NetworkSankeyQuery.JSON_PROPERTY_LIMIT,
  NetworkSankeyQuery.JSON_PROPERTY_MODE,
  NetworkSankeyQuery.JSON_PROPERTY_QUERY_STRING,
  NetworkSankeyQuery.JSON_PROPERTY_SHOULD_EXCLUDE_MISSING,
  NetworkSankeyQuery.JSON_PROPERTY_SORT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class NetworkSankeyQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPUTE = "compute";
  private NetworkSankeyQueryCompute compute;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private NetworkSankeyQueryDataSource dataSource;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<String> groupBy = new ArrayList<>();

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Double limit;

  public static final String JSON_PROPERTY_MODE = "mode";
  private NetworkSankeyQueryMode mode;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_SHOULD_EXCLUDE_MISSING = "should_exclude_missing";
  private Boolean shouldExcludeMissing;

  public static final String JSON_PROPERTY_SORT = "sort";
  private NetworkSankeyQuerySort sort;

  public NetworkSankeyQuery() {}

  @JsonCreator
  public NetworkSankeyQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          NetworkSankeyQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUP_BY) List<String> groupBy,
      @JsonProperty(required = true, value = JSON_PROPERTY_LIMIT) Double limit,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE) NetworkSankeyQueryMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.groupBy = groupBy;
    this.limit = limit;
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.queryString = queryString;
  }

  public NetworkSankeyQuery compute(NetworkSankeyQueryCompute compute) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    return this;
  }

  /**
   * Aggregation computation configuration.
   *
   * @return compute
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPUTE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public NetworkSankeyQueryCompute getCompute() {
    return compute;
  }

  public void setCompute(NetworkSankeyQueryCompute compute) {
    this.compute = compute;
    if (compute != null) {
      this.unparsed |= compute.unparsed;
    }
  }

  public NetworkSankeyQuery dataSource(NetworkSankeyQueryDataSource dataSource) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    return this;
  }

  /**
   * Network data sources, used in NDM and CNM products respectively
   *
   * @return dataSource
   */
  @JsonProperty(JSON_PROPERTY_DATA_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public NetworkSankeyQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(NetworkSankeyQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public NetworkSankeyQuery groupBy(List<String> groupBy) {
    this.groupBy = groupBy;
    return this;
  }

  public NetworkSankeyQuery addGroupByItem(String groupByItem) {
    this.groupBy.add(groupByItem);
    return this;
  }

  /**
   * Grouping rules for aggregating results.
   *
   * @return groupBy
   */
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<String> groupBy) {
    this.groupBy = groupBy;
  }

  public NetworkSankeyQuery limit(Double limit) {
    this.limit = limit;
    return this;
  }

  /**
   * Limit.
   *
   * @return limit
   */
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getLimit() {
    return limit;
  }

  public void setLimit(Double limit) {
    this.limit = limit;
  }

  public NetworkSankeyQuery mode(NetworkSankeyQueryMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * Display or operating mode.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public NetworkSankeyQueryMode getMode() {
    return mode;
  }

  public void setMode(NetworkSankeyQueryMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public NetworkSankeyQuery queryString(String queryString) {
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

  public NetworkSankeyQuery shouldExcludeMissing(Boolean shouldExcludeMissing) {
    this.shouldExcludeMissing = shouldExcludeMissing;
    return this;
  }

  /**
   * Should exclude missing.
   *
   * @return shouldExcludeMissing
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOULD_EXCLUDE_MISSING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShouldExcludeMissing() {
    return shouldExcludeMissing;
  }

  public void setShouldExcludeMissing(Boolean shouldExcludeMissing) {
    this.shouldExcludeMissing = shouldExcludeMissing;
  }

  public NetworkSankeyQuery sort(NetworkSankeyQuerySort sort) {
    this.sort = sort;
    this.unparsed |= sort.unparsed;
    return this;
  }

  /**
   * Sorting configuration for the results.
   *
   * @return sort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public NetworkSankeyQuerySort getSort() {
    return sort;
  }

  public void setSort(NetworkSankeyQuerySort sort) {
    this.sort = sort;
    if (sort != null) {
      this.unparsed |= sort.unparsed;
    }
  }

  /** Return true if this NetworkSankeyQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NetworkSankeyQuery networkSankeyQuery = (NetworkSankeyQuery) o;
    return Objects.equals(this.compute, networkSankeyQuery.compute)
        && Objects.equals(this.dataSource, networkSankeyQuery.dataSource)
        && Objects.equals(this.groupBy, networkSankeyQuery.groupBy)
        && Objects.equals(this.limit, networkSankeyQuery.limit)
        && Objects.equals(this.mode, networkSankeyQuery.mode)
        && Objects.equals(this.queryString, networkSankeyQuery.queryString)
        && Objects.equals(this.shouldExcludeMissing, networkSankeyQuery.shouldExcludeMissing)
        && Objects.equals(this.sort, networkSankeyQuery.sort);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        compute, dataSource, groupBy, limit, mode, queryString, shouldExcludeMissing, sort);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NetworkSankeyQuery {\n");
    sb.append("    compute: ").append(toIndentedString(compute)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    groupBy: ").append(toIndentedString(groupBy)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    shouldExcludeMissing: ")
        .append(toIndentedString(shouldExcludeMissing))
        .append("\n");
    sb.append("    sort: ").append(toIndentedString(sort)).append("\n");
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
