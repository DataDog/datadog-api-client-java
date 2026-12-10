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

/** Type of the situational knowledge list resource. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeListType
            .SecurityAgentSituationalKnowledgeListTypeSerializer.class)
public class SecurityAgentSituationalKnowledgeListType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-situational-knowledge-list"));

  public static final SecurityAgentSituationalKnowledgeListType
      BITS_AI_ANALYST_SITUATIONAL_KNOWLEDGE_LIST =
          new SecurityAgentSituationalKnowledgeListType(
              "bits-ai-analyst-situational-knowledge-list");

  SecurityAgentSituationalKnowledgeListType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeListTypeSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeListType> {
    public SecurityAgentSituationalKnowledgeListTypeSerializer(
        Class<SecurityAgentSituationalKnowledgeListType> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeListTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeListType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeListType fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeListType(value);
  }
}
