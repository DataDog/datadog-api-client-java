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
 * Whether a delta is beyond noise: the Welch t-test (p &lt; 0.05) for means, a 2% band otherwise.
 */
@JsonSerialize(
    using = GpuBenchmarkMetricSignificance.GpuBenchmarkMetricSignificanceSerializer.class)
public class GpuBenchmarkMetricSignificance extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("significant", "within_noise"));

  public static final GpuBenchmarkMetricSignificance SIGNIFICANT =
      new GpuBenchmarkMetricSignificance("significant");
  public static final GpuBenchmarkMetricSignificance WITHIN_NOISE =
      new GpuBenchmarkMetricSignificance("within_noise");

  GpuBenchmarkMetricSignificance(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkMetricSignificanceSerializer
      extends StdSerializer<GpuBenchmarkMetricSignificance> {
    public GpuBenchmarkMetricSignificanceSerializer(Class<GpuBenchmarkMetricSignificance> t) {
      super(t);
    }

    public GpuBenchmarkMetricSignificanceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkMetricSignificance value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkMetricSignificance fromValue(String value) {
    return new GpuBenchmarkMetricSignificance(value);
  }
}
