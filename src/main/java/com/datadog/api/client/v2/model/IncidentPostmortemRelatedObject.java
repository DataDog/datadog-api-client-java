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

/** A related resource that can be included with an incident postmortem. */
@JsonSerialize(
    using = IncidentPostmortemRelatedObject.IncidentPostmortemRelatedObjectSerializer.class)
public class IncidentPostmortemRelatedObject extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "incident",
              "last_modified_by_user",
              "postmortem_owner_user",
              "postmortem_owner_responder"));

  public static final IncidentPostmortemRelatedObject INCIDENT =
      new IncidentPostmortemRelatedObject("incident");
  public static final IncidentPostmortemRelatedObject LAST_MODIFIED_BY_USER =
      new IncidentPostmortemRelatedObject("last_modified_by_user");
  public static final IncidentPostmortemRelatedObject POSTMORTEM_OWNER_USER =
      new IncidentPostmortemRelatedObject("postmortem_owner_user");
  public static final IncidentPostmortemRelatedObject POSTMORTEM_OWNER_RESPONDER =
      new IncidentPostmortemRelatedObject("postmortem_owner_responder");

  IncidentPostmortemRelatedObject(String value) {
    super(value, allowedValues);
  }

  public static class IncidentPostmortemRelatedObjectSerializer
      extends StdSerializer<IncidentPostmortemRelatedObject> {
    public IncidentPostmortemRelatedObjectSerializer(Class<IncidentPostmortemRelatedObject> t) {
      super(t);
    }

    public IncidentPostmortemRelatedObjectSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentPostmortemRelatedObject value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentPostmortemRelatedObject fromValue(String value) {
    return new IncidentPostmortemRelatedObject(value);
  }
}
