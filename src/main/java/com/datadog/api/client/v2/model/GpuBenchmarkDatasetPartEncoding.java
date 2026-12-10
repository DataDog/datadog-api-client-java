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
 * The encoding of an uploaded part, <code>gzip</code> when the part was sent gzipped, <code>
 * identity</code> otherwise.
 */
@JsonSerialize(
    using = GpuBenchmarkDatasetPartEncoding.GpuBenchmarkDatasetPartEncodingSerializer.class)
public class GpuBenchmarkDatasetPartEncoding extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("gzip", "identity"));

  public static final GpuBenchmarkDatasetPartEncoding GZIP =
      new GpuBenchmarkDatasetPartEncoding("gzip");
  public static final GpuBenchmarkDatasetPartEncoding IDENTITY =
      new GpuBenchmarkDatasetPartEncoding("identity");

  GpuBenchmarkDatasetPartEncoding(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDatasetPartEncodingSerializer
      extends StdSerializer<GpuBenchmarkDatasetPartEncoding> {
    public GpuBenchmarkDatasetPartEncodingSerializer(Class<GpuBenchmarkDatasetPartEncoding> t) {
      super(t);
    }

    public GpuBenchmarkDatasetPartEncodingSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDatasetPartEncoding value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDatasetPartEncoding fromValue(String value) {
    return new GpuBenchmarkDatasetPartEncoding(value);
  }
}
