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

/** Tag aggregation estimate resource type. */
@JsonSerialize(
    using = MetricTagAggregationEstimateType.MetricTagAggregationEstimateTypeSerializer.class)
public class MetricTagAggregationEstimateType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("metric_tag_aggregation_estimates"));

  public static final MetricTagAggregationEstimateType METRIC_TAG_AGGREGATION_ESTIMATES =
      new MetricTagAggregationEstimateType("metric_tag_aggregation_estimates");

  MetricTagAggregationEstimateType(String value) {
    super(value, allowedValues);
  }

  public static class MetricTagAggregationEstimateTypeSerializer
      extends StdSerializer<MetricTagAggregationEstimateType> {
    public MetricTagAggregationEstimateTypeSerializer(Class<MetricTagAggregationEstimateType> t) {
      super(t);
    }

    public MetricTagAggregationEstimateTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricTagAggregationEstimateType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricTagAggregationEstimateType fromValue(String value) {
    return new MetricTagAggregationEstimateType(value);
  }
}
