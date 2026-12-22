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

/** The strategy type. Only <code>user_defined</code> is accepted. */
@JsonSerialize(
    using =
        SignalGroupingUserDefinedStrategyType.SignalGroupingUserDefinedStrategyTypeSerializer.class)
public class SignalGroupingUserDefinedStrategyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("user_defined"));

  public static final SignalGroupingUserDefinedStrategyType USER_DEFINED =
      new SignalGroupingUserDefinedStrategyType("user_defined");

  SignalGroupingUserDefinedStrategyType(String value) {
    super(value, allowedValues);
  }

  public static class SignalGroupingUserDefinedStrategyTypeSerializer
      extends StdSerializer<SignalGroupingUserDefinedStrategyType> {
    public SignalGroupingUserDefinedStrategyTypeSerializer(
        Class<SignalGroupingUserDefinedStrategyType> t) {
      super(t);
    }

    public SignalGroupingUserDefinedStrategyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SignalGroupingUserDefinedStrategyType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SignalGroupingUserDefinedStrategyType fromValue(String value) {
    return new SignalGroupingUserDefinedStrategyType(value);
  }
}
