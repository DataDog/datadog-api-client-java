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
 * Aggregation to compute. <code>cardinality</code> counts distinct values; <code>pc75</code> to
 * <code>pc99</code> are percentiles.
 */
@JsonSerialize(
    using = RecommendationsAggregateFunction.RecommendationsAggregateFunctionSerializer.class)
public class RecommendationsAggregateFunction extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "count",
              "cardinality",
              "sum",
              "avg",
              "min",
              "max",
              "median",
              "pc75",
              "pc90",
              "pc95",
              "pc98",
              "pc99"));

  public static final RecommendationsAggregateFunction COUNT =
      new RecommendationsAggregateFunction("count");
  public static final RecommendationsAggregateFunction CARDINALITY =
      new RecommendationsAggregateFunction("cardinality");
  public static final RecommendationsAggregateFunction SUM =
      new RecommendationsAggregateFunction("sum");
  public static final RecommendationsAggregateFunction AVG =
      new RecommendationsAggregateFunction("avg");
  public static final RecommendationsAggregateFunction MIN =
      new RecommendationsAggregateFunction("min");
  public static final RecommendationsAggregateFunction MAX =
      new RecommendationsAggregateFunction("max");
  public static final RecommendationsAggregateFunction MEDIAN =
      new RecommendationsAggregateFunction("median");
  public static final RecommendationsAggregateFunction PERCENTILE_75 =
      new RecommendationsAggregateFunction("pc75");
  public static final RecommendationsAggregateFunction PERCENTILE_90 =
      new RecommendationsAggregateFunction("pc90");
  public static final RecommendationsAggregateFunction PERCENTILE_95 =
      new RecommendationsAggregateFunction("pc95");
  public static final RecommendationsAggregateFunction PERCENTILE_98 =
      new RecommendationsAggregateFunction("pc98");
  public static final RecommendationsAggregateFunction PERCENTILE_99 =
      new RecommendationsAggregateFunction("pc99");

  RecommendationsAggregateFunction(String value) {
    super(value, allowedValues);
  }

  public static class RecommendationsAggregateFunctionSerializer
      extends StdSerializer<RecommendationsAggregateFunction> {
    public RecommendationsAggregateFunctionSerializer(Class<RecommendationsAggregateFunction> t) {
      super(t);
    }

    public RecommendationsAggregateFunctionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RecommendationsAggregateFunction value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RecommendationsAggregateFunction fromValue(String value) {
    return new RecommendationsAggregateFunction(value);
  }
}
