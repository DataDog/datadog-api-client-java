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

/** Type of the GPU benchmark sweep comparison resource. */
@JsonSerialize(
    using = GpuBenchmarkSweepComparisonType.GpuBenchmarkSweepComparisonTypeSerializer.class)
public class GpuBenchmarkSweepComparisonType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gpu_benchmark_sweep_comparisons"));

  public static final GpuBenchmarkSweepComparisonType GPU_BENCHMARK_SWEEP_COMPARISONS =
      new GpuBenchmarkSweepComparisonType("gpu_benchmark_sweep_comparisons");

  GpuBenchmarkSweepComparisonType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkSweepComparisonTypeSerializer
      extends StdSerializer<GpuBenchmarkSweepComparisonType> {
    public GpuBenchmarkSweepComparisonTypeSerializer(Class<GpuBenchmarkSweepComparisonType> t) {
      super(t);
    }

    public GpuBenchmarkSweepComparisonTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkSweepComparisonType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkSweepComparisonType fromValue(String value) {
    return new GpuBenchmarkSweepComparisonType(value);
  }
}
