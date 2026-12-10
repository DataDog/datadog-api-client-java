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

/** Type of the procedural knowledge list resource. */
@JsonSerialize(
    using =
        SecurityAgentProceduralKnowledgeListType.SecurityAgentProceduralKnowledgeListTypeSerializer
            .class)
public class SecurityAgentProceduralKnowledgeListType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-procedural-knowledge-list"));

  public static final SecurityAgentProceduralKnowledgeListType
      BITS_AI_ANALYST_PROCEDURAL_KNOWLEDGE_LIST =
          new SecurityAgentProceduralKnowledgeListType("bits-ai-analyst-procedural-knowledge-list");

  SecurityAgentProceduralKnowledgeListType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentProceduralKnowledgeListTypeSerializer
      extends StdSerializer<SecurityAgentProceduralKnowledgeListType> {
    public SecurityAgentProceduralKnowledgeListTypeSerializer(
        Class<SecurityAgentProceduralKnowledgeListType> t) {
      super(t);
    }

    public SecurityAgentProceduralKnowledgeListTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentProceduralKnowledgeListType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentProceduralKnowledgeListType fromValue(String value) {
    return new SecurityAgentProceduralKnowledgeListType(value);
  }
}
