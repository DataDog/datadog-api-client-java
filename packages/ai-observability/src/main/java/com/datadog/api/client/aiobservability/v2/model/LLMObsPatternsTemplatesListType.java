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

/** Resource type of a list of Agent Observability patterns templates. */
@JsonSerialize(
    using = LLMObsPatternsTemplatesListType.LLMObsPatternsTemplatesListTypeSerializer.class)
public class LLMObsPatternsTemplatesListType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("list_topic_discovery_templates_response"));

  public static final LLMObsPatternsTemplatesListType LIST_TOPIC_DISCOVERY_TEMPLATES_RESPONSE =
      new LLMObsPatternsTemplatesListType("list_topic_discovery_templates_response");

  LLMObsPatternsTemplatesListType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsPatternsTemplatesListTypeSerializer
      extends StdSerializer<LLMObsPatternsTemplatesListType> {
    public LLMObsPatternsTemplatesListTypeSerializer(Class<LLMObsPatternsTemplatesListType> t) {
      super(t);
    }

    public LLMObsPatternsTemplatesListTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsPatternsTemplatesListType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsPatternsTemplatesListType fromValue(String value) {
    return new LLMObsPatternsTemplatesListType(value);
  }
}
