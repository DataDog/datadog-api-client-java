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

/** Indicates that the resource is of type <code>configuration_policies</code>. */
@JsonSerialize(using = ConfigurationPolicyType.ConfigurationPolicyTypeSerializer.class)
public class ConfigurationPolicyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("configuration_policies"));

  public static final ConfigurationPolicyType CONFIGURATION_POLICIES =
      new ConfigurationPolicyType("configuration_policies");

  ConfigurationPolicyType(String value) {
    super(value, allowedValues);
  }

  public static class ConfigurationPolicyTypeSerializer
      extends StdSerializer<ConfigurationPolicyType> {
    public ConfigurationPolicyTypeSerializer(Class<ConfigurationPolicyType> t) {
      super(t);
    }

    public ConfigurationPolicyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ConfigurationPolicyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ConfigurationPolicyType fromValue(String value) {
    return new ConfigurationPolicyType(value);
  }
}
