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
 * How the run compared with was picked: <code>requested</code> with <code>with</code>, the
 * benchmark's pinned <code>baseline</code>, or the <code>previous</code> completed run with the
 * same definition.
 */
@JsonSerialize(using = GpuBenchmarkComparisonSource.GpuBenchmarkComparisonSourceSerializer.class)
public class GpuBenchmarkComparisonSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("requested", "baseline", "previous"));

  public static final GpuBenchmarkComparisonSource REQUESTED =
      new GpuBenchmarkComparisonSource("requested");
  public static final GpuBenchmarkComparisonSource BASELINE =
      new GpuBenchmarkComparisonSource("baseline");
  public static final GpuBenchmarkComparisonSource PREVIOUS =
      new GpuBenchmarkComparisonSource("previous");

  GpuBenchmarkComparisonSource(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkComparisonSourceSerializer
      extends StdSerializer<GpuBenchmarkComparisonSource> {
    public GpuBenchmarkComparisonSourceSerializer(Class<GpuBenchmarkComparisonSource> t) {
      super(t);
    }

    public GpuBenchmarkComparisonSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkComparisonSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkComparisonSource fromValue(String value) {
    return new GpuBenchmarkComparisonSource(value);
  }
}
