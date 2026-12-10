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

/** Type of the GPU benchmark run resource. */
@JsonSerialize(using = GpuBenchmarkRunType.GpuBenchmarkRunTypeSerializer.class)
public class GpuBenchmarkRunType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gpu_benchmark_runs"));

  public static final GpuBenchmarkRunType GPU_BENCHMARK_RUNS =
      new GpuBenchmarkRunType("gpu_benchmark_runs");

  GpuBenchmarkRunType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkRunTypeSerializer extends StdSerializer<GpuBenchmarkRunType> {
    public GpuBenchmarkRunTypeSerializer(Class<GpuBenchmarkRunType> t) {
      super(t);
    }

    public GpuBenchmarkRunTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkRunType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkRunType fromValue(String value) {
    return new GpuBenchmarkRunType(value);
  }
}
