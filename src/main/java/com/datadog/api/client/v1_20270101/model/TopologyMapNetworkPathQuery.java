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

/** Topology Map Network Path Query. */
@JsonPropertyOrder({
  TopologyMapNetworkPathQuery.JSON_PROPERTY_DATA_SOURCE,
  TopologyMapNetworkPathQuery.JSON_PROPERTY_GROUP_BYS,
  TopologyMapNetworkPathQuery.JSON_PROPERTY_LATENCY_THRESHOLDS,
  TopologyMapNetworkPathQuery.JSON_PROPERTY_QUERY_STRING,
  TopologyMapNetworkPathQuery.JSON_PROPERTY_TEST_IDS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TopologyMapNetworkPathQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private TopologyMapNetworkPathQueryDataSource dataSource;

  public static final String JSON_PROPERTY_GROUP_BYS = "group_bys";
  private List<String> groupBys = new ArrayList<>();

  public static final String JSON_PROPERTY_LATENCY_THRESHOLDS = "latency_thresholds";
  private List<Double> latencyThresholds = new ArrayList<>();

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_TEST_IDS = "test_ids";
  private List<TopologyMapNetworkPathQueryTestIdsItem> testIds = null;

  public TopologyMapNetworkPathQuery() {}

  @JsonCreator
  public TopologyMapNetworkPathQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          TopologyMapNetworkPathQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_GROUP_BYS) List<String> groupBys,
      @JsonProperty(required = true, value = JSON_PROPERTY_LATENCY_THRESHOLDS)
          List<Double> latencyThresholds,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.groupBys = groupBys;
    this.latencyThresholds = latencyThresholds;
    this.queryString = queryString;
  }

  public TopologyMapNetworkPathQuery dataSource(TopologyMapNetworkPathQueryDataSource dataSource) {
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
  public TopologyMapNetworkPathQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(TopologyMapNetworkPathQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public TopologyMapNetworkPathQuery groupBys(List<String> groupBys) {
    this.groupBys = groupBys;
    return this;
  }

  public TopologyMapNetworkPathQuery addGroupBysItem(String groupBysItem) {
    this.groupBys.add(groupBysItem);
    return this;
  }

  /**
   * Group bys.
   *
   * @return groupBys
   */
  @JsonProperty(JSON_PROPERTY_GROUP_BYS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getGroupBys() {
    return groupBys;
  }

  public void setGroupBys(List<String> groupBys) {
    this.groupBys = groupBys;
  }

  public TopologyMapNetworkPathQuery latencyThresholds(List<Double> latencyThresholds) {
    this.latencyThresholds = latencyThresholds;
    return this;
  }

  public TopologyMapNetworkPathQuery addLatencyThresholdsItem(Double latencyThresholdsItem) {
    this.latencyThresholds.add(latencyThresholdsItem);
    return this;
  }

  /**
   * Latency thresholds for coloring edges by latency Currently supported values are [warning,
   * critical]
   *
   * @return latencyThresholds
   */
  @JsonProperty(JSON_PROPERTY_LATENCY_THRESHOLDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<Double> getLatencyThresholds() {
    return latencyThresholds;
  }

  public void setLatencyThresholds(List<Double> latencyThresholds) {
    this.latencyThresholds = latencyThresholds;
  }

  public TopologyMapNetworkPathQuery queryString(String queryString) {
    this.queryString = queryString;
    return this;
  }

  /**
   * Events syntax query string used for topology map data fetching. At read time, the topology map
   * combines this value with a query built from any pinned <code>test_ids</code>.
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

  public TopologyMapNetworkPathQuery testIds(List<TopologyMapNetworkPathQueryTestIdsItem> testIds) {
    this.testIds = testIds;
    if (testIds != null) {
      for (TopologyMapNetworkPathQueryTestIdsItem item : testIds) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public TopologyMapNetworkPathQuery addTestIdsItem(
      TopologyMapNetworkPathQueryTestIdsItem testIdsItem) {
    if (this.testIds == null) {
      this.testIds = new ArrayList<>();
    }
    this.testIds.add(testIdsItem);
    this.unparsed |= testIdsItem.unparsed;
    return this;
  }

  /**
   * Test ids.
   *
   * @return testIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEST_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<TopologyMapNetworkPathQueryTestIdsItem> getTestIds() {
    return testIds;
  }

  public void setTestIds(List<TopologyMapNetworkPathQueryTestIdsItem> testIds) {
    this.testIds = testIds;
    if (testIds != null) {
      for (TopologyMapNetworkPathQueryTestIdsItem item : testIds) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this TopologyMapNetworkPathQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TopologyMapNetworkPathQuery topologyMapNetworkPathQuery = (TopologyMapNetworkPathQuery) o;
    return Objects.equals(this.dataSource, topologyMapNetworkPathQuery.dataSource)
        && Objects.equals(this.groupBys, topologyMapNetworkPathQuery.groupBys)
        && Objects.equals(this.latencyThresholds, topologyMapNetworkPathQuery.latencyThresholds)
        && Objects.equals(this.queryString, topologyMapNetworkPathQuery.queryString)
        && Objects.equals(this.testIds, topologyMapNetworkPathQuery.testIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataSource, groupBys, latencyThresholds, queryString, testIds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TopologyMapNetworkPathQuery {\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    groupBys: ").append(toIndentedString(groupBys)).append("\n");
    sb.append("    latencyThresholds: ").append(toIndentedString(latencyThresholds)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    testIds: ").append(toIndentedString(testIds)).append("\n");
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
