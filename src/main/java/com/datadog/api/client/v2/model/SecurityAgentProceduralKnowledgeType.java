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

/** Type of the procedural knowledge entry resource. */
@JsonSerialize(
    using =
        SecurityAgentProceduralKnowledgeType.SecurityAgentProceduralKnowledgeTypeSerializer.class)
public class SecurityAgentProceduralKnowledgeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-procedural-knowledge"));

  public static final SecurityAgentProceduralKnowledgeType BITS_AI_ANALYST_PROCEDURAL_KNOWLEDGE =
      new SecurityAgentProceduralKnowledgeType("bits-ai-analyst-procedural-knowledge");

  SecurityAgentProceduralKnowledgeType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentProceduralKnowledgeTypeSerializer
      extends StdSerializer<SecurityAgentProceduralKnowledgeType> {
    public SecurityAgentProceduralKnowledgeTypeSerializer(
        Class<SecurityAgentProceduralKnowledgeType> t) {
      super(t);
    }

    public SecurityAgentProceduralKnowledgeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentProceduralKnowledgeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentProceduralKnowledgeType fromValue(String value) {
    return new SecurityAgentProceduralKnowledgeType(value);
  }
}
