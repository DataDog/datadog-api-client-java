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

/** Incident status resource type. */
@JsonSerialize(using = IncidentStatusType.IncidentStatusTypeSerializer.class)
public class IncidentStatusType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("incident_statuses"));

  public static final IncidentStatusType INCIDENT_STATUSES =
      new IncidentStatusType("incident_statuses");

  IncidentStatusType(String value) {
    super(value, allowedValues);
  }

  public static class IncidentStatusTypeSerializer extends StdSerializer<IncidentStatusType> {
    public IncidentStatusTypeSerializer(Class<IncidentStatusType> t) {
      super(t);
    }

    public IncidentStatusTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(IncidentStatusType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentStatusType fromValue(String value) {
    return new IncidentStatusType(value);
  }
}
