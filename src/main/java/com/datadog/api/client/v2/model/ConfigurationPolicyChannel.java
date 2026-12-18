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
 * The notification channel a responder must use to satisfy the configuration policy. <code>any
 * </code> accepts every channel.
 */
@JsonSerialize(using = ConfigurationPolicyChannel.ConfigurationPolicyChannelSerializer.class)
public class ConfigurationPolicyChannel extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("any", "sms", "email", "push", "voice"));

  public static final ConfigurationPolicyChannel ANY = new ConfigurationPolicyChannel("any");
  public static final ConfigurationPolicyChannel SMS = new ConfigurationPolicyChannel("sms");
  public static final ConfigurationPolicyChannel EMAIL = new ConfigurationPolicyChannel("email");
  public static final ConfigurationPolicyChannel PUSH = new ConfigurationPolicyChannel("push");
  public static final ConfigurationPolicyChannel VOICE = new ConfigurationPolicyChannel("voice");

  ConfigurationPolicyChannel(String value) {
    super(value, allowedValues);
  }

  public static class ConfigurationPolicyChannelSerializer
      extends StdSerializer<ConfigurationPolicyChannel> {
    public ConfigurationPolicyChannelSerializer(Class<ConfigurationPolicyChannel> t) {
      super(t);
    }

    public ConfigurationPolicyChannelSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ConfigurationPolicyChannel value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ConfigurationPolicyChannel fromValue(String value) {
    return new ConfigurationPolicyChannel(value);
  }
}
