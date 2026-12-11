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

/** Type of date remapper. */
@JsonSerialize(using = EventPipelineDateRemapperType.EventPipelineDateRemapperTypeSerializer.class)
public class EventPipelineDateRemapperType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("date-remapper"));

  public static final EventPipelineDateRemapperType DATE_REMAPPER =
      new EventPipelineDateRemapperType("date-remapper");

  EventPipelineDateRemapperType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineDateRemapperTypeSerializer
      extends StdSerializer<EventPipelineDateRemapperType> {
    public EventPipelineDateRemapperTypeSerializer(Class<EventPipelineDateRemapperType> t) {
      super(t);
    }

    public EventPipelineDateRemapperTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineDateRemapperType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineDateRemapperType fromValue(String value) {
    return new EventPipelineDateRemapperType(value);
  }
}
