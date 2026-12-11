/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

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

/** Resource type for cross-queue annotated interactions lookup. */
@JsonSerialize(
    using =
        LLMObsAnnotatedInteractionsByTraceType.LLMObsAnnotatedInteractionsByTraceTypeSerializer
            .class)
public class LLMObsAnnotatedInteractionsByTraceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("annotated_interactions_by_trace"));

  public static final LLMObsAnnotatedInteractionsByTraceType ANNOTATED_INTERACTIONS_BY_TRACE =
      new LLMObsAnnotatedInteractionsByTraceType("annotated_interactions_by_trace");

  LLMObsAnnotatedInteractionsByTraceType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsAnnotatedInteractionsByTraceTypeSerializer
      extends StdSerializer<LLMObsAnnotatedInteractionsByTraceType> {
    public LLMObsAnnotatedInteractionsByTraceTypeSerializer(
        Class<LLMObsAnnotatedInteractionsByTraceType> t) {
      super(t);
    }

    public LLMObsAnnotatedInteractionsByTraceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsAnnotatedInteractionsByTraceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsAnnotatedInteractionsByTraceType fromValue(String value) {
    return new LLMObsAnnotatedInteractionsByTraceType(value);
  }
}
