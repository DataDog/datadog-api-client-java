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

/** The mode required to write a legacy incident todo. */
@JsonSerialize(
    using = IncidentTodoExpectedFollowUpMode.IncidentTodoExpectedFollowUpModeSerializer.class)
public class IncidentTodoExpectedFollowUpMode extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("legacy"));

  public static final IncidentTodoExpectedFollowUpMode LEGACY =
      new IncidentTodoExpectedFollowUpMode("legacy");

  IncidentTodoExpectedFollowUpMode(String value) {
    super(value, allowedValues);
  }

  public static class IncidentTodoExpectedFollowUpModeSerializer
      extends StdSerializer<IncidentTodoExpectedFollowUpMode> {
    public IncidentTodoExpectedFollowUpModeSerializer(Class<IncidentTodoExpectedFollowUpMode> t) {
      super(t);
    }

    public IncidentTodoExpectedFollowUpModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentTodoExpectedFollowUpMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentTodoExpectedFollowUpMode fromValue(String value) {
    return new IncidentTodoExpectedFollowUpMode(value);
  }
}
