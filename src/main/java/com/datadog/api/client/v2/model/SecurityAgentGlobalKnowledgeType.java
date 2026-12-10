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

/** Type of the global knowledge resource. */
@JsonSerialize(
    using = SecurityAgentGlobalKnowledgeType.SecurityAgentGlobalKnowledgeTypeSerializer.class)
public class SecurityAgentGlobalKnowledgeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("bits-ai-analyst-global-knowledge"));

  public static final SecurityAgentGlobalKnowledgeType BITS_AI_ANALYST_GLOBAL_KNOWLEDGE =
      new SecurityAgentGlobalKnowledgeType("bits-ai-analyst-global-knowledge");

  SecurityAgentGlobalKnowledgeType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentGlobalKnowledgeTypeSerializer
      extends StdSerializer<SecurityAgentGlobalKnowledgeType> {
    public SecurityAgentGlobalKnowledgeTypeSerializer(Class<SecurityAgentGlobalKnowledgeType> t) {
      super(t);
    }

    public SecurityAgentGlobalKnowledgeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentGlobalKnowledgeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentGlobalKnowledgeType fromValue(String value) {
    return new SecurityAgentGlobalKnowledgeType(value);
  }
}
