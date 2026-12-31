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

/** Monitor Summary Widget Definition Summary Type. */
@JsonSerialize(
    using =
        MonitorSummaryWidgetDefinitionSummaryType
            .MonitorSummaryWidgetDefinitionSummaryTypeSerializer.class)
public class MonitorSummaryWidgetDefinitionSummaryType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("groups", "monitors", "combined"));

  public static final MonitorSummaryWidgetDefinitionSummaryType GROUPS =
      new MonitorSummaryWidgetDefinitionSummaryType("groups");
  public static final MonitorSummaryWidgetDefinitionSummaryType MONITORS =
      new MonitorSummaryWidgetDefinitionSummaryType("monitors");
  public static final MonitorSummaryWidgetDefinitionSummaryType COMBINED =
      new MonitorSummaryWidgetDefinitionSummaryType("combined");

  MonitorSummaryWidgetDefinitionSummaryType(String value) {
    super(value, allowedValues);
  }

  public static class MonitorSummaryWidgetDefinitionSummaryTypeSerializer
      extends StdSerializer<MonitorSummaryWidgetDefinitionSummaryType> {
    public MonitorSummaryWidgetDefinitionSummaryTypeSerializer(
        Class<MonitorSummaryWidgetDefinitionSummaryType> t) {
      super(t);
    }

    public MonitorSummaryWidgetDefinitionSummaryTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorSummaryWidgetDefinitionSummaryType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorSummaryWidgetDefinitionSummaryType fromValue(String value) {
    return new MonitorSummaryWidgetDefinitionSummaryType(value);
  }
}
