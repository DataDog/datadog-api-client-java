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
 * Where the price comes from. <code>benchmark</code> is the benchmark's <code>gpu.hour_price_usd
 * </code>; <code>cloud_cost_management</code> is Cloud Cost Management's on-demand catalog price of
 * each GPU's instance; <code>list_price</code> is an on-demand cloud list price for the GPU model,
 * used for at least one GPU.
 */
@JsonSerialize(using = GpuBenchmarkCostSource.GpuBenchmarkCostSourceSerializer.class)
public class GpuBenchmarkCostSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("benchmark", "cloud_cost_management", "list_price"));

  public static final GpuBenchmarkCostSource BENCHMARK = new GpuBenchmarkCostSource("benchmark");
  public static final GpuBenchmarkCostSource CLOUD_COST_MANAGEMENT =
      new GpuBenchmarkCostSource("cloud_cost_management");
  public static final GpuBenchmarkCostSource LIST_PRICE = new GpuBenchmarkCostSource("list_price");

  GpuBenchmarkCostSource(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkCostSourceSerializer
      extends StdSerializer<GpuBenchmarkCostSource> {
    public GpuBenchmarkCostSourceSerializer(Class<GpuBenchmarkCostSource> t) {
      super(t);
    }

    public GpuBenchmarkCostSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkCostSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkCostSource fromValue(String value) {
    return new GpuBenchmarkCostSource(value);
  }
}
