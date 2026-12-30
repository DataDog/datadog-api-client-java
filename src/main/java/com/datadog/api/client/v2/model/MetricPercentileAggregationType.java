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

/** The type of percentile aggregation resource. */
@JsonSerialize(
    using = MetricPercentileAggregationType.MetricPercentileAggregationTypeSerializer.class)
public class MetricPercentileAggregationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("percentile_aggregations"));

  public static final MetricPercentileAggregationType PERCENTILE_AGGREGATIONS =
      new MetricPercentileAggregationType("percentile_aggregations");

  MetricPercentileAggregationType(String value) {
    super(value, allowedValues);
  }

  public static class MetricPercentileAggregationTypeSerializer
      extends StdSerializer<MetricPercentileAggregationType> {
    public MetricPercentileAggregationTypeSerializer(Class<MetricPercentileAggregationType> t) {
      super(t);
    }

    public MetricPercentileAggregationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricPercentileAggregationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricPercentileAggregationType fromValue(String value) {
    return new MetricPercentileAggregationType(value);
  }
}
