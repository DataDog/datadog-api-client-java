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

/** The source of a signal grouping strategy. */
@JsonSerialize(using = SignalGroupingStrategyType.SignalGroupingStrategyTypeSerializer.class)
public class SignalGroupingStrategyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("system_defined", "user_defined"));

  public static final SignalGroupingStrategyType SYSTEM_DEFINED =
      new SignalGroupingStrategyType("system_defined");
  public static final SignalGroupingStrategyType USER_DEFINED =
      new SignalGroupingStrategyType("user_defined");

  SignalGroupingStrategyType(String value) {
    super(value, allowedValues);
  }

  public static class SignalGroupingStrategyTypeSerializer
      extends StdSerializer<SignalGroupingStrategyType> {
    public SignalGroupingStrategyTypeSerializer(Class<SignalGroupingStrategyType> t) {
      super(t);
    }

    public SignalGroupingStrategyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SignalGroupingStrategyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SignalGroupingStrategyType fromValue(String value) {
    return new SignalGroupingStrategyType(value);
  }
}
