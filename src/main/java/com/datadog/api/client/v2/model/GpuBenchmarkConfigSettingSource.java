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
 * Where a setting was read: the deployment's manifest, its metrics, or its endpoint; or, for a
 * configuration the client declared, <code>declared</code> or <code>baseten_api</code> (read from
 * the Baseten API).
 */
@JsonSerialize(
    using = GpuBenchmarkConfigSettingSource.GpuBenchmarkConfigSettingSourceSerializer.class)
public class GpuBenchmarkConfigSettingSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("manifest", "metrics", "endpoint", "declared", "baseten_api"));

  public static final GpuBenchmarkConfigSettingSource MANIFEST =
      new GpuBenchmarkConfigSettingSource("manifest");
  public static final GpuBenchmarkConfigSettingSource METRICS =
      new GpuBenchmarkConfigSettingSource("metrics");
  public static final GpuBenchmarkConfigSettingSource ENDPOINT =
      new GpuBenchmarkConfigSettingSource("endpoint");
  public static final GpuBenchmarkConfigSettingSource DECLARED =
      new GpuBenchmarkConfigSettingSource("declared");
  public static final GpuBenchmarkConfigSettingSource BASETEN_API =
      new GpuBenchmarkConfigSettingSource("baseten_api");

  GpuBenchmarkConfigSettingSource(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkConfigSettingSourceSerializer
      extends StdSerializer<GpuBenchmarkConfigSettingSource> {
    public GpuBenchmarkConfigSettingSourceSerializer(Class<GpuBenchmarkConfigSettingSource> t) {
      super(t);
    }

    public GpuBenchmarkConfigSettingSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkConfigSettingSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkConfigSettingSource fromValue(String value) {
    return new GpuBenchmarkConfigSettingSource(value);
  }
}
