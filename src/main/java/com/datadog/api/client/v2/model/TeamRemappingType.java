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

/** Team remapping resource type. */
@JsonSerialize(using = TeamRemappingType.TeamRemappingTypeSerializer.class)
public class TeamRemappingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("team_remapping"));

  public static final TeamRemappingType TEAM_REMAPPING = new TeamRemappingType("team_remapping");

  TeamRemappingType(String value) {
    super(value, allowedValues);
  }

  public static class TeamRemappingTypeSerializer extends StdSerializer<TeamRemappingType> {
    public TeamRemappingTypeSerializer(Class<TeamRemappingType> t) {
      super(t);
    }

    public TeamRemappingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(TeamRemappingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TeamRemappingType fromValue(String value) {
    return new TeamRemappingType(value);
  }
}
