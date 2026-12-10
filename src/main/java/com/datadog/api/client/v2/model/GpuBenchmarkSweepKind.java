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
 * Kind of sweep. <code>search</code> finds the highest concurrency whose share of requests within
 * the targets reaches <code>goodput_threshold</code>, and needs targets; <code>curve</code> runs
 * every concurrency in <code>concurrency_levels</code>.
 */
@JsonSerialize(using = GpuBenchmarkSweepKind.GpuBenchmarkSweepKindSerializer.class)
public class GpuBenchmarkSweepKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("search", "curve"));

  public static final GpuBenchmarkSweepKind SEARCH = new GpuBenchmarkSweepKind("search");
  public static final GpuBenchmarkSweepKind CURVE = new GpuBenchmarkSweepKind("curve");

  GpuBenchmarkSweepKind(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkSweepKindSerializer extends StdSerializer<GpuBenchmarkSweepKind> {
    public GpuBenchmarkSweepKindSerializer(Class<GpuBenchmarkSweepKind> t) {
      super(t);
    }

    public GpuBenchmarkSweepKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkSweepKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkSweepKind fromValue(String value) {
    return new GpuBenchmarkSweepKind(value);
  }
}
