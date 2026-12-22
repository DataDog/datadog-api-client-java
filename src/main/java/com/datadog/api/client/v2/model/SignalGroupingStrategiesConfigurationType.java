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

/** The signal grouping strategy configuration resource type. */
@JsonSerialize(
    using =
        SignalGroupingStrategiesConfigurationType
            .SignalGroupingStrategiesConfigurationTypeSerializer.class)
public class SignalGroupingStrategiesConfigurationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("signal_grouping_strategies_configuration"));

  public static final SignalGroupingStrategiesConfigurationType
      SIGNAL_GROUPING_STRATEGIES_CONFIGURATION =
          new SignalGroupingStrategiesConfigurationType("signal_grouping_strategies_configuration");

  SignalGroupingStrategiesConfigurationType(String value) {
    super(value, allowedValues);
  }

  public static class SignalGroupingStrategiesConfigurationTypeSerializer
      extends StdSerializer<SignalGroupingStrategiesConfigurationType> {
    public SignalGroupingStrategiesConfigurationTypeSerializer(
        Class<SignalGroupingStrategiesConfigurationType> t) {
      super(t);
    }

    public SignalGroupingStrategiesConfigurationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SignalGroupingStrategiesConfigurationType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SignalGroupingStrategiesConfigurationType fromValue(String value) {
    return new SignalGroupingStrategiesConfigurationType(value);
  }
}
