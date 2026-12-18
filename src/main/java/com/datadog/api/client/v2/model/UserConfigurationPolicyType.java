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

/** Indicates that the resource is of type <code>user_configuration_policies</code>. */
@JsonSerialize(using = UserConfigurationPolicyType.UserConfigurationPolicyTypeSerializer.class)
public class UserConfigurationPolicyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("user_configuration_policies"));

  public static final UserConfigurationPolicyType USER_CONFIGURATION_POLICIES =
      new UserConfigurationPolicyType("user_configuration_policies");

  UserConfigurationPolicyType(String value) {
    super(value, allowedValues);
  }

  public static class UserConfigurationPolicyTypeSerializer
      extends StdSerializer<UserConfigurationPolicyType> {
    public UserConfigurationPolicyTypeSerializer(Class<UserConfigurationPolicyType> t) {
      super(t);
    }

    public UserConfigurationPolicyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        UserConfigurationPolicyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static UserConfigurationPolicyType fromValue(String value) {
    return new UserConfigurationPolicyType(value);
  }
}
