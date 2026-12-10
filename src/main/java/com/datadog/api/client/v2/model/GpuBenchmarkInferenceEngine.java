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

/** Inference engine of the deployment. */
@JsonSerialize(using = GpuBenchmarkInferenceEngine.GpuBenchmarkInferenceEngineSerializer.class)
public class GpuBenchmarkInferenceEngine extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("vllm", "sglang", "trtllm", "unknown"));

  public static final GpuBenchmarkInferenceEngine VLLM = new GpuBenchmarkInferenceEngine("vllm");
  public static final GpuBenchmarkInferenceEngine SGLANG =
      new GpuBenchmarkInferenceEngine("sglang");
  public static final GpuBenchmarkInferenceEngine TRTLLM =
      new GpuBenchmarkInferenceEngine("trtllm");
  public static final GpuBenchmarkInferenceEngine UNKNOWN =
      new GpuBenchmarkInferenceEngine("unknown");

  GpuBenchmarkInferenceEngine(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkInferenceEngineSerializer
      extends StdSerializer<GpuBenchmarkInferenceEngine> {
    public GpuBenchmarkInferenceEngineSerializer(Class<GpuBenchmarkInferenceEngine> t) {
      super(t);
    }

    public GpuBenchmarkInferenceEngineSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkInferenceEngine value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkInferenceEngine fromValue(String value) {
    return new GpuBenchmarkInferenceEngine(value);
  }
}
