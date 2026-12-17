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
 * Whether two runs measure the same thing. <code>settings_changed</code>: a field of the run
 * definition differs; across benchmarks, only the workload and the request body count. <code>
 * source_changed</code>: the settings match, but only one of the runs was imported, so they were
 * measured from different networks.
 */
@JsonSerialize(using = GpuBenchmarkComparability.GpuBenchmarkComparabilitySerializer.class)
public class GpuBenchmarkComparability extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("comparable", "settings_changed", "source_changed"));

  public static final GpuBenchmarkComparability COMPARABLE =
      new GpuBenchmarkComparability("comparable");
  public static final GpuBenchmarkComparability SETTINGS_CHANGED =
      new GpuBenchmarkComparability("settings_changed");
  public static final GpuBenchmarkComparability SOURCE_CHANGED =
      new GpuBenchmarkComparability("source_changed");

  GpuBenchmarkComparability(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkComparabilitySerializer
      extends StdSerializer<GpuBenchmarkComparability> {
    public GpuBenchmarkComparabilitySerializer(Class<GpuBenchmarkComparability> t) {
      super(t);
    }

    public GpuBenchmarkComparabilitySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkComparability value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkComparability fromValue(String value) {
    return new GpuBenchmarkComparability(value);
  }
}
