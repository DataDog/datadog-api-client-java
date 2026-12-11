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

/** Resource type for an Agent Observability spans search request. */
@JsonSerialize(using = LLMObsSearchSpansRequestType.LLMObsSearchSpansRequestTypeSerializer.class)
public class LLMObsSearchSpansRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("spans"));

  public static final LLMObsSearchSpansRequestType SPANS =
      new LLMObsSearchSpansRequestType("spans");

  LLMObsSearchSpansRequestType(String value) {
    super(value, allowedValues);
  }

  public static class LLMObsSearchSpansRequestTypeSerializer
      extends StdSerializer<LLMObsSearchSpansRequestType> {
    public LLMObsSearchSpansRequestTypeSerializer(Class<LLMObsSearchSpansRequestType> t) {
      super(t);
    }

    public LLMObsSearchSpansRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LLMObsSearchSpansRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LLMObsSearchSpansRequestType fromValue(String value) {
    return new LLMObsSearchSpansRequestType(value);
  }
}
