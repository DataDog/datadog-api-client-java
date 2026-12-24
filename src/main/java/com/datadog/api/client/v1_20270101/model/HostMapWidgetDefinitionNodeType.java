/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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
 * Deprecated - Only used by the legacy metric-based format. Use <code>node_type</code> inside
 * <code>requests</code> instead.
 */
@JsonSerialize(
    using = HostMapWidgetDefinitionNodeType.HostMapWidgetDefinitionNodeTypeSerializer.class)
public class HostMapWidgetDefinitionNodeType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("container", "host"));

  public static final HostMapWidgetDefinitionNodeType CONTAINER =
      new HostMapWidgetDefinitionNodeType("container");
  public static final HostMapWidgetDefinitionNodeType HOST =
      new HostMapWidgetDefinitionNodeType("host");

  HostMapWidgetDefinitionNodeType(String value) {
    super(value, allowedValues);
  }

  public static class HostMapWidgetDefinitionNodeTypeSerializer
      extends StdSerializer<HostMapWidgetDefinitionNodeType> {
    public HostMapWidgetDefinitionNodeTypeSerializer(Class<HostMapWidgetDefinitionNodeType> t) {
      super(t);
    }

    public HostMapWidgetDefinitionNodeTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HostMapWidgetDefinitionNodeType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static HostMapWidgetDefinitionNodeType fromValue(String value) {
    return new HostMapWidgetDefinitionNodeType(value);
  }
}
