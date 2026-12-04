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

/** Incident org settings resource type. */
@JsonSerialize(using = IncidentOrgSettingsType.IncidentOrgSettingsTypeSerializer.class)
public class IncidentOrgSettingsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("incident_org_settings"));

  public static final IncidentOrgSettingsType INCIDENT_ORG_SETTINGS =
      new IncidentOrgSettingsType("incident_org_settings");

  IncidentOrgSettingsType(String value) {
    super(value, allowedValues);
  }

  public static class IncidentOrgSettingsTypeSerializer
      extends StdSerializer<IncidentOrgSettingsType> {
    public IncidentOrgSettingsTypeSerializer(Class<IncidentOrgSettingsType> t) {
      super(t);
    }

    public IncidentOrgSettingsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentOrgSettingsType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentOrgSettingsType fromValue(String value) {
    return new IncidentOrgSettingsType(value);
  }
}
