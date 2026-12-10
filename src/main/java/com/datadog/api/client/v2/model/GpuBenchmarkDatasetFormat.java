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

/** The format of the records of a benchmark dataset. */
@JsonSerialize(using = GpuBenchmarkDatasetFormat.GpuBenchmarkDatasetFormatSerializer.class)
public class GpuBenchmarkDatasetFormat extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("mooncake_trace", "weka_trace"));

  public static final GpuBenchmarkDatasetFormat MOONCAKE_TRACE =
      new GpuBenchmarkDatasetFormat("mooncake_trace");
  public static final GpuBenchmarkDatasetFormat WEKA_TRACE =
      new GpuBenchmarkDatasetFormat("weka_trace");

  GpuBenchmarkDatasetFormat(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDatasetFormatSerializer
      extends StdSerializer<GpuBenchmarkDatasetFormat> {
    public GpuBenchmarkDatasetFormatSerializer(Class<GpuBenchmarkDatasetFormat> t) {
      super(t);
    }

    public GpuBenchmarkDatasetFormatSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDatasetFormat value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDatasetFormat fromValue(String value) {
    return new GpuBenchmarkDatasetFormat(value);
  }
}
