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

/** Type of arithmetic processor. */
@JsonSerialize(
    using =
        EventPipelineArithmeticProcessorType.EventPipelineArithmeticProcessorTypeSerializer.class)
public class EventPipelineArithmeticProcessorType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("arithmetic-processor"));

  public static final EventPipelineArithmeticProcessorType ARITHMETIC_PROCESSOR =
      new EventPipelineArithmeticProcessorType("arithmetic-processor");

  EventPipelineArithmeticProcessorType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineArithmeticProcessorTypeSerializer
      extends StdSerializer<EventPipelineArithmeticProcessorType> {
    public EventPipelineArithmeticProcessorTypeSerializer(
        Class<EventPipelineArithmeticProcessorType> t) {
      super(t);
    }

    public EventPipelineArithmeticProcessorTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineArithmeticProcessorType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineArithmeticProcessorType fromValue(String value) {
    return new EventPipelineArithmeticProcessorType(value);
  }
}
