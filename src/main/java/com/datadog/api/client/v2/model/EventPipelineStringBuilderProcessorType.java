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

/** Type of string builder processor. */
@JsonSerialize(
    using =
        EventPipelineStringBuilderProcessorType.EventPipelineStringBuilderProcessorTypeSerializer
            .class)
public class EventPipelineStringBuilderProcessorType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("string-builder-processor"));

  public static final EventPipelineStringBuilderProcessorType STRING_BUILDER_PROCESSOR =
      new EventPipelineStringBuilderProcessorType("string-builder-processor");

  EventPipelineStringBuilderProcessorType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineStringBuilderProcessorTypeSerializer
      extends StdSerializer<EventPipelineStringBuilderProcessorType> {
    public EventPipelineStringBuilderProcessorTypeSerializer(
        Class<EventPipelineStringBuilderProcessorType> t) {
      super(t);
    }

    public EventPipelineStringBuilderProcessorTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineStringBuilderProcessorType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineStringBuilderProcessorType fromValue(String value) {
    return new EventPipelineStringBuilderProcessorType(value);
  }
}
