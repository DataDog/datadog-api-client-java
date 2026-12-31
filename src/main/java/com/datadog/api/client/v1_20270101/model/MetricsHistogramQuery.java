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

/** Metrics query configuration for histogram requests. */
@JsonPropertyOrder({
  MetricsHistogramQuery.JSON_PROPERTY_AGGREGATOR,
  MetricsHistogramQuery.JSON_PROPERTY_BYOC_CLUSTER,
  MetricsHistogramQuery.JSON_PROPERTY_CROSS_ORG_UUIDS,
  MetricsHistogramQuery.JSON_PROPERTY_DATA_SOURCE,
  MetricsHistogramQuery.JSON_PROPERTY_HISTOGRAM_MODE,
  MetricsHistogramQuery.JSON_PROPERTY_NAME,
  MetricsHistogramQuery.JSON_PROPERTY_QUERY,
  MetricsHistogramQuery.JSON_PROPERTY_SEMANTIC_MODE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricsHistogramQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AGGREGATOR = "aggregator";
  private WidgetAggregator aggregator;

  public static final String JSON_PROPERTY_BYOC_CLUSTER = "byoc_cluster";
  private String byocCluster;

  public static final String JSON_PROPERTY_CROSS_ORG_UUIDS = "cross_org_uuids";
  private List<String> crossOrgUuids = null;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private FormulaAndFunctionMetricDataSource dataSource;

  public static final String JSON_PROPERTY_HISTOGRAM_MODE = "histogram_mode";
  private HistogramMode histogramMode;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_SEMANTIC_MODE = "semantic_mode";
  private FormulaSemanticMode semanticMode;

  public MetricsHistogramQuery() {}

  @JsonCreator
  public MetricsHistogramQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          FormulaAndFunctionMetricDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.name = name;
    this.query = query;
  }

  public MetricsHistogramQuery aggregator(WidgetAggregator aggregator) {
    this.aggregator = aggregator;
    this.unparsed |= !aggregator.isValid();
    return this;
  }

  /**
   * Widget Aggregator.
   *
   * @return aggregator
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AGGREGATOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetAggregator getAggregator() {
    return aggregator;
  }

  public void setAggregator(WidgetAggregator aggregator) {
    if (!aggregator.isValid()) {
      this.unparsed = true;
    }
    this.aggregator = aggregator;
  }

  public MetricsHistogramQuery byocCluster(String byocCluster) {
    this.byocCluster = byocCluster;
    return this;
  }

  /**
   * Identifier of the BYOC (Bring Your Own Cloud) data plane to route this query to. The value is a
   * customer-defined data plane ID (e.g. <code>'dp-eu-central-1'</code>), sourced from <code>
   * GET /api/v2/byoc/dataplanes</code>. When undefined, the query is served by Datadog's default
   * storage.
   *
   * @return byocCluster
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BYOC_CLUSTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getByocCluster() {
    return byocCluster;
  }

  public void setByocCluster(String byocCluster) {
    this.byocCluster = byocCluster;
  }

  public MetricsHistogramQuery crossOrgUuids(List<String> crossOrgUuids) {
    this.crossOrgUuids = crossOrgUuids;
    return this;
  }

  public MetricsHistogramQuery addCrossOrgUuidsItem(String crossOrgUuidsItem) {
    if (this.crossOrgUuids == null) {
      this.crossOrgUuids = new ArrayList<>();
    }
    this.crossOrgUuids.add(crossOrgUuidsItem);
    return this;
  }

  /**
   * UUIDs of orgs to query, used when querying a different org than the one doing the querying
   * (cross-org queries)
   *
   * @return crossOrgUuids
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CROSS_ORG_UUIDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getCrossOrgUuids() {
    return crossOrgUuids;
  }

  public void setCrossOrgUuids(List<String> crossOrgUuids) {
    this.crossOrgUuids = crossOrgUuids;
  }

  public MetricsHistogramQuery dataSource(FormulaAndFunctionMetricDataSource dataSource) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    return this;
  }

  /**
   * Formula And Function Metric Data Source.
   *
   * @return dataSource
   */
  @JsonProperty(JSON_PROPERTY_DATA_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FormulaAndFunctionMetricDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(FormulaAndFunctionMetricDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public MetricsHistogramQuery histogramMode(HistogramMode histogramMode) {
    this.histogramMode = histogramMode;
    this.unparsed |= !histogramMode.isValid();
    return this;
  }

  /**
   * Indicates which mode to use for a metrics histogram query 'distribution_metric' - the
   * underlying metric is a distribution-type metric, which are stored in the backend as sketches.
   * This is used by our Distribution Metrics feature:
   * https://docs.datadoghq.com/graphing/metrics/distributions/ 'pre_binned_metric' - the underlying
   * metric is a count-type metric, whose values contain counts of data points, and the metric is
   * tagged with information about the value boundaries for each histogram bin. This form is used by
   * some OTel distribution metrics integrations, for example.
   *
   * @return histogramMode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HISTOGRAM_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public HistogramMode getHistogramMode() {
    return histogramMode;
  }

  public void setHistogramMode(HistogramMode histogramMode) {
    if (!histogramMode.isValid()) {
      this.unparsed = true;
    }
    this.histogramMode = histogramMode;
  }

  public MetricsHistogramQuery name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the query for use in formulas.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public MetricsHistogramQuery query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Query.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public MetricsHistogramQuery semanticMode(FormulaSemanticMode semanticMode) {
    this.semanticMode = semanticMode;
    this.unparsed |= !semanticMode.isValid();
    return this;
  }

  /**
   * Semantic mode for metrics queries. - <code>native</code>: Only include data matching the metric
   * name specified in the query. - <code>combined</code>: Include data for the named metric as well
   * as equivalent metrics from other naming schemes (such as OpenTelemetry).
   *
   * @return semanticMode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SEMANTIC_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FormulaSemanticMode getSemanticMode() {
    return semanticMode;
  }

  public void setSemanticMode(FormulaSemanticMode semanticMode) {
    if (!semanticMode.isValid()) {
      this.unparsed = true;
    }
    this.semanticMode = semanticMode;
  }

  /** Return true if this MetricsHistogramQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricsHistogramQuery metricsHistogramQuery = (MetricsHistogramQuery) o;
    return Objects.equals(this.aggregator, metricsHistogramQuery.aggregator)
        && Objects.equals(this.byocCluster, metricsHistogramQuery.byocCluster)
        && Objects.equals(this.crossOrgUuids, metricsHistogramQuery.crossOrgUuids)
        && Objects.equals(this.dataSource, metricsHistogramQuery.dataSource)
        && Objects.equals(this.histogramMode, metricsHistogramQuery.histogramMode)
        && Objects.equals(this.name, metricsHistogramQuery.name)
        && Objects.equals(this.query, metricsHistogramQuery.query)
        && Objects.equals(this.semanticMode, metricsHistogramQuery.semanticMode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        aggregator,
        byocCluster,
        crossOrgUuids,
        dataSource,
        histogramMode,
        name,
        query,
        semanticMode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricsHistogramQuery {\n");
    sb.append("    aggregator: ").append(toIndentedString(aggregator)).append("\n");
    sb.append("    byocCluster: ").append(toIndentedString(byocCluster)).append("\n");
    sb.append("    crossOrgUuids: ").append(toIndentedString(crossOrgUuids)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    histogramMode: ").append(toIndentedString(histogramMode)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    semanticMode: ").append(toIndentedString(semanticMode)).append("\n");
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
