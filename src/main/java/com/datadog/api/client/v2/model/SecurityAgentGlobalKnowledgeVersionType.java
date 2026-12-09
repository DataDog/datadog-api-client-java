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

/** Resource type for a Bits Security Analyst global knowledge version. */
@JsonSerialize(
    using =
        SecurityAgentGlobalKnowledgeVersionType.SecurityAgentGlobalKnowledgeVersionTypeSerializer
            .class)
public class SecurityAgentGlobalKnowledgeVersionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("global_knowledge_version"));

  public static final SecurityAgentGlobalKnowledgeVersionType GLOBAL_KNOWLEDGE_VERSION =
      new SecurityAgentGlobalKnowledgeVersionType("global_knowledge_version");

  SecurityAgentGlobalKnowledgeVersionType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentGlobalKnowledgeVersionTypeSerializer
      extends StdSerializer<SecurityAgentGlobalKnowledgeVersionType> {
    public SecurityAgentGlobalKnowledgeVersionTypeSerializer(
        Class<SecurityAgentGlobalKnowledgeVersionType> t) {
      super(t);
    }

    public SecurityAgentGlobalKnowledgeVersionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentGlobalKnowledgeVersionType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentGlobalKnowledgeVersionType fromValue(String value) {
    return new SecurityAgentGlobalKnowledgeVersionType(value);
  }
}
