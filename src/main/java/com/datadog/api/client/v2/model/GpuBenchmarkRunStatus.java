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
 * Status of a run. <code>queued</code>, <code>applying</code>, <code>running</code> and <code>
 * collecting</code> are in progress; <code>completed</code>, <code>cancelled</code>, <code>failed
 * </code>, <code>invalid</code> and <code>timeout</code> are final.
 */
@JsonSerialize(using = GpuBenchmarkRunStatus.GpuBenchmarkRunStatusSerializer.class)
public class GpuBenchmarkRunStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "queued",
              "applying",
              "running",
              "collecting",
              "completed",
              "cancelled",
              "failed",
              "invalid",
              "timeout"));

  public static final GpuBenchmarkRunStatus QUEUED = new GpuBenchmarkRunStatus("queued");
  public static final GpuBenchmarkRunStatus APPLYING = new GpuBenchmarkRunStatus("applying");
  public static final GpuBenchmarkRunStatus RUNNING = new GpuBenchmarkRunStatus("running");
  public static final GpuBenchmarkRunStatus COLLECTING = new GpuBenchmarkRunStatus("collecting");
  public static final GpuBenchmarkRunStatus COMPLETED = new GpuBenchmarkRunStatus("completed");
  public static final GpuBenchmarkRunStatus CANCELLED = new GpuBenchmarkRunStatus("cancelled");
  public static final GpuBenchmarkRunStatus FAILED = new GpuBenchmarkRunStatus("failed");
  public static final GpuBenchmarkRunStatus INVALID = new GpuBenchmarkRunStatus("invalid");
  public static final GpuBenchmarkRunStatus TIMEOUT = new GpuBenchmarkRunStatus("timeout");

  GpuBenchmarkRunStatus(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkRunStatusSerializer extends StdSerializer<GpuBenchmarkRunStatus> {
    public GpuBenchmarkRunStatusSerializer(Class<GpuBenchmarkRunStatus> t) {
      super(t);
    }

    public GpuBenchmarkRunStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkRunStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkRunStatus fromValue(String value) {
    return new GpuBenchmarkRunStatus(value);
  }
}
