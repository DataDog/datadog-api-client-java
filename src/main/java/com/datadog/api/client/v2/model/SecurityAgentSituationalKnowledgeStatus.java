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
 * The status of an entry. Bits Security Analyst reads <code>enabled</code> entries only. <code>
 * pending_approval</code> marks an entry Bits Security Analyst suggested, which waits for review.
 * <code>deleted</code> is only returned by the delete endpoint.
 */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeStatus.SecurityAgentSituationalKnowledgeStatusSerializer
            .class)
public class SecurityAgentSituationalKnowledgeStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("pending_approval", "enabled", "disabled", "deleted"));

  public static final SecurityAgentSituationalKnowledgeStatus PENDING_APPROVAL =
      new SecurityAgentSituationalKnowledgeStatus("pending_approval");
  public static final SecurityAgentSituationalKnowledgeStatus ENABLED =
      new SecurityAgentSituationalKnowledgeStatus("enabled");
  public static final SecurityAgentSituationalKnowledgeStatus DISABLED =
      new SecurityAgentSituationalKnowledgeStatus("disabled");
  public static final SecurityAgentSituationalKnowledgeStatus DELETED =
      new SecurityAgentSituationalKnowledgeStatus("deleted");

  SecurityAgentSituationalKnowledgeStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeStatusSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeStatus> {
    public SecurityAgentSituationalKnowledgeStatusSerializer(
        Class<SecurityAgentSituationalKnowledgeStatus> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeStatus fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeStatus(value);
  }
}
