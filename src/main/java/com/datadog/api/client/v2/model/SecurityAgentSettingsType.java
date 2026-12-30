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

/** Type of the Bits Security Analyst settings resource. */
@JsonSerialize(using = SecurityAgentSettingsType.SecurityAgentSettingsTypeSerializer.class)
public class SecurityAgentSettingsType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("settings"));

  public static final SecurityAgentSettingsType SETTINGS =
      new SecurityAgentSettingsType("settings");

  SecurityAgentSettingsType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentSettingsTypeSerializer
      extends StdSerializer<SecurityAgentSettingsType> {
    public SecurityAgentSettingsTypeSerializer(Class<SecurityAgentSettingsType> t) {
      super(t);
    }

    public SecurityAgentSettingsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentSettingsType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentSettingsType fromValue(String value) {
    return new SecurityAgentSettingsType(value);
  }
}
