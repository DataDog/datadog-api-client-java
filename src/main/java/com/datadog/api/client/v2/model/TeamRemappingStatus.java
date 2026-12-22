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

/** Current lifecycle status of a team remapping. Internal pending remappings are never exposed. */
@JsonSerialize(using = TeamRemappingStatus.TeamRemappingStatusSerializer.class)
public class TeamRemappingStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "ended"));

  public static final TeamRemappingStatus ACTIVE = new TeamRemappingStatus("active");
  public static final TeamRemappingStatus ENDED = new TeamRemappingStatus("ended");

  TeamRemappingStatus(String value) {
    super(value, allowedValues);
  }

  public static class TeamRemappingStatusSerializer extends StdSerializer<TeamRemappingStatus> {
    public TeamRemappingStatusSerializer(Class<TeamRemappingStatus> t) {
      super(t);
    }

    public TeamRemappingStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TeamRemappingStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TeamRemappingStatus fromValue(String value) {
    return new TeamRemappingStatus(value);
  }
}
