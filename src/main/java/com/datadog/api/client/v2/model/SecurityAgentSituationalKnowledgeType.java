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

/** Type of the situational knowledge entry resource. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeType.SecurityAgentSituationalKnowledgeTypeSerializer.class)
public class SecurityAgentSituationalKnowledgeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-situational-knowledge"));

  public static final SecurityAgentSituationalKnowledgeType BITS_AI_ANALYST_SITUATIONAL_KNOWLEDGE =
      new SecurityAgentSituationalKnowledgeType("bits-ai-analyst-situational-knowledge");

  SecurityAgentSituationalKnowledgeType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeTypeSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeType> {
    public SecurityAgentSituationalKnowledgeTypeSerializer(
        Class<SecurityAgentSituationalKnowledgeType> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeType fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeType(value);
  }
}
