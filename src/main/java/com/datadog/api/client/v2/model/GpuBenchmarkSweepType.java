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

/** Type of the GPU benchmark sweep resource. */
@JsonSerialize(using = GpuBenchmarkSweepType.GpuBenchmarkSweepTypeSerializer.class)
public class GpuBenchmarkSweepType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gpu_benchmark_sweeps"));

  public static final GpuBenchmarkSweepType GPU_BENCHMARK_SWEEPS =
      new GpuBenchmarkSweepType("gpu_benchmark_sweeps");

  GpuBenchmarkSweepType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkSweepTypeSerializer extends StdSerializer<GpuBenchmarkSweepType> {
    public GpuBenchmarkSweepTypeSerializer(Class<GpuBenchmarkSweepType> t) {
      super(t);
    }

    public GpuBenchmarkSweepTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkSweepType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkSweepType fromValue(String value) {
    return new GpuBenchmarkSweepType(value);
  }
}
