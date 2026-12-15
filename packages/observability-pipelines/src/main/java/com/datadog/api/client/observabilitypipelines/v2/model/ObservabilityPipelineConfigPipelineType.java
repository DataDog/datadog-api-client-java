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

/** The type of data being ingested. Defaults to <code>logs</code> if not specified. */
@JsonSerialize(
    using =
        ObservabilityPipelineConfigPipelineType.ObservabilityPipelineConfigPipelineTypeSerializer
            .class)
public class ObservabilityPipelineConfigPipelineType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("logs", "metrics", "traces"));

  public static final ObservabilityPipelineConfigPipelineType LOGS =
      new ObservabilityPipelineConfigPipelineType("logs");
  public static final ObservabilityPipelineConfigPipelineType METRICS =
      new ObservabilityPipelineConfigPipelineType("metrics");
  public static final ObservabilityPipelineConfigPipelineType TRACES =
      new ObservabilityPipelineConfigPipelineType("traces");

  ObservabilityPipelineConfigPipelineType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineConfigPipelineTypeSerializer
      extends StdSerializer<ObservabilityPipelineConfigPipelineType> {
    public ObservabilityPipelineConfigPipelineTypeSerializer(
        Class<ObservabilityPipelineConfigPipelineType> t) {
      super(t);
    }

    public ObservabilityPipelineConfigPipelineTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineConfigPipelineType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineConfigPipelineType fromValue(String value) {
    return new ObservabilityPipelineConfigPipelineType(value);
  }
}
