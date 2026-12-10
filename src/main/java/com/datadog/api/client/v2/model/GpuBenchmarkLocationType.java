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
 * Where runs execute: <code>datadog</code> sends traffic from Datadog's infrastructure to a public
 * endpoint; <code>cluster</code> runs a Kubernetes Job in your cluster, through the Private Action
 * Runner of its Cluster Agent.
 */
@JsonSerialize(using = GpuBenchmarkLocationType.GpuBenchmarkLocationTypeSerializer.class)
public class GpuBenchmarkLocationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("datadog", "cluster"));

  public static final GpuBenchmarkLocationType DATADOG = new GpuBenchmarkLocationType("datadog");
  public static final GpuBenchmarkLocationType CLUSTER = new GpuBenchmarkLocationType("cluster");

  GpuBenchmarkLocationType(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkLocationTypeSerializer
      extends StdSerializer<GpuBenchmarkLocationType> {
    public GpuBenchmarkLocationTypeSerializer(Class<GpuBenchmarkLocationType> t) {
      super(t);
    }

    public GpuBenchmarkLocationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkLocationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkLocationType fromValue(String value) {
    return new GpuBenchmarkLocationType(value);
  }
}
