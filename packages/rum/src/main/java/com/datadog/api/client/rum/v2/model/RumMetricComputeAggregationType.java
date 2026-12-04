/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

import com.datadog.api.client.core.ModelEnum;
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
 * The type of aggregation to use. <code>count</code> counts the matching events. <code>distribution
 * </code> aggregates the values found at <code>path</code>.
 */
@JsonSerialize(
    using = RumMetricComputeAggregationType.RumMetricComputeAggregationTypeSerializer.class)
public class RumMetricComputeAggregationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("count", "distribution"));

  public static final RumMetricComputeAggregationType COUNT =
      new RumMetricComputeAggregationType("count");
  public static final RumMetricComputeAggregationType DISTRIBUTION =
      new RumMetricComputeAggregationType("distribution");

  RumMetricComputeAggregationType(String value) {
    super(value, allowedValues);
  }

  public static class RumMetricComputeAggregationTypeSerializer
      extends StdSerializer<RumMetricComputeAggregationType> {
    public RumMetricComputeAggregationTypeSerializer(Class<RumMetricComputeAggregationType> t) {
      super(t);
    }

    public RumMetricComputeAggregationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RumMetricComputeAggregationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RumMetricComputeAggregationType fromValue(String value) {
    return new RumMetricComputeAggregationType(value);
  }
}
