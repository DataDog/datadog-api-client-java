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

/** Type of lookup processor. */
@JsonSerialize(
    using = EventPipelineLookupProcessorType.EventPipelineLookupProcessorTypeSerializer.class)
public class EventPipelineLookupProcessorType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("lookup-processor"));

  public static final EventPipelineLookupProcessorType LOOKUP_PROCESSOR =
      new EventPipelineLookupProcessorType("lookup-processor");

  EventPipelineLookupProcessorType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineLookupProcessorTypeSerializer
      extends StdSerializer<EventPipelineLookupProcessorType> {
    public EventPipelineLookupProcessorTypeSerializer(Class<EventPipelineLookupProcessorType> t) {
      super(t);
    }

    public EventPipelineLookupProcessorTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineLookupProcessorType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineLookupProcessorType fromValue(String value) {
    return new EventPipelineLookupProcessorType(value);
  }
}
