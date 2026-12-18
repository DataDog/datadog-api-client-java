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

/** The page urgency the configuration policy applies to. */
@JsonSerialize(using = ConfigurationPolicyUrgency.ConfigurationPolicyUrgencySerializer.class)
public class ConfigurationPolicyUrgency extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("high", "low"));

  public static final ConfigurationPolicyUrgency HIGH = new ConfigurationPolicyUrgency("high");
  public static final ConfigurationPolicyUrgency LOW = new ConfigurationPolicyUrgency("low");

  ConfigurationPolicyUrgency(String value) {
    super(value, allowedValues);
  }

  public static class ConfigurationPolicyUrgencySerializer
      extends StdSerializer<ConfigurationPolicyUrgency> {
    public ConfigurationPolicyUrgencySerializer(Class<ConfigurationPolicyUrgency> t) {
      super(t);
    }

    public ConfigurationPolicyUrgencySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ConfigurationPolicyUrgency value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ConfigurationPolicyUrgency fromValue(String value) {
    return new ConfigurationPolicyUrgency(value);
  }
}
