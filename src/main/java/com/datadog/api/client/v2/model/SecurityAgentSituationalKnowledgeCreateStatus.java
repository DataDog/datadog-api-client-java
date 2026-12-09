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
 * Initial status of a new situational knowledge entry, <code>enabled</code> (active during
 * investigations) or <code>disabled</code> (paused).
 */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeCreateStatus
            .SecurityAgentSituationalKnowledgeCreateStatusSerializer.class)
public class SecurityAgentSituationalKnowledgeCreateStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("enabled", "disabled"));

  public static final SecurityAgentSituationalKnowledgeCreateStatus ENABLED =
      new SecurityAgentSituationalKnowledgeCreateStatus("enabled");
  public static final SecurityAgentSituationalKnowledgeCreateStatus DISABLED =
      new SecurityAgentSituationalKnowledgeCreateStatus("disabled");

  SecurityAgentSituationalKnowledgeCreateStatus(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeCreateStatusSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeCreateStatus> {
    public SecurityAgentSituationalKnowledgeCreateStatusSerializer(
        Class<SecurityAgentSituationalKnowledgeCreateStatus> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeCreateStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeCreateStatus value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeCreateStatus fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeCreateStatus(value);
  }
}
