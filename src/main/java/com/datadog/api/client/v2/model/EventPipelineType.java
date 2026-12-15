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

/** The type of the resource. The value should always be <code>event_pipeline</code>. */
@JsonSerialize(using = EventPipelineType.EventPipelineTypeSerializer.class)
public class EventPipelineType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("event_pipeline"));

  public static final EventPipelineType EVENT_PIPELINE = new EventPipelineType("event_pipeline");

  EventPipelineType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineTypeSerializer extends StdSerializer<EventPipelineType> {
    public EventPipelineTypeSerializer(Class<EventPipelineType> t) {
      super(t);
    }

    public EventPipelineTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(EventPipelineType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineType fromValue(String value) {
    return new EventPipelineType(value);
  }
}
