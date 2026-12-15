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

/** Identifies the resource type for individual user entities associated with on-call response. */
@JsonSerialize(
    using =
        TeamOnCallRespondersDataRelationshipsRespondersDataItemsType
            .TeamOnCallRespondersDataRelationshipsRespondersDataItemsTypeSerializer.class)
public class TeamOnCallRespondersDataRelationshipsRespondersDataItemsType
    extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("users"));

  public static final TeamOnCallRespondersDataRelationshipsRespondersDataItemsType USERS =
      new TeamOnCallRespondersDataRelationshipsRespondersDataItemsType("users");

  TeamOnCallRespondersDataRelationshipsRespondersDataItemsType(String value) {
    super(value, allowedValues);
  }

  public static class TeamOnCallRespondersDataRelationshipsRespondersDataItemsTypeSerializer
      extends StdSerializer<TeamOnCallRespondersDataRelationshipsRespondersDataItemsType> {
    public TeamOnCallRespondersDataRelationshipsRespondersDataItemsTypeSerializer(
        Class<TeamOnCallRespondersDataRelationshipsRespondersDataItemsType> t) {
      super(t);
    }

    public TeamOnCallRespondersDataRelationshipsRespondersDataItemsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TeamOnCallRespondersDataRelationshipsRespondersDataItemsType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TeamOnCallRespondersDataRelationshipsRespondersDataItemsType fromValue(
      String value) {
    return new TeamOnCallRespondersDataRelationshipsRespondersDataItemsType(value);
  }
}
