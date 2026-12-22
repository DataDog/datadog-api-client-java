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

/** Offset-limit pagination mode. */
@JsonSerialize(using = TeamRemappingsOffsetPageType.TeamRemappingsOffsetPageTypeSerializer.class)
public class TeamRemappingsOffsetPageType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("offset_limit"));

  public static final TeamRemappingsOffsetPageType OFFSET_LIMIT =
      new TeamRemappingsOffsetPageType("offset_limit");

  TeamRemappingsOffsetPageType(String value) {
    super(value, allowedValues);
  }

  public static class TeamRemappingsOffsetPageTypeSerializer
      extends StdSerializer<TeamRemappingsOffsetPageType> {
    public TeamRemappingsOffsetPageTypeSerializer(Class<TeamRemappingsOffsetPageType> t) {
      super(t);
    }

    public TeamRemappingsOffsetPageTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TeamRemappingsOffsetPageType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TeamRemappingsOffsetPageType fromValue(String value) {
    return new TeamRemappingsOffsetPageType(value);
  }
}
