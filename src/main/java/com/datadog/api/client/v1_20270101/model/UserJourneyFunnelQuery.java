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

/** User Journey Funnel Query. */
@JsonPropertyOrder({
  UserJourneyFunnelQuery.JSON_PROPERTY_COMPUTE,
  UserJourneyFunnelQuery.JSON_PROPERTY_DATA_SOURCE,
  UserJourneyFunnelQuery.JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC,
  UserJourneyFunnelQuery.JSON_PROPERTY_GROUP_BY,
  UserJourneyFunnelQuery.JSON_PROPERTY_SAMPLING,
  UserJourneyFunnelQuery.JSON_PROPERTY_SEARCH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UserJourneyFunnelQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPUTE = "compute";
  private UserJourneyFunnelQueryCompute compute;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private UserJourneyFunnelQueryDataSource dataSource;

  public static final String JSON_PROPERTY_EXCLUDE_ANONYMOUS_TRAFFIC = "exclude_anonymous_traffic";
  private Boolean excludeAnonymousTraffic;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<UserJourneyGroupBy> groupBy = null;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private UserJourneyFunnelQuerySampling sampling;

  public static final String JSON_PROPERTY_SEARCH = "search";
  private FormulaUserJourneyQuerySearch search;

  public UserJourneyFunnelQuery() {}

  @JsonCreator
  public UserJourneyFunnelQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPUTE)
          UserJourneyFunnelQueryCompute compute,
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          UserJourneyFunnelQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEARCH)
          FormulaUserJourneyQuerySearch search) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.search = search;
    this.unparsed |= search.unparsed;
  }

  public UserJourneyFunnelQuery compute(UserJourneyFunnelQueryCompute compute) {
    this.compute = compute;
    this.unparsed |= compute.unparsed;
    return this;
  }

  /**
   * Aggregation computation configuration.
   *
   * @return compute
   */
  @JsonProperty(JSON_PROPERTY_COMPUTE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneyFunnelQueryCompute getCompute() {
    return compute;
  }

  public void setCompute(UserJourneyFunnelQueryCompute compute) {
    this.compute = compute;
    if (compute != null) {
      this.unparsed |= compute.unparsed;
    }
  }

  public UserJourneyFunnelQuery dataSource(UserJourneyFunnelQueryDataSource dataSource) {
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
  public UserJourneyFunnelQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(UserJourneyFunnelQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public UserJourneyFunnelQuery excludeAnonymousTraffic(Boolean excludeAnonymousTraffic) {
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

  public UserJourneyFunnelQuery groupBy(List<UserJourneyGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (UserJourneyGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public UserJourneyFunnelQuery addGroupByItem(UserJourneyGroupBy groupByItem) {
    if (this.groupBy == null) {
      this.groupBy = new ArrayList<>();
    }
    this.groupBy.add(groupByItem);
    this.unparsed |= groupByItem.unparsed;
    return this;
  }

  /**
   * Grouping rules for aggregating results.
   *
   * @return groupBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<UserJourneyGroupBy> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<UserJourneyGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (UserJourneyGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public UserJourneyFunnelQuery sampling(UserJourneyFunnelQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * User Journey Funnel Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UserJourneyFunnelQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(UserJourneyFunnelQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public UserJourneyFunnelQuery search(FormulaUserJourneyQuerySearch search) {
    this.search = search;
    this.unparsed |= search.unparsed;
    return this;
  }

  /**
   * Formula User Journey Query Search.
   *
   * @return search
   */
  @JsonProperty(JSON_PROPERTY_SEARCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FormulaUserJourneyQuerySearch getSearch() {
    return search;
  }

  public void setSearch(FormulaUserJourneyQuerySearch search) {
    this.search = search;
    if (search != null) {
      this.unparsed |= search.unparsed;
    }
  }

  /** Return true if this UserJourneyFunnelQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserJourneyFunnelQuery userJourneyFunnelQuery = (UserJourneyFunnelQuery) o;
    return Objects.equals(this.compute, userJourneyFunnelQuery.compute)
        && Objects.equals(this.dataSource, userJourneyFunnelQuery.dataSource)
        && Objects.equals(
            this.excludeAnonymousTraffic, userJourneyFunnelQuery.excludeAnonymousTraffic)
        && Objects.equals(this.groupBy, userJourneyFunnelQuery.groupBy)
        && Objects.equals(this.sampling, userJourneyFunnelQuery.sampling)
        && Objects.equals(this.search, userJourneyFunnelQuery.search);
  }

  @Override
  public int hashCode() {
    return Objects.hash(compute, dataSource, excludeAnonymousTraffic, groupBy, sampling, search);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserJourneyFunnelQuery {\n");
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
