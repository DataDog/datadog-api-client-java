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

/** Topology Map Data Observability Lineage Query. */
@JsonPropertyOrder({
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_DATA_SOURCE,
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_DOWNSTREAM_DEPTH,
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_HIDDEN_PLATFORMS_FILTER,
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_QUERY_STRING,
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_SELECTED_NODE_TYPES,
  TopologyMapDataObservabilityLineageQuery.JSON_PROPERTY_UPSTREAM_DEPTH
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TopologyMapDataObservabilityLineageQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private TopologyMapDataObservabilityLineageQueryDataSource dataSource;

  public static final String JSON_PROPERTY_DOWNSTREAM_DEPTH = "downstream_depth";
  private Double downstreamDepth;

  public static final String JSON_PROPERTY_HIDDEN_PLATFORMS_FILTER = "hidden_platforms_filter";
  private List<String> hiddenPlatformsFilter = null;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_SELECTED_NODE_TYPES = "selected_node_types";
  private List<String> selectedNodeTypes = null;

  public static final String JSON_PROPERTY_UPSTREAM_DEPTH = "upstream_depth";
  private Double upstreamDepth;

  public TopologyMapDataObservabilityLineageQuery() {}

  @JsonCreator
  public TopologyMapDataObservabilityLineageQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          TopologyMapDataObservabilityLineageQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.queryString = queryString;
  }

  public TopologyMapDataObservabilityLineageQuery dataSource(
      TopologyMapDataObservabilityLineageQueryDataSource dataSource) {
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
  public TopologyMapDataObservabilityLineageQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(TopologyMapDataObservabilityLineageQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public TopologyMapDataObservabilityLineageQuery downstreamDepth(Double downstreamDepth) {
    this.downstreamDepth = downstreamDepth;
    return this;
  }

  /**
   * Max number of downstream hops to render from the anchor. Undefined falls back to the default
   * limit (10 currently).
   *
   * @return downstreamDepth
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DOWNSTREAM_DEPTH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getDownstreamDepth() {
    return downstreamDepth;
  }

  public void setDownstreamDepth(Double downstreamDepth) {
    this.downstreamDepth = downstreamDepth;
  }

  public TopologyMapDataObservabilityLineageQuery hiddenPlatformsFilter(
      List<String> hiddenPlatformsFilter) {
    this.hiddenPlatformsFilter = hiddenPlatformsFilter;
    return this;
  }

  public TopologyMapDataObservabilityLineageQuery addHiddenPlatformsFilterItem(
      String hiddenPlatformsFilterItem) {
    if (this.hiddenPlatformsFilter == null) {
      this.hiddenPlatformsFilter = new ArrayList<>();
    }
    this.hiddenPlatformsFilter.add(hiddenPlatformsFilterItem);
    return this;
  }

  /**
   * List of platform/node-type identifiers to hide on the topology map (for example, <code>
   * "snowflake/database_table"</code> or <code>"dbt/dbt_model"</code>). When omitted, no node types
   * are hidden.
   *
   * @return hiddenPlatformsFilter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HIDDEN_PLATFORMS_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getHiddenPlatformsFilter() {
    return hiddenPlatformsFilter;
  }

  public void setHiddenPlatformsFilter(List<String> hiddenPlatformsFilter) {
    this.hiddenPlatformsFilter = hiddenPlatformsFilter;
  }

  public TopologyMapDataObservabilityLineageQuery queryString(String queryString) {
    this.queryString = queryString;
    return this;
  }

  /**
   * Query string for filtering and anchoring lineage graph nodes.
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

  public TopologyMapDataObservabilityLineageQuery selectedNodeTypes(
      List<String> selectedNodeTypes) {
    this.selectedNodeTypes = selectedNodeTypes;
    return this;
  }

  public TopologyMapDataObservabilityLineageQuery addSelectedNodeTypesItem(
      String selectedNodeTypesItem) {
    if (this.selectedNodeTypes == null) {
      this.selectedNodeTypes = new ArrayList<>();
    }
    this.selectedNodeTypes.add(selectedNodeTypesItem);
    return this;
  }

  /**
   * Node-type schema IDs selected via the Group by control. Undefined means defaults derived from
   * the hierarchy.
   *
   * @return selectedNodeTypes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SELECTED_NODE_TYPES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getSelectedNodeTypes() {
    return selectedNodeTypes;
  }

  public void setSelectedNodeTypes(List<String> selectedNodeTypes) {
    this.selectedNodeTypes = selectedNodeTypes;
  }

  public TopologyMapDataObservabilityLineageQuery upstreamDepth(Double upstreamDepth) {
    this.upstreamDepth = upstreamDepth;
    return this;
  }

  /**
   * Max number of upstream hops to render from the anchor. Undefined falls back to the default
   * limit (10 currently).
   *
   * @return upstreamDepth
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPSTREAM_DEPTH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getUpstreamDepth() {
    return upstreamDepth;
  }

  public void setUpstreamDepth(Double upstreamDepth) {
    this.upstreamDepth = upstreamDepth;
  }

  /** Return true if this TopologyMapDataObservabilityLineageQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TopologyMapDataObservabilityLineageQuery topologyMapDataObservabilityLineageQuery =
        (TopologyMapDataObservabilityLineageQuery) o;
    return Objects.equals(this.dataSource, topologyMapDataObservabilityLineageQuery.dataSource)
        && Objects.equals(
            this.downstreamDepth, topologyMapDataObservabilityLineageQuery.downstreamDepth)
        && Objects.equals(
            this.hiddenPlatformsFilter,
            topologyMapDataObservabilityLineageQuery.hiddenPlatformsFilter)
        && Objects.equals(this.queryString, topologyMapDataObservabilityLineageQuery.queryString)
        && Objects.equals(
            this.selectedNodeTypes, topologyMapDataObservabilityLineageQuery.selectedNodeTypes)
        && Objects.equals(
            this.upstreamDepth, topologyMapDataObservabilityLineageQuery.upstreamDepth);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        dataSource,
        downstreamDepth,
        hiddenPlatformsFilter,
        queryString,
        selectedNodeTypes,
        upstreamDepth);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TopologyMapDataObservabilityLineageQuery {\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    downstreamDepth: ").append(toIndentedString(downstreamDepth)).append("\n");
    sb.append("    hiddenPlatformsFilter: ")
        .append(toIndentedString(hiddenPlatformsFilter))
        .append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    selectedNodeTypes: ").append(toIndentedString(selectedNodeTypes)).append("\n");
    sb.append("    upstreamDepth: ").append(toIndentedString(upstreamDepth)).append("\n");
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
