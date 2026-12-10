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
 * The status of a benchmark dataset, <code>uploading</code> until its upload completes, then <code>
 * ready</code>. A dataset in a cluster has nothing to upload, and is <code>ready</code> once
 * created.
 */
@JsonSerialize(using = GpuBenchmarkDatasetStatus.GpuBenchmarkDatasetStatusSerializer.class)
public class GpuBenchmarkDatasetStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("uploading", "ready"));

  public static final GpuBenchmarkDatasetStatus UPLOADING =
      new GpuBenchmarkDatasetStatus("uploading");
  public static final GpuBenchmarkDatasetStatus READY = new GpuBenchmarkDatasetStatus("ready");

  GpuBenchmarkDatasetStatus(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDatasetStatusSerializer
      extends StdSerializer<GpuBenchmarkDatasetStatus> {
    public GpuBenchmarkDatasetStatusSerializer(Class<GpuBenchmarkDatasetStatus> t) {
      super(t);
    }

    public GpuBenchmarkDatasetStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDatasetStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDatasetStatus fromValue(String value) {
    return new GpuBenchmarkDatasetStatus(value);
  }
}
