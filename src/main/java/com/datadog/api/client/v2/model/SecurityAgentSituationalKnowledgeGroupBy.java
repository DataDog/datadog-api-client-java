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

/** A field to group entry counts by. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeGroupBy.SecurityAgentSituationalKnowledgeGroupBySerializer
            .class)
public class SecurityAgentSituationalKnowledgeGroupBy extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("status", "expired", "author_uuid"));

  public static final SecurityAgentSituationalKnowledgeGroupBy STATUS =
      new SecurityAgentSituationalKnowledgeGroupBy("status");
  public static final SecurityAgentSituationalKnowledgeGroupBy EXPIRED =
      new SecurityAgentSituationalKnowledgeGroupBy("expired");
  public static final SecurityAgentSituationalKnowledgeGroupBy AUTHOR_UUID =
      new SecurityAgentSituationalKnowledgeGroupBy("author_uuid");

  SecurityAgentSituationalKnowledgeGroupBy(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeGroupBySerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeGroupBy> {
    public SecurityAgentSituationalKnowledgeGroupBySerializer(
        Class<SecurityAgentSituationalKnowledgeGroupBy> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeGroupBySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeGroupBy value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeGroupBy fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeGroupBy(value);
  }
}
