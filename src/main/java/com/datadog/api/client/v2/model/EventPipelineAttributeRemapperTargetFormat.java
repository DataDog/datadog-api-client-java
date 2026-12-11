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

/**
 * If the <code>target_type</code> of the remapper is <code>attribute</code>, try to cast the value
 * to a new specific type. If the cast is not possible, the original type is kept. <code>string
 * </code>, <code>integer</code>, or <code>double</code> are the possible types. If the <code>
 * target_type</code> is <code>tag</code>, this parameter may not be specified.
 */
@JsonSerialize(
    using =
        EventPipelineAttributeRemapperTargetFormat
            .EventPipelineAttributeRemapperTargetFormatSerializer.class)
public class EventPipelineAttributeRemapperTargetFormat extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("auto", "string", "integer", "double"));

  public static final EventPipelineAttributeRemapperTargetFormat AUTO =
      new EventPipelineAttributeRemapperTargetFormat("auto");
  public static final EventPipelineAttributeRemapperTargetFormat STRING =
      new EventPipelineAttributeRemapperTargetFormat("string");
  public static final EventPipelineAttributeRemapperTargetFormat INTEGER =
      new EventPipelineAttributeRemapperTargetFormat("integer");
  public static final EventPipelineAttributeRemapperTargetFormat DOUBLE =
      new EventPipelineAttributeRemapperTargetFormat("double");

  EventPipelineAttributeRemapperTargetFormat(String value) {
    super(value, allowedValues);
  }

  public static class EventPipelineAttributeRemapperTargetFormatSerializer
      extends StdSerializer<EventPipelineAttributeRemapperTargetFormat> {
    public EventPipelineAttributeRemapperTargetFormatSerializer(
        Class<EventPipelineAttributeRemapperTargetFormat> t) {
      super(t);
    }

    public EventPipelineAttributeRemapperTargetFormatSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventPipelineAttributeRemapperTargetFormat value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventPipelineAttributeRemapperTargetFormat fromValue(String value) {
    return new EventPipelineAttributeRemapperTargetFormat(value);
  }
}
