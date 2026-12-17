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
 * Who ran the run: <code>datadog</code> from Datadog's infrastructure, <code>cluster</code> in your
 * cluster through its Private Action Runner, or <code>imported</code>: run by you and imported from
 * its AIPerf summary.
 */
@JsonSerialize(using = GpuBenchmarkRunSource.GpuBenchmarkRunSourceSerializer.class)
public class GpuBenchmarkRunSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("datadog", "cluster", "imported"));

  public static final GpuBenchmarkRunSource DATADOG = new GpuBenchmarkRunSource("datadog");
  public static final GpuBenchmarkRunSource CLUSTER = new GpuBenchmarkRunSource("cluster");
  public static final GpuBenchmarkRunSource IMPORTED = new GpuBenchmarkRunSource("imported");

  GpuBenchmarkRunSource(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkRunSourceSerializer extends StdSerializer<GpuBenchmarkRunSource> {
    public GpuBenchmarkRunSourceSerializer(Class<GpuBenchmarkRunSource> t) {
      super(t);
    }

    public GpuBenchmarkRunSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkRunSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkRunSource fromValue(String value) {
    return new GpuBenchmarkRunSource(value);
  }
}
