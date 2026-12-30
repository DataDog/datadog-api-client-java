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
 * The follow-up mode for the incident's organization. <code>legacy</code> means the organization
 * uses incident todos. <code>external</code> means it uses follow-up drafts and linked work items.
 */
@JsonSerialize(using = IncidentFollowUpMode.IncidentFollowUpModeSerializer.class)
public class IncidentFollowUpMode extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("legacy", "external"));

  public static final IncidentFollowUpMode LEGACY = new IncidentFollowUpMode("legacy");
  public static final IncidentFollowUpMode EXTERNAL = new IncidentFollowUpMode("external");

  IncidentFollowUpMode(String value) {
    super(value, allowedValues);
  }

  public static class IncidentFollowUpModeSerializer extends StdSerializer<IncidentFollowUpMode> {
    public IncidentFollowUpModeSerializer(Class<IncidentFollowUpMode> t) {
      super(t);
    }

    public IncidentFollowUpModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentFollowUpMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentFollowUpMode fromValue(String value) {
    return new IncidentFollowUpMode(value);
  }
}
