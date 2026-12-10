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
 * A named AIPerf scenario. <code>agentx</code> replays the AgentX traces published by SemiAnalysis:
 * coding agent sessions, with their timing.
 */
@JsonSerialize(using = GpuBenchmarkScenarioName.GpuBenchmarkScenarioNameSerializer.class)
public class GpuBenchmarkScenarioName extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("agentx"));

  public static final GpuBenchmarkScenarioName AGENTX = new GpuBenchmarkScenarioName("agentx");

  GpuBenchmarkScenarioName(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkScenarioNameSerializer
      extends StdSerializer<GpuBenchmarkScenarioName> {
    public GpuBenchmarkScenarioNameSerializer(Class<GpuBenchmarkScenarioName> t) {
      super(t);
    }

    public GpuBenchmarkScenarioNameSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkScenarioName value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkScenarioName fromValue(String value) {
    return new GpuBenchmarkScenarioName(value);
  }
}
