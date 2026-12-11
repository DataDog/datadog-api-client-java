/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.teams.v2.model;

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

/**
 * The scope of the selection. When set to <code>subtree</code>, synchronization includes the
 * referenced team or organization and everything nested under it.
 */
@JsonSerialize(using = TeamSyncSelectionStateScope.TeamSyncSelectionStateScopeSerializer.class)
public class TeamSyncSelectionStateScope extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("subtree"));

  public static final TeamSyncSelectionStateScope SUBTREE =
      new TeamSyncSelectionStateScope("subtree");

  TeamSyncSelectionStateScope(String value) {
    super(value, allowedValues);
  }

  public static class TeamSyncSelectionStateScopeSerializer
      extends StdSerializer<TeamSyncSelectionStateScope> {
    public TeamSyncSelectionStateScopeSerializer(Class<TeamSyncSelectionStateScope> t) {
      super(t);
    }

    public TeamSyncSelectionStateScopeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TeamSyncSelectionStateScope value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TeamSyncSelectionStateScope fromValue(String value) {
    return new TeamSyncSelectionStateScope(value);
  }
}
