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
 * The status of a saved procedure. Bits Security Analyst follows <code>enabled</code> procedures
 * only.
 */
@JsonSerialize(
    using =
        SecurityAgentProceduralKnowledgeEntryStatus
            .SecurityAgentProceduralKnowledgeEntryStatusSerializer.class)
public class SecurityAgentProceduralKnowledgeEntryStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("enabled", "disabled", "deleted"));

  public static final SecurityAgentProceduralKnowledgeEntryStatus ENABLED =
      new SecurityAgentProceduralKnowledgeEntryStatus("enabled");
  public static final SecurityAgentProceduralKnowledgeEntryStatus DISABLED =
      new SecurityAgentProceduralKnowledgeEntryStatus("disabled");
  public static final SecurityAgentProceduralKnowledgeEntryStatus DELETED =
      new SecurityAgentProceduralKnowledgeEntryStatus("deleted");

  SecurityAgentProceduralKnowledgeEntryStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentProceduralKnowledgeEntryStatusSerializer
      extends StdSerializer<SecurityAgentProceduralKnowledgeEntryStatus> {
    public SecurityAgentProceduralKnowledgeEntryStatusSerializer(
        Class<SecurityAgentProceduralKnowledgeEntryStatus> t) {
      super(t);
    }

    public SecurityAgentProceduralKnowledgeEntryStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentProceduralKnowledgeEntryStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentProceduralKnowledgeEntryStatus fromValue(String value) {
    return new SecurityAgentProceduralKnowledgeEntryStatus(value);
  }
}
