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

/** Resource type of an Agent Observability patterns topics response. */
@JsonSerialize(using = LLMObsPatternsTopicsType.LLMObsPatternsTopicsTypeSerializer.class)
public class LLMObsPatternsTopicsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("get_topics_response"));

  public static final LLMObsPatternsTopicsType GET_TOPICS_RESPONSE =
      new LLMObsPatternsTopicsType("get_topics_response");

  LLMObsPatternsTopicsType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsPatternsTopicsTypeSerializer
      extends StdSerializer<LLMObsPatternsTopicsType> {
    public LLMObsPatternsTopicsTypeSerializer(Class<LLMObsPatternsTopicsType> t) {
      super(t);
    }

    public LLMObsPatternsTopicsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsPatternsTopicsType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsPatternsTopicsType fromValue(String value) {
    return new LLMObsPatternsTopicsType(value);
  }
}
