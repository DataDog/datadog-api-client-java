/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.datadog.api.client.ModelEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Why an estimate was or wasn't computed. Only <code>ok</code> carries cardinalities. - <code>
 * unsupported_metric_type</code>: Agent-side tag aggregation only applies to distributions and
 * rates. - <code>no_tag_configuration</code>: the metric has no tag configuration, or an empty
 * exclude list, so there is nothing to aggregate away. - <code>recently_configured</code>: the tag
 * configuration changed inside the estimation window. - <code>no_ingested_volume</code>: the metric
 * reported no Ingested cardinality over the last hour. - <code>no_cardinality_data</code>: the
 * estimator had no data for the metric over the estimation window. - <code>metric_not_found</code>:
 * the metric doesn't exist. - <code>error</code>: the estimate failed or didn't finish in time;
 * retrying may succeed.
 */
@JsonSerialize(
    using = MetricTagAggregationEstimateStatus.MetricTagAggregationEstimateStatusSerializer.class)
public class MetricTagAggregationEstimateStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "ok",
              "unsupported_metric_type",
              "no_tag_configuration",
              "recently_configured",
              "no_ingested_volume",
              "no_cardinality_data",
              "metric_not_found",
              "error"));

  public static final MetricTagAggregationEstimateStatus OK =
      new MetricTagAggregationEstimateStatus("ok");
  public static final MetricTagAggregationEstimateStatus UNSUPPORTED_METRIC_TYPE =
      new MetricTagAggregationEstimateStatus("unsupported_metric_type");
  public static final MetricTagAggregationEstimateStatus NO_TAG_CONFIGURATION =
      new MetricTagAggregationEstimateStatus("no_tag_configuration");
  public static final MetricTagAggregationEstimateStatus RECENTLY_CONFIGURED =
      new MetricTagAggregationEstimateStatus("recently_configured");
  public static final MetricTagAggregationEstimateStatus NO_INGESTED_VOLUME =
      new MetricTagAggregationEstimateStatus("no_ingested_volume");
  public static final MetricTagAggregationEstimateStatus NO_CARDINALITY_DATA =
      new MetricTagAggregationEstimateStatus("no_cardinality_data");
  public static final MetricTagAggregationEstimateStatus METRIC_NOT_FOUND =
      new MetricTagAggregationEstimateStatus("metric_not_found");
  public static final MetricTagAggregationEstimateStatus ERROR =
      new MetricTagAggregationEstimateStatus("error");

  MetricTagAggregationEstimateStatus(String value) {
    super(value, allowedValues);
  }

  public static class MetricTagAggregationEstimateStatusSerializer
      extends StdSerializer<MetricTagAggregationEstimateStatus> {
    public MetricTagAggregationEstimateStatusSerializer(
        Class<MetricTagAggregationEstimateStatus> t) {
      super(t);
    }

    public MetricTagAggregationEstimateStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricTagAggregationEstimateStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricTagAggregationEstimateStatus fromValue(String value) {
    return new MetricTagAggregationEstimateStatus(value);
  }
}
