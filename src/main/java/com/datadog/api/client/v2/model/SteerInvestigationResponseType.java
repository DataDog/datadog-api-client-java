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

/** The resource type for steer investigation responses. */
@JsonSerialize(
    using = SteerInvestigationResponseType.SteerInvestigationResponseTypeSerializer.class)
public class SteerInvestigationResponseType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("steer_investigation"));

  public static final SteerInvestigationResponseType STEER_INVESTIGATION =
      new SteerInvestigationResponseType("steer_investigation");

  SteerInvestigationResponseType(String value) {
    super(value, allowedValues);
  }

  public static class SteerInvestigationResponseTypeSerializer
      extends StdSerializer<SteerInvestigationResponseType> {
    public SteerInvestigationResponseTypeSerializer(Class<SteerInvestigationResponseType> t) {
      super(t);
    }

    public SteerInvestigationResponseTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SteerInvestigationResponseType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SteerInvestigationResponseType fromValue(String value) {
    return new SteerInvestigationResponseType(value);
  }
}
