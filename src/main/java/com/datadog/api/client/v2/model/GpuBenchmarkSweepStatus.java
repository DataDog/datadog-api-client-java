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

/** Status of a sweep. */
@JsonSerialize(using = GpuBenchmarkSweepStatus.GpuBenchmarkSweepStatusSerializer.class)
public class GpuBenchmarkSweepStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("queued", "running", "completed", "cancelled", "failed"));

  public static final GpuBenchmarkSweepStatus QUEUED = new GpuBenchmarkSweepStatus("queued");
  public static final GpuBenchmarkSweepStatus RUNNING = new GpuBenchmarkSweepStatus("running");
  public static final GpuBenchmarkSweepStatus COMPLETED = new GpuBenchmarkSweepStatus("completed");
  public static final GpuBenchmarkSweepStatus CANCELLED = new GpuBenchmarkSweepStatus("cancelled");
  public static final GpuBenchmarkSweepStatus FAILED = new GpuBenchmarkSweepStatus("failed");

  GpuBenchmarkSweepStatus(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkSweepStatusSerializer
      extends StdSerializer<GpuBenchmarkSweepStatus> {
    public GpuBenchmarkSweepStatusSerializer(Class<GpuBenchmarkSweepStatus> t) {
      super(t);
    }

    public GpuBenchmarkSweepStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkSweepStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkSweepStatus fromValue(String value) {
    return new GpuBenchmarkSweepStatus(value);
  }
}
