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

/**
 * The status of a procedure. Bits Security Analyst follows <code>enabled</code> procedures only.
 * These operations only ever return <code>enabled</code> or <code>disabled</code>: entries awaiting
 * review in Datadog never appear in them.
 */
@JsonSerialize(
    using =
        SecurityAgentProceduralKnowledgeStatus.SecurityAgentProceduralKnowledgeStatusSerializer
            .class)
public class SecurityAgentProceduralKnowledgeStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("enabled", "disabled"));

  public static final SecurityAgentProceduralKnowledgeStatus ENABLED =
      new SecurityAgentProceduralKnowledgeStatus("enabled");
  public static final SecurityAgentProceduralKnowledgeStatus DISABLED =
      new SecurityAgentProceduralKnowledgeStatus("disabled");

  SecurityAgentProceduralKnowledgeStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentProceduralKnowledgeStatusSerializer
      extends StdSerializer<SecurityAgentProceduralKnowledgeStatus> {
    public SecurityAgentProceduralKnowledgeStatusSerializer(
        Class<SecurityAgentProceduralKnowledgeStatus> t) {
      super(t);
    }

    public SecurityAgentProceduralKnowledgeStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentProceduralKnowledgeStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentProceduralKnowledgeStatus fromValue(String value) {
    return new SecurityAgentProceduralKnowledgeStatus(value);
  }
}
