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
 * A status other than <code>deleted</code>. To save: a new entry must be <code>enabled</code> or
 * <code>disabled</code>, and <code>pending_approval</code> is only accepted when updating an entry
 * that is already pending.
 */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeNonDeletedStatus
            .SecurityAgentSituationalKnowledgeNonDeletedStatusSerializer.class)
public class SecurityAgentSituationalKnowledgeNonDeletedStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("pending_approval", "enabled", "disabled"));

  public static final SecurityAgentSituationalKnowledgeNonDeletedStatus PENDING_APPROVAL =
      new SecurityAgentSituationalKnowledgeNonDeletedStatus("pending_approval");
  public static final SecurityAgentSituationalKnowledgeNonDeletedStatus ENABLED =
      new SecurityAgentSituationalKnowledgeNonDeletedStatus("enabled");
  public static final SecurityAgentSituationalKnowledgeNonDeletedStatus DISABLED =
      new SecurityAgentSituationalKnowledgeNonDeletedStatus("disabled");

  SecurityAgentSituationalKnowledgeNonDeletedStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeNonDeletedStatusSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeNonDeletedStatus> {
    public SecurityAgentSituationalKnowledgeNonDeletedStatusSerializer(
        Class<SecurityAgentSituationalKnowledgeNonDeletedStatus> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeNonDeletedStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeNonDeletedStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeNonDeletedStatus fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeNonDeletedStatus(value);
  }
}
