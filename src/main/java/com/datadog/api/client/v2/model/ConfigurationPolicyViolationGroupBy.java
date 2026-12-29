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
 * How violations are grouped. <code>user_id</code> returns one group per user listing their teams;
 * <code>team_id</code> returns one group per team listing its users.
 */
@JsonSerialize(
    using = ConfigurationPolicyViolationGroupBy.ConfigurationPolicyViolationGroupBySerializer.class)
public class ConfigurationPolicyViolationGroupBy extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("user_id", "team_id"));

  public static final ConfigurationPolicyViolationGroupBy USER_ID =
      new ConfigurationPolicyViolationGroupBy("user_id");
  public static final ConfigurationPolicyViolationGroupBy TEAM_ID =
      new ConfigurationPolicyViolationGroupBy("team_id");

  ConfigurationPolicyViolationGroupBy(String value) {
    super(value, allowedValues);
  }

  public static class ConfigurationPolicyViolationGroupBySerializer
      extends StdSerializer<ConfigurationPolicyViolationGroupBy> {
    public ConfigurationPolicyViolationGroupBySerializer(
        Class<ConfigurationPolicyViolationGroupBy> t) {
      super(t);
    }

    public ConfigurationPolicyViolationGroupBySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ConfigurationPolicyViolationGroupBy value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ConfigurationPolicyViolationGroupBy fromValue(String value) {
    return new ConfigurationPolicyViolationGroupBy(value);
  }
}
