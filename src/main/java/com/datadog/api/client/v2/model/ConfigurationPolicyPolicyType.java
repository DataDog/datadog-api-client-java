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

/**
 * The kind of requirement the configuration policy enforces. <code>notification_profile</code>
 * checks responders' notification rules.
 */
@JsonSerialize(using = ConfigurationPolicyPolicyType.ConfigurationPolicyPolicyTypeSerializer.class)
public class ConfigurationPolicyPolicyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("notification_profile"));

  public static final ConfigurationPolicyPolicyType NOTIFICATION_PROFILE =
      new ConfigurationPolicyPolicyType("notification_profile");

  ConfigurationPolicyPolicyType(String value) {
    super(value, allowedValues);
  }

  public static class ConfigurationPolicyPolicyTypeSerializer
      extends StdSerializer<ConfigurationPolicyPolicyType> {
    public ConfigurationPolicyPolicyTypeSerializer(Class<ConfigurationPolicyPolicyType> t) {
      super(t);
    }

    public ConfigurationPolicyPolicyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ConfigurationPolicyPolicyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ConfigurationPolicyPolicyType fromValue(String value) {
    return new ConfigurationPolicyPolicyType(value);
  }
}
