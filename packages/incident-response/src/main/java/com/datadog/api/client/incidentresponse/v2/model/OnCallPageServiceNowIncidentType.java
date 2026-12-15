/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.incidentresponse.v2.model;

import com.datadog.api.client.core.ModelEnum;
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

/** ServiceNow incident resource type. */
@JsonSerialize(
    using = OnCallPageServiceNowIncidentType.OnCallPageServiceNowIncidentTypeSerializer.class)
public class OnCallPageServiceNowIncidentType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("service_now_incidents"));

  public static final OnCallPageServiceNowIncidentType SERVICE_NOW_INCIDENTS =
      new OnCallPageServiceNowIncidentType("service_now_incidents");

  OnCallPageServiceNowIncidentType(String value) {
    super(value, allowedValues);
  }

  public static class OnCallPageServiceNowIncidentTypeSerializer
      extends StdSerializer<OnCallPageServiceNowIncidentType> {
    public OnCallPageServiceNowIncidentTypeSerializer(Class<OnCallPageServiceNowIncidentType> t) {
      super(t);
    }

    public OnCallPageServiceNowIncidentTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OnCallPageServiceNowIncidentType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OnCallPageServiceNowIncidentType fromValue(String value) {
    return new OnCallPageServiceNowIncidentType(value);
  }
}
