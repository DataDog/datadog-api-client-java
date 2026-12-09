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

/** Resource type for a Bits Security Analyst situational knowledge version. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeVersionType
            .SecurityAgentSituationalKnowledgeVersionTypeSerializer.class)
public class SecurityAgentSituationalKnowledgeVersionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("situational_knowledge_version"));

  public static final SecurityAgentSituationalKnowledgeVersionType SITUATIONAL_KNOWLEDGE_VERSION =
      new SecurityAgentSituationalKnowledgeVersionType("situational_knowledge_version");

  SecurityAgentSituationalKnowledgeVersionType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeVersionTypeSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeVersionType> {
    public SecurityAgentSituationalKnowledgeVersionTypeSerializer(
        Class<SecurityAgentSituationalKnowledgeVersionType> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeVersionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeVersionType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeVersionType fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeVersionType(value);
  }
}
