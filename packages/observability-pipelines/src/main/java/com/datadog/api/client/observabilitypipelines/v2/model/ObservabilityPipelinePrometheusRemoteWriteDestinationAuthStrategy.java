/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.observabilitypipelines.v2.model;

import com.datadog.api.client.core.ModelEnum;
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

/** The authentication strategy to use for outgoing Prometheus Remote Write requests. */
@JsonSerialize(
    using =
        ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy
            .ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategySerializer.class)
public class ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy
    extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("none", "basic", "bearer"));

  public static final ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy NONE =
      new ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy("none");
  public static final ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy BASIC =
      new ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy("basic");
  public static final ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy BEARER =
      new ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy("bearer");

  ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategySerializer
      extends StdSerializer<ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy> {
    public ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategySerializer(
        Class<ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy> t) {
      super(t);
    }

    public ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy fromValue(
      String value) {
    return new ObservabilityPipelinePrometheusRemoteWriteDestinationAuthStrategy(value);
  }
}
