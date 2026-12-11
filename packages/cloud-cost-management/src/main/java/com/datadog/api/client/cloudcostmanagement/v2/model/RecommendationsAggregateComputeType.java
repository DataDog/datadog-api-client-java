/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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
 * <code>total</code> returns one value per bucket. <code>timeseries</code> returns one point per
 * <code>interval</code>. Defaults to <code>timeseries</code> when the time range holds more than
 * one generation or <code>interval</code> is set, and to <code>total</code> otherwise.
 */
@JsonSerialize(
    using = RecommendationsAggregateComputeType.RecommendationsAggregateComputeTypeSerializer.class)
public class RecommendationsAggregateComputeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("total", "timeseries"));

  public static final RecommendationsAggregateComputeType TOTAL =
      new RecommendationsAggregateComputeType("total");
  public static final RecommendationsAggregateComputeType TIMESERIES =
      new RecommendationsAggregateComputeType("timeseries");

  RecommendationsAggregateComputeType(String value) {
    super(value, allowedValues);
  }

  public static class RecommendationsAggregateComputeTypeSerializer
      extends StdSerializer<RecommendationsAggregateComputeType> {
    public RecommendationsAggregateComputeTypeSerializer(
        Class<RecommendationsAggregateComputeType> t) {
      super(t);
    }

    public RecommendationsAggregateComputeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RecommendationsAggregateComputeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RecommendationsAggregateComputeType fromValue(String value) {
    return new RecommendationsAggregateComputeType(value);
  }
}
