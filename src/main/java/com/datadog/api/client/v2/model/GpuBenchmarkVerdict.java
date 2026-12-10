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
 * A run against the run it is compared with: a <code>regression</code> if a headline number got
 * significantly worse, an <code>improvement</code> if at least one got better and none worse,
 * <code>neutral</code> if all are within noise, <code>not_comparable</code> if a run has no results
 * or the settings differ.
 */
@JsonSerialize(using = GpuBenchmarkVerdict.GpuBenchmarkVerdictSerializer.class)
public class GpuBenchmarkVerdict extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("improvement", "regression", "neutral", "not_comparable"));

  public static final GpuBenchmarkVerdict IMPROVEMENT = new GpuBenchmarkVerdict("improvement");
  public static final GpuBenchmarkVerdict REGRESSION = new GpuBenchmarkVerdict("regression");
  public static final GpuBenchmarkVerdict NEUTRAL = new GpuBenchmarkVerdict("neutral");
  public static final GpuBenchmarkVerdict NOT_COMPARABLE =
      new GpuBenchmarkVerdict("not_comparable");

  GpuBenchmarkVerdict(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkVerdictSerializer extends StdSerializer<GpuBenchmarkVerdict> {
    public GpuBenchmarkVerdictSerializer(Class<GpuBenchmarkVerdict> t) {
      super(t);
    }

    public GpuBenchmarkVerdictSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkVerdict value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkVerdict fromValue(String value) {
    return new GpuBenchmarkVerdict(value);
  }
}
