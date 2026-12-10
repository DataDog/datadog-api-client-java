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
 * Whether every source of the configuration was read: <code>complete</code>, <code>partial</code>
 * (a source could not be read) or <code>failed</code> (none could).
 */
@JsonSerialize(
    using = GpuBenchmarkConfigCaptureStatus.GpuBenchmarkConfigCaptureStatusSerializer.class)
public class GpuBenchmarkConfigCaptureStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("complete", "partial", "failed"));

  public static final GpuBenchmarkConfigCaptureStatus COMPLETE =
      new GpuBenchmarkConfigCaptureStatus("complete");
  public static final GpuBenchmarkConfigCaptureStatus PARTIAL =
      new GpuBenchmarkConfigCaptureStatus("partial");
  public static final GpuBenchmarkConfigCaptureStatus FAILED =
      new GpuBenchmarkConfigCaptureStatus("failed");

  GpuBenchmarkConfigCaptureStatus(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkConfigCaptureStatusSerializer
      extends StdSerializer<GpuBenchmarkConfigCaptureStatus> {
    public GpuBenchmarkConfigCaptureStatusSerializer(Class<GpuBenchmarkConfigCaptureStatus> t) {
      super(t);
    }

    public GpuBenchmarkConfigCaptureStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkConfigCaptureStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkConfigCaptureStatus fromValue(String value) {
    return new GpuBenchmarkConfigCaptureStatus(value);
  }
}
