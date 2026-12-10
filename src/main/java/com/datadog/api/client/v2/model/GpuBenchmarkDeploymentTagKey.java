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

/** The tag that names a model deployment. */
@JsonSerialize(using = GpuBenchmarkDeploymentTagKey.GpuBenchmarkDeploymentTagKeySerializer.class)
public class GpuBenchmarkDeploymentTagKey extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("dynamo_graph_deployment", "app", "service"));

  public static final GpuBenchmarkDeploymentTagKey DYNAMO_GRAPH_DEPLOYMENT =
      new GpuBenchmarkDeploymentTagKey("dynamo_graph_deployment");
  public static final GpuBenchmarkDeploymentTagKey APP = new GpuBenchmarkDeploymentTagKey("app");
  public static final GpuBenchmarkDeploymentTagKey SERVICE =
      new GpuBenchmarkDeploymentTagKey("service");

  GpuBenchmarkDeploymentTagKey(String value) {
    super(value, allowedValues);
  }

  public static class GpuBenchmarkDeploymentTagKeySerializer
      extends StdSerializer<GpuBenchmarkDeploymentTagKey> {
    public GpuBenchmarkDeploymentTagKeySerializer(Class<GpuBenchmarkDeploymentTagKey> t) {
      super(t);
    }

    public GpuBenchmarkDeploymentTagKeySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GpuBenchmarkDeploymentTagKey value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GpuBenchmarkDeploymentTagKey fromValue(String value) {
    return new GpuBenchmarkDeploymentTagKey(value);
  }
}
