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

/** Type of attribute remapper. */
@JsonSerialize(
    using = EventPipelineAttributeRemapperType.EventPipelineAttributeRemapperTypeSerializer.class)
public class EventPipelineAttributeRemapperType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("attribute-remapper"));

  public static final EventPipelineAttributeRemapperType ATTRIBUTE_REMAPPER =
      new EventPipelineAttributeRemapperType("attribute-remapper");

  EventPipelineAttributeRemapperType(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineAttributeRemapperTypeSerializer
      extends StdSerializer<EventPipelineAttributeRemapperType> {
    public EventPipelineAttributeRemapperTypeSerializer(
        Class<EventPipelineAttributeRemapperType> t) {
      super(t);
    }

    public EventPipelineAttributeRemapperTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineAttributeRemapperType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineAttributeRemapperType fromValue(String value) {
    return new EventPipelineAttributeRemapperType(value);
  }
}
