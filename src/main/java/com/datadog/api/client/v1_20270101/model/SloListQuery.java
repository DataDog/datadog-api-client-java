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

/** Slo List Query. */
@JsonPropertyOrder({
  SloListQuery.JSON_PROPERTY_DISPLAY_MODE,
  SloListQuery.JSON_PROPERTY_LIMIT,
  SloListQuery.JSON_PROPERTY_QUERY_STRING,
  SloListQuery.JSON_PROPERTY_ROLLUP,
  SloListQuery.JSON_PROPERTY_SORT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SloListQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISPLAY_MODE = "display_mode";
  private SloListQueryDisplayMode displayMode;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Double limit;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_ROLLUP = "rollup";
  private SloListQueryRollup rollup;

  public static final String JSON_PROPERTY_SORT = "sort";
  private List<SortPair> sort = null;

  public SloListQuery() {}

  @JsonCreator
  public SloListQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString) {
    this.queryString = queryString;
  }

  public SloListQuery displayMode(SloListQueryDisplayMode displayMode) {
    this.displayMode = displayMode;
    this.unparsed |= !displayMode.isValid();
    return this;
  }

  /**
   * Slo List Query Display Mode.
   *
   * @return displayMode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISPLAY_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SloListQueryDisplayMode getDisplayMode() {
    return displayMode;
  }

  public void setDisplayMode(SloListQueryDisplayMode displayMode) {
    if (!displayMode.isValid()) {
      this.unparsed = true;
    }
    this.displayMode = displayMode;
  }

  public SloListQuery limit(Double limit) {
    this.limit = limit;
    return this;
  }

  /**
   * Limit.
   *
   * @return limit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getLimit() {
    return limit;
  }

  public void setLimit(Double limit) {
    this.limit = limit;
  }

  public SloListQuery queryString(String queryString) {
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

  public SloListQuery rollup(SloListQueryRollup rollup) {
    this.rollup = rollup;
    this.unparsed |= rollup.unparsed;
    return this;
  }

  /**
   * Slo List Query Rollup.
   *
   * @return rollup
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROLLUP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SloListQueryRollup getRollup() {
    return rollup;
  }

  public void setRollup(SloListQueryRollup rollup) {
    this.rollup = rollup;
    if (rollup != null) {
      this.unparsed |= rollup.unparsed;
    }
  }

  public SloListQuery sort(List<SortPair> sort) {
    this.sort = sort;
    if (sort != null) {
      for (SortPair item : sort) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public SloListQuery addSortItem(SortPair sortItem) {
    if (this.sort == null) {
      this.sort = new ArrayList<>();
    }
    this.sort.add(sortItem);
    this.unparsed |= sortItem.unparsed;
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
  public List<SortPair> getSort() {
    return sort;
  }

  public void setSort(List<SortPair> sort) {
    this.sort = sort;
    if (sort != null) {
      for (SortPair item : sort) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this SloListQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SloListQuery sloListQuery = (SloListQuery) o;
    return Objects.equals(this.displayMode, sloListQuery.displayMode)
        && Objects.equals(this.limit, sloListQuery.limit)
        && Objects.equals(this.queryString, sloListQuery.queryString)
        && Objects.equals(this.rollup, sloListQuery.rollup)
        && Objects.equals(this.sort, sloListQuery.sort);
  }

  @Override
  public int hashCode() {
    return Objects.hash(displayMode, limit, queryString, rollup, sort);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SloListQuery {\n");
    sb.append("    displayMode: ").append(toIndentedString(displayMode)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    rollup: ").append(toIndentedString(rollup)).append("\n");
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
