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

/** Backend Retention Grid Query. */
@JsonPropertyOrder({
  BackendRetentionGridQuery.JSON_PROPERTY_COMPUTATION_SCOPE,
  BackendRetentionGridQuery.JSON_PROPERTY_COMPUTE,
  BackendRetentionGridQuery.JSON_PROPERTY_DATA_SOURCE,
  BackendRetentionGridQuery.JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC,
  BackendRetentionGridQuery.JSON_PROPERTY_FILTERS,
  BackendRetentionGridQuery.JSON_PROPERTY_GROUP_BY,
  BackendRetentionGridQuery.JSON_PROPERTY_SAMPLING,
  BackendRetentionGridQuery.JSON_PROPERTY_SEARCH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class BackendRetentionGridQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPUTATION_SCOPE = "computation_scope";
  private RetentionQueryComputationScope computationScope;

  public static final String JSON_PROPERTY_COMPUTE = "compute";
  private RetentionCompute compute;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private BackendRetentionGridQueryDataSource dataSource;

  public static final String JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC = "exclude_anonymous_traffic";
  private Boolean excludeAnonymousTraffic;

  public static final String JSON_PROPERTY_FILTERS = "filters";
  private RetentionSearchFilters filters;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<RetentionGroupByItem> groupBy = null;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private BackendRetentionGridQuerySampling sampling;

  public static final String JSON_PROPERTY_SEARCH = "search";
  private RetentionSearch search;

  public BackendRetentionGridQuery() {}

  @JsonCreator
  public BackendRetentionGridQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPUTE) RetentionCompute compute,
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          BackendRetentionGridQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEARCH) RetentionSearch search) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.search = search;
    this.unparsed |= search.unparsed;
  }

  public BackendRetentionGridQuery computationScope(
      RetentionQueryComputationScope computationScope) {
    this.computationScope = computationScope;
    this.unparsed |= computationScope.unparsed;
    return this;
  }

  /**
   * Retention Query Computation Scope.
   *
   * @return computationScope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPUTATION_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RetentionQueryComputationScope getComputationScope() {
    return computationScope;
  }

  public void setComputationScope(RetentionQueryComputationScope computationScope) {
    this.computationScope = computationScope;
    if (computationScope != null) {
      this.unparsed |= computationScope.unparsed;
    }
  }

  public BackendRetentionGridQuery compute(RetentionCompute compute) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    return this;
  }

  /**
   * Retention Compute.
   *
   * @return compute
   */
  @JsonProperty(JSON_PROPERTY_COMPUTE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RetentionCompute getCompute() {
    return compute;
  }

  public void setCompute(RetentionCompute compute) {
    this.compute = compute;
    if (compute != null) {
      this.unparsed |= compute.unparsed;
    }
  }

  public BackendRetentionGridQuery dataSource(BackendRetentionGridQueryDataSource dataSource) {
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
  public BackendRetentionGridQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(BackendRetentionGridQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public BackendRetentionGridQuery excludeAnonymousTraffic(Boolean excludeAnonymousTraffic) {
    this.excludeAnonymousTraffic = excludeAnonymousTraffic;
    return this;
  }

  /**
   * Whether to exclude anonymous traffic.
   *
   * @return excludeAnonymousTraffic
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getExcludeAnonymousTraffic() {
    return excludeAnonymousTraffic;
  }

  public void setExcludeAnonymousTraffic(Boolean excludeAnonymousTraffic) {
    this.excludeAnonymousTraffic = excludeAnonymousTraffic;
  }

  public BackendRetentionGridQuery filters(RetentionSearchFilters filters) {
    this.filters = filters;
    this.unparsed |= filters.unparsed;
    return this;
  }

  /**
   * Retention Search Filters.
   *
   * @return filters
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RetentionSearchFilters getFilters() {
    return filters;
  }

  public void setFilters(RetentionSearchFilters filters) {
    this.filters = filters;
    if (filters != null) {
      this.unparsed |= filters.unparsed;
    }
  }

  public BackendRetentionGridQuery groupBy(List<RetentionGroupByItem> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (RetentionGroupByItem item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public BackendRetentionGridQuery addGroupByItem(RetentionGroupByItem groupByItem) {
    if (this.groupBy == null) {
      this.groupBy = new ArrayList<>();
    }
    this.groupBy.add(groupByItem);
    this.unparsed |= groupByItem.unparsed;
    return this;
  }

  /**
   * Retention Group By.
   *
   * @return groupBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RetentionGroupByItem> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<RetentionGroupByItem> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (RetentionGroupByItem item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public BackendRetentionGridQuery sampling(BackendRetentionGridQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * Backend Retention Grid Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BackendRetentionGridQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(BackendRetentionGridQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public BackendRetentionGridQuery search(RetentionSearch search) {
    this.search = search;
    this.unparsed |= search.unparsed;
    return this;
  }

  /**
   * Retention Search.
   *
   * @return search
   */
  @JsonProperty(JSON_PROPERTY_SEARCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RetentionSearch getSearch() {
    return search;
  }

  public void setSearch(RetentionSearch search) {
    this.search = search;
    if (search != null) {
      this.unparsed |= search.unparsed;
    }
  }

  /** Return true if this BackendRetentionGridQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BackendRetentionGridQuery backendRetentionGridQuery = (BackendRetentionGridQuery) o;
    return Objects.equals(this.computationScope, backendRetentionGridQuery.computationScope)
        && Objects.equals(this.compute, backendRetentionGridQuery.compute)
        && Objects.equals(this.dataSource, backendRetentionGridQuery.dataSource)
        && Objects.equals(
            this.excludeAnonymousTraffic, backendRetentionGridQuery.excludeAnonymousTraffic)
        && Objects.equals(this.filters, backendRetentionGridQuery.filters)
        && Objects.equals(this.groupBy, backendRetentionGridQuery.groupBy)
        && Objects.equals(this.sampling, backendRetentionGridQuery.sampling)
        && Objects.equals(this.search, backendRetentionGridQuery.search);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        computationScope,
        compute,
        dataSource,
        excludeAnonymousTraffic,
        filters,
        groupBy,
        sampling,
        search);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BackendRetentionGridQuery {\n");
    sb.append("    computationScope: ").append(toIndentedString(computationScope)).append("\n");
    sb.append("    compute: ").append(toIndentedString(compute)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    excludeAnonymousTraffic: ")
        .append(toIndentedString(excludeAnonymousTraffic))
        .append("\n");
    sb.append("    filters: ").append(toIndentedString(filters)).append("\n");
    sb.append("    groupBy: ").append(toIndentedString(groupBy)).append("\n");
    sb.append("    sampling: ").append(toIndentedString(sampling)).append("\n");
    sb.append("    search: ").append(toIndentedString(search)).append("\n");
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
