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

/** Type of the GPU benchmark resource. */
@JsonSerialize(using = GpuBenchmarkType.GpuBenchmarkTypeSerializer.class)
public class GpuBenchmarkType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gpu_benchmarks"));

  public static final GpuBenchmarkType GPU_BENCHMARKS = new GpuBenchmarkType("gpu_benchmarks");

  GpuBenchmarkType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkTypeSerializer extends StdSerializer<GpuBenchmarkType> {
    public GpuBenchmarkTypeSerializer(Class<GpuBenchmarkType> t) {
      super(t);
    }

    public GpuBenchmarkTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(GpuBenchmarkType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkType fromValue(String value) {
    return new GpuBenchmarkType(value);
  }
}
