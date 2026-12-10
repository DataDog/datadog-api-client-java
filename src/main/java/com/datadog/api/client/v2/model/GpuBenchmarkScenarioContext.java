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
 * Context length of the replayed traces. Use <code>256k</code> for endpoints with a context window
 * of about 256k tokens.
 */
@JsonSerialize(using = GpuBenchmarkScenarioContext.GpuBenchmarkScenarioContextSerializer.class)
public class GpuBenchmarkScenarioContext extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("1m", "256k"));

  public static final GpuBenchmarkScenarioContext CONTEXT_1M =
      new GpuBenchmarkScenarioContext("1m");
  public static final GpuBenchmarkScenarioContext CONTEXT_256K =
      new GpuBenchmarkScenarioContext("256k");

  GpuBenchmarkScenarioContext(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkScenarioContextSerializer
      extends StdSerializer<GpuBenchmarkScenarioContext> {
    public GpuBenchmarkScenarioContextSerializer(Class<GpuBenchmarkScenarioContext> t) {
      super(t);
    }

    public GpuBenchmarkScenarioContextSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkScenarioContext value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkScenarioContext fromValue(String value) {
    return new GpuBenchmarkScenarioContext(value);
  }
}
