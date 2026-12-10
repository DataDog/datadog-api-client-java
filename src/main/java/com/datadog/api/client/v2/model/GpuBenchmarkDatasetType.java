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

/** The JSON:API type of a benchmark dataset. */
@JsonSerialize(using = GpuBenchmarkDatasetType.GpuBenchmarkDatasetTypeSerializer.class)
public class GpuBenchmarkDatasetType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gpu_benchmark_datasets"));

  public static final GpuBenchmarkDatasetType GPU_BENCHMARK_DATASETS =
      new GpuBenchmarkDatasetType("gpu_benchmark_datasets");

  GpuBenchmarkDatasetType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDatasetTypeSerializer
      extends StdSerializer<GpuBenchmarkDatasetType> {
    public GpuBenchmarkDatasetTypeSerializer(Class<GpuBenchmarkDatasetType> t) {
      super(t);
    }

    public GpuBenchmarkDatasetTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDatasetType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDatasetType fromValue(String value) {
    return new GpuBenchmarkDatasetType(value);
  }
}
