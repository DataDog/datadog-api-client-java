/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** Request type discriminator. */
@JsonSerialize(
    using = UserJourneyFunnelRequestRequestType.UserJourneyFunnelRequestRequestTypeSerializer.class)
public class UserJourneyFunnelRequestRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("user_journey_funnel"));

  public static final UserJourneyFunnelRequestRequestType USER_JOURNEY_FUNNEL =
      new UserJourneyFunnelRequestRequestType("user_journey_funnel");

  UserJourneyFunnelRequestRequestType(String value) {
    super(value, allowedValues);
  }

  public static class UserJourneyFunnelRequestRequestTypeSerializer
      extends StdSerializer<UserJourneyFunnelRequestRequestType> {
    public UserJourneyFunnelRequestRequestTypeSerializer(
        Class<UserJourneyFunnelRequestRequestType> t) {
      super(t);
    }

    public UserJourneyFunnelRequestRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        UserJourneyFunnelRequestRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static UserJourneyFunnelRequestRequestType fromValue(String value) {
    return new UserJourneyFunnelRequestRequestType(value);
  }
}
