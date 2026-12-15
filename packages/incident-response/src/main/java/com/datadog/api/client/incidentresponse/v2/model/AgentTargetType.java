/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.incidentresponse.v2.model;

import com.datadog.api.client.core.ModelEnum;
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
 * Indicates that the resource is an <code>agent</code> target. This feature is in preview and is
 * subject to change. Contact <a href="https://docs.datadoghq.com/help/">Datadog Support</a> for
 * access.
 */
@JsonSerialize(using = AgentTargetType.AgentTargetTypeSerializer.class)
public class AgentTargetType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("agent"));

  public static final AgentTargetType AGENT = new AgentTargetType("agent");

  AgentTargetType(String value) {
    super(value, allowedValues);
  }

  public static class AgentTargetTypeSerializer extends StdSerializer<AgentTargetType> {
    public AgentTargetTypeSerializer(Class<AgentTargetType> t) {
      super(t);
    }

    public AgentTargetTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(AgentTargetType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AgentTargetType fromValue(String value) {
    return new AgentTargetType(value);
  }
}
