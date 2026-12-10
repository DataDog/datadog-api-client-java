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

/** Role of a group of workers of the deployment. */
@JsonSerialize(using = GpuBenchmarkConfigGroupRole.GpuBenchmarkConfigGroupRoleSerializer.class)
public class GpuBenchmarkConfigGroupRole extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("aggregated", "prefill", "decode", "frontend"));

  public static final GpuBenchmarkConfigGroupRole AGGREGATED =
      new GpuBenchmarkConfigGroupRole("aggregated");
  public static final GpuBenchmarkConfigGroupRole PREFILL =
      new GpuBenchmarkConfigGroupRole("prefill");
  public static final GpuBenchmarkConfigGroupRole DECODE =
      new GpuBenchmarkConfigGroupRole("decode");
  public static final GpuBenchmarkConfigGroupRole FRONTEND =
      new GpuBenchmarkConfigGroupRole("frontend");

  GpuBenchmarkConfigGroupRole(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkConfigGroupRoleSerializer
      extends StdSerializer<GpuBenchmarkConfigGroupRole> {
    public GpuBenchmarkConfigGroupRoleSerializer(Class<GpuBenchmarkConfigGroupRole> t) {
      super(t);
    }

    public GpuBenchmarkConfigGroupRoleSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkConfigGroupRole value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkConfigGroupRole fromValue(String value) {
    return new GpuBenchmarkConfigGroupRole(value);
  }
}
