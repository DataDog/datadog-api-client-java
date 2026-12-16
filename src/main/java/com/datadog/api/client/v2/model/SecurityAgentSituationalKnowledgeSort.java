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

/** A sort field, prefixed with <code>-</code> for descending. */
@JsonSerialize(
    using =
        SecurityAgentSituationalKnowledgeSort.SecurityAgentSituationalKnowledgeSortSerializer.class)
public class SecurityAgentSituationalKnowledgeSort extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "modified_at",
              "-modified_at",
              "expiration_time",
              "-expiration_time",
              "status",
              "-status",
              "author_uuid",
              "-author_uuid",
              "title",
              "-title"));

  public static final SecurityAgentSituationalKnowledgeSort MODIFIED_AT_ASCENDING =
      new SecurityAgentSituationalKnowledgeSort("modified_at");
  public static final SecurityAgentSituationalKnowledgeSort MODIFIED_AT_DESCENDING =
      new SecurityAgentSituationalKnowledgeSort("-modified_at");
  public static final SecurityAgentSituationalKnowledgeSort EXPIRATION_TIME_ASCENDING =
      new SecurityAgentSituationalKnowledgeSort("expiration_time");
  public static final SecurityAgentSituationalKnowledgeSort EXPIRATION_TIME_DESCENDING =
      new SecurityAgentSituationalKnowledgeSort("-expiration_time");
  public static final SecurityAgentSituationalKnowledgeSort STATUS_ASCENDING =
      new SecurityAgentSituationalKnowledgeSort("status");
  public static final SecurityAgentSituationalKnowledgeSort STATUS_DESCENDING =
      new SecurityAgentSituationalKnowledgeSort("-status");
  public static final SecurityAgentSituationalKnowledgeSort AUTHOR_UUID_ASCENDING =
      new SecurityAgentSituationalKnowledgeSort("author_uuid");
  public static final SecurityAgentSituationalKnowledgeSort AUTHOR_UUID_DESCENDING =
      new SecurityAgentSituationalKnowledgeSort("-author_uuid");
  public static final SecurityAgentSituationalKnowledgeSort TITLE_ASCENDING =
      new SecurityAgentSituationalKnowledgeSort("title");
  public static final SecurityAgentSituationalKnowledgeSort TITLE_DESCENDING =
      new SecurityAgentSituationalKnowledgeSort("-title");

  SecurityAgentSituationalKnowledgeSort(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSituationalKnowledgeSortSerializer
      extends StdSerializer<SecurityAgentSituationalKnowledgeSort> {
    public SecurityAgentSituationalKnowledgeSortSerializer(
        Class<SecurityAgentSituationalKnowledgeSort> t) {
      super(t);
    }

    public SecurityAgentSituationalKnowledgeSortSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSituationalKnowledgeSort value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSituationalKnowledgeSort fromValue(String value) {
    return new SecurityAgentSituationalKnowledgeSort(value);
  }
}
