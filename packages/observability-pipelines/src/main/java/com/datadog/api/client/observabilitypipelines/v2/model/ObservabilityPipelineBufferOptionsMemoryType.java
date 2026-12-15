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

/** The type of the buffer that will be configured, a memory buffer. */
@JsonSerialize(
    using =
        ObservabilityPipelineBufferOptionsMemoryType
            .ObservabilityPipelineBufferOptionsMemoryTypeSerializer.class)
public class ObservabilityPipelineBufferOptionsMemoryType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("memory"));

  public static final ObservabilityPipelineBufferOptionsMemoryType MEMORY =
      new ObservabilityPipelineBufferOptionsMemoryType("memory");

  ObservabilityPipelineBufferOptionsMemoryType(String value) {
    super(value, allowedValues);
  }

  public static class ObservabilityPipelineBufferOptionsMemoryTypeSerializer
      extends StdSerializer<ObservabilityPipelineBufferOptionsMemoryType> {
    public ObservabilityPipelineBufferOptionsMemoryTypeSerializer(
        Class<ObservabilityPipelineBufferOptionsMemoryType> t) {
      super(t);
    }

    public ObservabilityPipelineBufferOptionsMemoryTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ObservabilityPipelineBufferOptionsMemoryType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ObservabilityPipelineBufferOptionsMemoryType fromValue(String value) {
    return new ObservabilityPipelineBufferOptionsMemoryType(value);
  }
}
