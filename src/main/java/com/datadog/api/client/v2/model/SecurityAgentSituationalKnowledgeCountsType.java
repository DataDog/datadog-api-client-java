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

/** Type of the situational knowledge counts resource. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeCountsType
            .SecurityAgentSituationalKnowledgeCountsTypeSerializer.class)
public class SecurityAgentSituationalKnowledgeCountsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-situational-knowledge-counts"));

  public static final SecurityAgentSituationalKnowledgeCountsType
      BITS_AI_ANALYST_SITUATIONAL_KNOWLEDGE_COUNTS =
          new SecurityAgentSituationalKnowledgeCountsType(
              "bits-ai-analyst-situational-knowledge-counts");

  SecurityAgentSituationalKnowledgeCountsType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeCountsTypeSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeCountsType> {
    public SecurityAgentSituationalKnowledgeCountsTypeSerializer(
        Class<SecurityAgentSituationalKnowledgeCountsType> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeCountsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeCountsType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeCountsType fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeCountsType(value);
  }
}
