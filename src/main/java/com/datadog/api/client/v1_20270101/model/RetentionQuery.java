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

/** Retention Query. */
@JsonPropertyOrder({
  RetentionQuery.JSON_PROPERTY_COMPUTATION_SCOPE,
  RetentionQuery.JSON_PROPERTY_COMPUTE,
  RetentionQuery.JSON_PROPERTY_DATA_SOURCE,
  RetentionQuery.JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC,
  RetentionQuery.JSON_PROPERTY_GROUP_BY,
  RetentionQuery.JSON_PROPERTY_SAMPLING,
  RetentionQuery.JSON_PROPERTY_SEARCH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RetentionQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPUTATION_SCOPE = "computation_scope";
  private RetentionQueryComputationScope computationScope;

  public static final String JSON_PROPERTY_COMPUTE = "compute";
  private RetentionCompute compute;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private RetentionQueryDataSource dataSource;

  public static final String JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC = "exclude_anonymous_traffic";
  private Boolean excludeAnonymousTraffic;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<RetentionGroupByItem> groupBy = null;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private RetentionQuerySampling sampling;

  public static final String JSON_PROPERTY_SEARCH = "search";
  private RetentionSearch search;

  public RetentionQuery() {}

  @JsonCreator
  public RetentionQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPUTE) RetentionCompute compute,
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          RetentionQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEARCH) RetentionSearch search) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.search = search;
    this.unparsed |= search.unparsed;
  }

  public RetentionQuery computationScope(RetentionQueryComputationScope computationScope) {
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

  public RetentionQuery compute(RetentionCompute compute) {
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

  public RetentionQuery dataSource(RetentionQueryDataSource dataSource) {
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
  public RetentionQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(RetentionQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public RetentionQuery excludeAnonymousTraffic(Boolean excludeAnonymousTraffic) {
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

  public RetentionQuery groupBy(List<RetentionGroupByItem> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (RetentionGroupByItem item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RetentionQuery addGroupByItem(RetentionGroupByItem groupByItem) {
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

  public RetentionQuery sampling(RetentionQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * Retention Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RetentionQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(RetentionQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public RetentionQuery search(RetentionSearch search) {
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

  /** Return true if this RetentionQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RetentionQuery retentionQuery = (RetentionQuery) o;
    return Objects.equals(this.computationScope, retentionQuery.computationScope)
        && Objects.equals(this.compute, retentionQuery.compute)
        && Objects.equals(this.dataSource, retentionQuery.dataSource)
        && Objects.equals(this.excludeAnonymousTraffic, retentionQuery.excludeAnonymousTraffic)
        && Objects.equals(this.groupBy, retentionQuery.groupBy)
        && Objects.equals(this.sampling, retentionQuery.sampling)
        && Objects.equals(this.search, retentionQuery.search);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        computationScope, compute, dataSource, excludeAnonymousTraffic, groupBy, sampling, search);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RetentionQuery {\n");
    sb.append("    computationScope: ").append(toIndentedString(computationScope)).append("\n");
    sb.append("    compute: ").append(toIndentedString(compute)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    excludeAnonymousTraffic: ")
        .append(toIndentedString(excludeAnonymousTraffic))
        .append("\n");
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
