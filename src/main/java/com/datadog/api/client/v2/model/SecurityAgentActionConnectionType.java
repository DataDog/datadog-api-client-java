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

/** Resource type for an external tool action connection binding. */
@JsonSerialize(
    using = SecurityAgentActionConnectionType.SecurityAgentActionConnectionTypeSerializer.class)
public class SecurityAgentActionConnectionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("action_connection_binding"));

  public static final SecurityAgentActionConnectionType ACTION_CONNECTION_BINDING =
      new SecurityAgentActionConnectionType("action_connection_binding");

  SecurityAgentActionConnectionType(String value) {
    super(value, allowedValues);
  }

  public static class SecurityAgentActionConnectionTypeSerializer
      extends StdSerializer<SecurityAgentActionConnectionType> {
    public SecurityAgentActionConnectionTypeSerializer(Class<SecurityAgentActionConnectionType> t) {
      super(t);
    }

    public SecurityAgentActionConnectionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecurityAgentActionConnectionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecurityAgentActionConnectionType fromValue(String value) {
    return new SecurityAgentActionConnectionType(value);
  }
}
