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
 * Outcome of a sweep: <code>found</code> (a level above the result failed), <code>reached_max
 * </code> (the highest level tried passed, so the result is a lower bound) or <code>none</code>
 * (even the lowest level failed).
 */
@JsonSerialize(using = GpuBenchmarkSweepResultKind.GpuBenchmarkSweepResultKindSerializer.class)
public class GpuBenchmarkSweepResultKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("found", "reached_max", "none"));

  public static final GpuBenchmarkSweepResultKind FOUND = new GpuBenchmarkSweepResultKind("found");
  public static final GpuBenchmarkSweepResultKind REACHED_MAX =
      new GpuBenchmarkSweepResultKind("reached_max");
  public static final GpuBenchmarkSweepResultKind NONE = new GpuBenchmarkSweepResultKind("none");

  GpuBenchmarkSweepResultKind(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkSweepResultKindSerializer
      extends StdSerializer<GpuBenchmarkSweepResultKind> {
    public GpuBenchmarkSweepResultKindSerializer(Class<GpuBenchmarkSweepResultKind> t) {
      super(t);
    }

    public GpuBenchmarkSweepResultKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkSweepResultKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkSweepResultKind fromValue(String value) {
    return new GpuBenchmarkSweepResultKind(value);
  }
}
