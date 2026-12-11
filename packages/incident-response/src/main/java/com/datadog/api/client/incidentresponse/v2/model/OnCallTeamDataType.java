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

/** On-Call team resource type. */
@JsonSerialize(using = OnCallTeamDataType.OnCallTeamDataTypeSerializer.class)
public class OnCallTeamDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("teams"));

  public static final OnCallTeamDataType TEAMS = new OnCallTeamDataType("teams");

  OnCallTeamDataType(String value) {
    super(value, allowedValues);
  }

  public static class OnCallTeamDataTypeSerializer extends StdSerializer<OnCallTeamDataType> {
    public OnCallTeamDataTypeSerializer(Class<OnCallTeamDataType> t) {
      super(t);
    }

    public OnCallTeamDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(OnCallTeamDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OnCallTeamDataType fromValue(String value) {
    return new OnCallTeamDataType(value);
  }
}
