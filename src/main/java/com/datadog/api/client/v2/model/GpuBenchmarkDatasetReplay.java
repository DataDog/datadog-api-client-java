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
 * How a dataset is replayed: <code>concurrency</code> has <code>concurrency</code> users replay its
 * sessions, honoring their recorded delays; <code>timestamps</code> sends each request at its
 * recorded time, with <code>concurrency</code> as a cap and no warm-up, and needs a dataset whose
 * records all have a timestamp.
 */
@JsonSerialize(using = GpuBenchmarkDatasetReplay.GpuBenchmarkDatasetReplaySerializer.class)
public class GpuBenchmarkDatasetReplay extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("concurrency", "timestamps"));

  public static final GpuBenchmarkDatasetReplay CONCURRENCY =
      new GpuBenchmarkDatasetReplay("concurrency");
  public static final GpuBenchmarkDatasetReplay TIMESTAMPS =
      new GpuBenchmarkDatasetReplay("timestamps");

  GpuBenchmarkDatasetReplay(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDatasetReplaySerializer
      extends StdSerializer<GpuBenchmarkDatasetReplay> {
    public GpuBenchmarkDatasetReplaySerializer(Class<GpuBenchmarkDatasetReplay> t) {
      super(t);
    }

    public GpuBenchmarkDatasetReplaySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDatasetReplay value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDatasetReplay fromValue(String value) {
    return new GpuBenchmarkDatasetReplay(value);
  }
}
